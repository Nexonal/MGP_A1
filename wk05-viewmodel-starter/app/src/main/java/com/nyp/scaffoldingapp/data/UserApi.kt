package com.nyp.scaffoldingapp.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import org.json.JSONArray
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL



/**
 * The data source: the only code in the app that talks to the network.
 * The ViewModel calls fetchUser(); it never sees a URL or a connection.
 */
class UnauthorizedException : IOException(
    "401: Authentication Failed. Please check your API account."
)
object UserApi {
    private const val ENDPOINT = "https://c5gkcn.mockapi.dog/"
    private const val USERS_ENDPOINT = "https://c5gkcn.mockapi.dog/Data"


    private const val TIMEOUT_MS = 10_000
    suspend fun fetchUser(): List<User> = withContext(Dispatchers.IO) {

        val connection = (URL(ENDPOINT).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = TIMEOUT_MS
            readTimeout = TIMEOUT_MS
        }

        try {

            // Check response code FIRST
            val responseCode = connection.responseCode

            // Handle 401
            if (responseCode == 401) {
                throw UnauthorizedException()
            }

            // Handle other errors
            if (responseCode !in 200..299) {
                throw IOException("API error: $responseCode")
            }

            // Read successful response
            val body = connection.inputStream.bufferedReader().use {
                it.readText()
            }

            parseUsers(body)

        } finally {
            connection.disconnect()
        }
    }
    suspend fun updateUser(user: User): User = withContext(Dispatchers.IO) {

        val updateUrl = USERS_ENDPOINT

        val connection =
            (URL(updateUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "PUT"
                connectTimeout = TIMEOUT_MS
                readTimeout = TIMEOUT_MS
                doOutput = true

                setRequestProperty("Content-Type", "application/json")
                setRequestProperty("Accept", "application/json")
            }

        try {

            // Convert the updated user into JSON
            val json = JSONObject().apply {

                put("name", user.name)
                put("country", user.country)
                put("Streak", user.Streak)
                put("Credits", user.Credits)
                put("date_joined", user.date_joined)
                put("experience", user.experience)

                put("languagelist", JSONArray().apply {

                    user.languagelist.forEach { language ->

                        put(JSONObject().apply {
                            put("languageName", language.languageName)
                            put("proficiency", language.proficiency)
                        })

                    }
                })
            }

            // Send JSON to the API
            connection.outputStream.bufferedWriter().use {
                it.write(json.toString())
            }

            // Check the server response
            val responseCode = connection.responseCode


            val responseStream = if (responseCode in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }

            val responseBody = responseStream
                ?.bufferedReader()
                ?.use { it.readText() }
                .orEmpty()

            if (responseCode == 401) {
                throw UnauthorizedException()
            }

            if (responseCode !in 200..299) {
                throw IOException("API error: $responseCode - $responseBody")
            }

            // Return the updated user
            if (responseBody.isNotBlank()) {
                parse(responseBody)
            } else {
                user
            }

        } finally {
            connection.disconnect()
        }
    }
    suspend fun createUser(user: User): User = withContext(Dispatchers.IO) {

        val connection =
            (URL(USERS_ENDPOINT).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = TIMEOUT_MS
                readTimeout = TIMEOUT_MS
                doOutput = true

                setRequestProperty("Content-Type", "application/json")
                setRequestProperty("Accept", "application/json")
            }

        try {
            val json = JSONObject().apply {
                put("name", user.name)
                put("country", user.country)
                put("Streak", user.Streak)
                put("Credits", user.Credits)
                put("date_joined", user.date_joined)
                put("experience", user.experience)
                put("password", user.password)


                val languageArray = JSONArray()

                for (language in user.languagelist) {
                    val languageJson = JSONObject().apply {
                        put("languageName", language.languageName)
                        put("proficiency", language.proficiency)
                    }

                    languageArray.put(languageJson)
                }

                put("languagelist", languageArray)
            }

            connection.outputStream.bufferedWriter().use {
                it.write(json.toString())
            }

            val responseCode = connection.responseCode

            val responseStream = if (responseCode in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }

            val responseBody = responseStream
                ?.bufferedReader()
                ?.use { it.readText() }
                .orEmpty()

            if (responseCode !in 200..299) {
                throw IOException("API error: $responseCode - $responseBody")
            }

            parse(responseBody)

        } finally {
            connection.disconnect()
        }
    }

}
private fun parse(body: String): User {

    val json = JSONObject(body)

    // Parse the language list
    val languageArray = json.optJSONArray("languagelist")

    val languageList = mutableListOf<Languages>()

    if (languageArray != null) {
        for (i in 0 until languageArray.length()) {

            val languageObject = languageArray.optJSONObject(i)

            languageList.add(
                Languages(
                    languageName = languageObject.optString("languageName"),
                    proficiency = languageObject.optInt("proficiency")
                )
            )
        }
    }


    // Return User object
    return User(
        id = json.optInt("id", 0),
        name = json.optString("name", ""),
        password = json.optString("password", ""),
        country = json.optString("country", ""),
        languagelist = languageList,
        Streak = json.optInt("Streak", 0),
        Credits = json.optInt("Credits", 0),
        date_joined = json.optString("date_joined", " "),
        experience = json.optInt("experience", 0)
    )
}
private fun parseUsers(body: String): List<User> {

    val jsonArray = JSONArray(body)

    val users = mutableListOf<User>()

    for (i in 0 until jsonArray.length()) {

        val jsonObject = jsonArray.getJSONObject(i)

        users.add(parse(jsonObject.toString()))
    }

    return users
}
