package com.tylercako.track531.session.web

data class WorkoutSessionView(val workoutId: String, val workoutName: String, val exerciseCards: List<ExerciseCard>)