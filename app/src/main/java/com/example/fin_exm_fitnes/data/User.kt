// User.kt
package com.example.fin_exm_fitnes.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val uid: String,
    val name: String? = null,
    val email: String? = null,
    val age: String? = null,
    val height: String? = null,
    val weight: String? = null,
    val photoUri: String? = null
)
