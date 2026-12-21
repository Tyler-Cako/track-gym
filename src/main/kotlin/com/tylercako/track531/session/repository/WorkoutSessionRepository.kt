package com.tylercako.track531.session.repository

import org.springframework.data.jdbc.repository.query.Query
import org.springframework.data.repository.Repository

interface WorkoutSessionRepository: Repository<WorkoutSession, Int> {
    @Query("""
        SELECT 
            users.name as user_name, 
            users.email as user_email,
            workouts.name as workout_name, 
            exercises.name as exercise_name, 
            workout_exercise_session_splits.session_number as workout_session_number, 
            splits.name as split_name, 
            split_sets.set_number as set_number, 
            split_sets.reps as set_reps, 
            split_sets.multiplier as set_multiplier
        from users
        JOIN user_workout_assignments on users.id = user_workout_assignments.user_id
        JOIN workouts on workouts.id = user_workout_assignments.workout_id
        JOIN workout_exercises on workout_exercises.workout_id = workouts.id
        JOIN exercises on exercises.id = workout_exercises.exercise_id
        JOIN workout_exercise_session_splits on workout_exercise_session_splits.workout_id = workouts.id
        JOIN splits on splits.id = workout_exercise_session_splits.split_id
        JOIN split_sets on split_sets.split_id = splits.id
        
        WHERE users.email = :email
        """)
    fun getUserWorkoutSession(email: String): List<WorkoutSession>;
}