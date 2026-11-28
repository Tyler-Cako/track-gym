package com.tylercako.track531.service

import com.tylercako.track531.model.db.User
import org.springframework.stereotype.Service

@Service
class UserService {
    fun getUser(): User {
        val user = User(1234, "Tyler");
        return user;
    }
}