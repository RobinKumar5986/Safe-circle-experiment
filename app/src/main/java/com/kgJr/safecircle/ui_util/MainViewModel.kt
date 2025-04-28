package com.kgJr.safecircle.ui_util

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kgJr.safecircle.MainApplication
import com.kgJr.safecircle.data.local.realmObjects.Address
import com.kgJr.safecircle.data.local.realmObjects.Courses
import com.kgJr.safecircle.data.local.realmObjects.Students
import com.kgJr.safecircle.data.local.realmObjects.Teacher
import io.realm.kotlin.UpdatePolicy
import io.realm.kotlin.ext.query
import io.realm.kotlin.ext.realmListOf
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    private val realm = MainApplication.realm
    init {
        createSampleCourses()
    }
    val courses =
         realm.query<Courses>()
             .asFlow()
             .map { result ->
                 result.list.toList()
             }
             .stateIn(
                 viewModelScope,
                 SharingStarted.WhileSubscribed(),
                 emptyList()
             )
    fun createSampleCourses(){
        viewModelScope.launch {
            realm.write {
                val existingCourses = query<Courses>().find()
                if (existingCourses.isNotEmpty()) {
                    println("Courses already exist, skipping insertion.")
                    return@write
                }

                val address1 = Address().apply {
                    fullName = "Robin Kumar"
                    street = "5th Cross"
                    houseNumber = 205
                    zip = 860040
                    city = "Bengaluru"
                }
                val address2 = Address().apply {
                    fullName = "Anu devi"
                    street = "8th Cross"
                    houseNumber = 206
                    zip = 860041
                    city = "Bengaluru"
                }
                val address3 = Address().apply {
                    fullName = "Garg Anurag"
                    street = "7th Cross"
                    houseNumber = 208
                    zip = 860043
                    city = "Bengaluru"
                }

                val student1 = Students().apply {
                    name = "Robin"
                }
                val student2 = Students().apply {
                    name = "Jon Wik"
                }
                val student3 = Students().apply {
                    name = "Iron Man"
                }
                val student4 = Students().apply {
                    name = "Thor"
                }

                val courses1 = Courses().apply {
                    name = "Kotlin"
                    enrolledStudents = realmListOf(student1,student2)
                }
                val courses2 = Courses().apply {
                    name = "JAVA"
                    enrolledStudents = realmListOf(student2,student3,student4)
                }
                val courses3 = Courses().apply {
                    name = "SQL"
                    enrolledStudents = realmListOf(student1,student2,student3,student4)
                }

                val teacher1 = Teacher().apply {
                    address = address1
                    courses = realmListOf(courses1,courses2)
                }
                val teacher2 = Teacher().apply {
                    address = address2
                    courses = realmListOf(courses2,courses3)
                }
                val teacher3 = Teacher().apply {
                    address = address3
                    courses = realmListOf(courses1)
                }

                courses1.teacher = teacher1
                courses2.teacher = teacher2
                courses3.teacher = teacher3

                address1.teacher = teacher1
                address2.teacher = teacher2
                address3.teacher = teacher3

                copyToRealm(teacher1, updatePolicy = UpdatePolicy.ALL)
                copyToRealm(teacher2, updatePolicy = UpdatePolicy.ALL)
                copyToRealm(teacher3, updatePolicy = UpdatePolicy.ALL)

                copyToRealm(courses1, updatePolicy = UpdatePolicy.ALL)
                copyToRealm(courses2, updatePolicy = UpdatePolicy.ALL)
                copyToRealm(courses3, updatePolicy = UpdatePolicy.ALL)

                copyToRealm(student1, updatePolicy = UpdatePolicy.ALL)
                copyToRealm(student2, updatePolicy = UpdatePolicy.ALL)
                copyToRealm(student3, updatePolicy = UpdatePolicy.ALL)
                copyToRealm(student4, updatePolicy = UpdatePolicy.ALL)

            }
        }
    }
}