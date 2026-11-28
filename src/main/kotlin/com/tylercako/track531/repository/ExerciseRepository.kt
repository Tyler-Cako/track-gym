package com.tylercako.track531.repository

import com.tylercako.track531.entity.Exercise

interface ExerciseRepository {
    fun findById(id: String): Exercise?;
    fun findByUserId(userId: String): List<Exercise>;
}