package com.yatrimitra.data.repository

import com.google.firebase.auth.FirebaseUser
import com.yatrimitra.firebase.FirebaseManager
class AuthRepository {

    fun getCurrentUser(): FirebaseUser? {
        return FirebaseManager.auth.currentUser
    }

    fun logout() {
        FirebaseManager.auth.signOut()
    }
}