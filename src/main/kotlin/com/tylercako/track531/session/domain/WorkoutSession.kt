package com.tylercako.track531.session.domain

import org.springframework.data.annotation.Id

data class WorkoutSession(
    @Id val id: Int,
    val workoutName: String,
    val exercises: List<SessionExercise>
);