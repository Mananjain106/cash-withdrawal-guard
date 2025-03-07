package com.example.teller.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("cash-withdrawal-guard", "engine ready=$ok ($message)") }
    }
}
