package com.tylercako.track531.user

import com.tylercako.track531.entity.User
import org.springframework.stereotype.Service

@Service
class UserService {
    fun getUser(): User {
        val user = User(1234, "Tyler");
        return user;
    }
}