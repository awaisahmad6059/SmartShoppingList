package com.awais.smartshoppinglist

import android.app.Application
import com.awais.smartshoppinglist.utils.PreferenceHelper

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        PreferenceHelper.init(this)
    }
}
