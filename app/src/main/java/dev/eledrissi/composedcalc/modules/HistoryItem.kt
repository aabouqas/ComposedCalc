package dev.eledrissi.composedcalc.modules

import android.content.Context
import androidx.annotation.Keep
import androidx.core.content.edit
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Keep
@Serializable
data class HistoryItem(
    val expression: String,
    val result: String
)

// Save a new calculation
fun saveHistoryItem(context: Context, item: HistoryItem) {
    val prefs = context.getSharedPreferences("calc_prefs", Context.MODE_PRIVATE)
    val currentList = getHistory(context).toMutableList()
    currentList.add(0, item) // Add newest at the top
    val json = Json.encodeToString(currentList)
    prefs.edit { putString("history", json).apply() }
}

// Read the full history list
fun getHistory(context: Context): List<HistoryItem> {
    val prefs = context.getSharedPreferences("calc_prefs", Context.MODE_PRIVATE)
    val json = prefs.getString("history", null) ?: return emptyList()
    return try {
        Json.decodeFromString<List<HistoryItem>>(json)
    } catch (e: Exception) {
        emptyList()
    }
}