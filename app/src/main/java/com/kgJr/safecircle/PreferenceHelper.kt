package com.kgJr.safecircle

import android.content.Context
import androidx.core.content.edit

object PreferenceHelper {
    private const val PREF_NAME = "last_location"

    fun saveLocation(context: Context, lat: Double, lng: Double) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit {
                putString("latitude", lat.toString()).putString("longitude", lng.toString())
            }
    }

    fun getSavedLocation(context: Context): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val lat = prefs.getString("latitude", null)
        val lng = prefs.getString("longitude", null)
        return if (lat != null && lng != null) {
            " $lat, $lng"
        } else {
            "N/A"
        }
    }
}
