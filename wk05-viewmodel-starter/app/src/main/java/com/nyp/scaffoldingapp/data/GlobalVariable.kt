package com.nyp.scaffoldingapp.data
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
object GlobalVariables{
    var creditsGlobal by mutableIntStateOf(0)
    var loadedUserId: Int? = null

    fun initializeCredits(userId: Int, apiCredits: Int) {
        if (loadedUserId != userId) {
            creditsGlobal = apiCredits
            loadedUserId = userId
        }
    }

}
