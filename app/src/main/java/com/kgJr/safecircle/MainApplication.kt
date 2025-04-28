package com.kgJr.safecircle

import android.app.Application
import com.kgJr.safecircle.data.local.realmObjects.Address
import com.kgJr.safecircle.data.local.realmObjects.Courses
import com.kgJr.safecircle.data.local.realmObjects.Students
import com.kgJr.safecircle.data.local.realmObjects.Teacher
import dagger.hilt.android.HiltAndroidApp
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration

@HiltAndroidApp
class MainApplication : Application() {
    /**
     * @author: [Robin Kumar] note this is the activity which is going to be present the entire time
     * till the application is alive.
     * here we are going to declare all the db and other variables which we require during the entire
     * application processing.
     */
    companion object{
        lateinit var realm: Realm
    }
    @Override
    override fun onCreate() {
        super.onCreate()
        realm = Realm.open(
            configuration = RealmConfiguration.create(
                schema = setOf(
                    Address::class,
                    Courses::class,
                    Students::class,
                    Teacher::class
                )
            )
        )
    }
}
