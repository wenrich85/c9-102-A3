package com.example.c9_102_a3

import androidx.compose.runtime.snapshots.SnapshotStateList

data class User(
    val fullName: String,
    val age: Int,
    val birthday: String,
    val userName: String,
    val isVerified: Boolean,
    val likesCount: Int

){

    fun getAgeGroup(age: Int):String{
        when (age) {
            in 0..12 -> return "Child"
            in 13..17 -> return "Teen"
            in 18..59 -> return "Adult"
            else -> return "Senior"
        }
    }

    fun updateProfile(newUserName: String, newAge: Int, ): User {
        return copy(
            fullName = newUserName,
            age = newAge
        )
    }

    fun addFriend(friendList: SnapshotStateList<String>, newFriend: String) {
        if (newFriend.isNotBlank() && !friendList.contains(newFriend)) {
            friendList.add(newFriend)
        }
    }

    fun removeFriend(friendList: SnapshotStateList<String>, newFriend: String) {
            friendList.remove(newFriend)

    }

}
