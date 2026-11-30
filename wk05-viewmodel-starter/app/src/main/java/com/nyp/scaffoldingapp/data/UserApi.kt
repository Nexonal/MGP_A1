package com.nyp.scaffoldingapp.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * The data source: the only code in the app that talks to the network.
 * The ViewModel calls fetchUser(); it never sees a URL or a connection.
 */
object UserApi {
    private const val ENDPOINT = "https://c5gkcn.mockapi.dog/"
    private const val TIMEOUT_MS = 10_000
    suspend fun fetchUser(): User = withContext(Dispatchers.IO) {
        val connection = (URL(ENDPOINT).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = TIMEOUT_MS
            readTimeout = TIMEOUT_MS
        }
        try {
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            parse(body)
        } finally {
            connection.disconnect()
        }
    }
}
private fun parse(body: String): User {

    val json = JSONObject(body)

    // Parse the language list
    val languageArray = json.getJSONArray("languagelist")

    val languageList = mutableListOf<Languages>()

    for (i in 0 until languageArray.length()) {

        val languageObject = languageArray.getJSONObject(i)

        languageList.add(
            Languages(
                languageName = languageObject.getString("languageName"),
                proficiency = languageObject.getInt("proficiency")
            )
        )
    }

    // Return User object
    return User(
        id = json.getInt("id"),
        name = json.getString("name"),
        password = json.getString("password"),
        country = json.getString("country"),
        languages = json.getString("languages"),
        languagelist = languageList,
        Streak = json.getInt("Streak"),
        Credits = json.getInt("Credits"),
        date_joined = json.getString("date_joined"),
        experience = json.getInt("experience")
    )
}
