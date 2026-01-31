package com.example.remedialucp2_147

import android.app.Application
import com.example.remedialucp2_147.Repositori.ContainerApp
import com.example.remedialucp2_147.Repositori.ContainerDataApp

class PerpustakaanApp : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(this)
    }
}