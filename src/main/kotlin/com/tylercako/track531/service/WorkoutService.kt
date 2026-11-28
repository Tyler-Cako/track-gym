package com.tylercako.track531.service

import com.tylercako.track531.model.view.ExerciseCard
import com.tylercako.track531.model.view.SplitCard
import com.tylercako.track531.model.view.WorkoutPage
import org.springframework.stereotype.Service
import org.springframework.web.context.annotation.SessionScope

@Service
@SessionScope
data class WorkoutService(val workoutPage: WorkoutPage) {
    fun setUserWorkout(): WorkoutPage {
        workoutPage = WorkoutPage(
            workoutId = "1",
            workoutName = "Squat Day",
            exerciseCards = listOf(
                ExerciseCard(
                    name = "Back Squat",
                    splitCards = listOf(
                        SplitCard(id = 1, weight = 100f, reps = 1),
                        SplitCard(id = 2, weight = 90f, reps = 3),
                        SplitCard(id = 3, weight = 80f, reps = 5),
                    ),
                ),
                ExerciseCard(
                    name = "Bench Press",
                    splitCards = listOf(
                        SplitCard(id = 4, weight = 70f, reps = 1),
                        SplitCard(id = 5, weight = 65f, reps = 3),
                        SplitCard(id = 6, weight = 60f, reps = 5),
                    ),
                ),
            ),
        )
    }
}