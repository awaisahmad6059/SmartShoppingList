package com.awais.smartshoppinglist.utils

import android.content.Context
import android.content.SharedPreferences

object PreferenceHelper {
    private const val PREFS_NAME = "smart_shopping_prefs"
    private const val KEY_THEME_MODE = "theme_mode"
    private const val KEY_HAPTICS = "haptics_enabled"
    private const val KEY_CURRENCY = "default_currency"
    private const val KEY_DEFAULT_CATEGORY = "default_category"
    private const val KEY_CONFIRM_DELETE = "confirm_delete"
    private const val KEY_FIRST_LAUNCH = "first_launch"

    private var prefs: SharedPreferences? = null

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    private fun getPrefs(): SharedPreferences = prefs!!

    var themeMode: Int
        get() = getPrefs().getInt(KEY_THEME_MODE, 0)
        set(value) = getPrefs().edit().putInt(KEY_THEME_MODE, value).apply()

    var hapticsEnabled: Boolean
        get() = getPrefs().getBoolean(KEY_HAPTICS, true)
        set(value) = getPrefs().edit().putBoolean(KEY_HAPTICS, value).apply()

    var currency: String
        get() = getPrefs().getString(KEY_CURRENCY, "PKR").orEmpty()
        set(value) = getPrefs().edit().putString(KEY_CURRENCY, value).apply()

    var defaultCategory: String
        get() = getPrefs().getString(KEY_DEFAULT_CATEGORY, "Other").orEmpty()
        set(value) = getPrefs().edit().putString(KEY_DEFAULT_CATEGORY, value).apply()

    var confirmDelete: Boolean
        get() = getPrefs().getBoolean(KEY_CONFIRM_DELETE, true)
        set(value) = getPrefs().edit().putBoolean(KEY_CONFIRM_DELETE, value).apply()

    var isFirstLaunch: Boolean
        get() = getPrefs().getBoolean(KEY_FIRST_LAUNCH, true)
        set(value) = getPrefs().edit().putBoolean(KEY_FIRST_LAUNCH, value).apply()

    fun clearAll() {
        getPrefs().edit().clear().apply()
    }
}

object CurrencyUtils {
    fun format(amount: Double, currency: String): String {
        val symbol = when (currency) {
            "PKR" -> "\u20B9"
            "USD" -> "$"
            "EUR" -> "\u20AC"
            "GBP" -> "\u00A3"
            "INR" -> "\u20B9"
            else -> "$"
        }
        return String.format("%s %.2f", symbol, amount)
    }
}

object DateUtils {
    fun formatTimestamp(millis: Long): String {
        val date = java.util.Date(millis)
        return java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()).format(date)
    }

    fun formatDateTime(millis: Long): String {
        val date = java.util.Date(millis)
        return java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a", java.util.Locale.getDefault()).format(date)
    }
}
