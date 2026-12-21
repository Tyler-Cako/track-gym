package com.tylercako.track531.session.app

import com.tylercako.track531.session.repository.WorkoutSessionRepository
import com.tylercako.track531.session.web.ExerciseCard
import com.tylercako.track531.session.web.SplitCard
import com.tylercako.track531.session.web.WorkoutSessionView
import org.springframework.stereotype.Service
import org.springframework.web.context.annotation.SessionScope

@Service
@SessionScope
class WorkoutSessionService(
    val workoutSessionRepository: WorkoutSessionRepository
) {
    fun getWorkoutView(email: String): WorkoutSessionView {
        val workoutSession = workoutSessionRepository.getUserWorkoutSession(email);
        println(workoutSession)
        val workoutSessionView = WorkoutSessionView(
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

        return workoutSessionView;
    }
}