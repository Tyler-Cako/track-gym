package com.tylercako.track531.model

import com.tylercako.track531.entity.Exercise
import com.tylercako.track531.entity.User

data class UserExercise(val user: User, val exercise: Exercise) {}