package com.tylercako.track531.session.repository

import org.springframework.data.annotation.Id

data class WorkoutSession(
    val userName: String,
    val userEmail: String,
    val workoutName: String,
    val exerciseName: String,
    val workoutSessionNumber: Int,
    val splitName: String,
    val setNumber: Int,
    val setReps: Int,
    val setMultiplier: Float
)