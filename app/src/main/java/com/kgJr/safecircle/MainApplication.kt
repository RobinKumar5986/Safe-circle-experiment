package com.kgJr.safecircle

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MainApplication : Application() {
    /**
     * @author: [Robin Kumar] note this is the activity which is going to be present the entire time
     * till the application is alive.
     * here we are going to declare all the db and other variables which we require during the entire
     * application processing.
     */

    companion object {

    }

    @Override
    override fun onCreate() {
        super.onCreate()
    }
}
