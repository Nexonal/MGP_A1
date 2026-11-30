package com.nyp.scaffoldingapp.data

/** One user, as it arrives from the web API. */
data class User(
    val id: Int,
    val name: String,
    val password: String,
    val country: String,
    val languages: String,
    val languagelist: List<Languages>,
    val Streak: Int,
    val Credits: Int,
    val date_joined: String,
    val experience: Int
)
data class Languages(
    val languageName: String,
    val proficiency: Int
)