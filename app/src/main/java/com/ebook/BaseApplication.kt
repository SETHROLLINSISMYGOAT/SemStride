package com.ebook

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import com.google.firebase.FirebaseApp

@HiltAndroidApp
class BaseApplication : Application() {
	override fun onCreate() {
		super.onCreate()
		FirebaseApp.initializeApp(this)
	}
}