package com.tylercako.track531.session.domain

import org.springframework.data.jdbc.repository.query.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.Repository

interface WorkoutSessionRepository: Repository<WorkoutSession, Int> {

    @Query("""SELECT * FROM """)
    fun getUserWorkoutSession(userName: String): WorkoutSession;
}