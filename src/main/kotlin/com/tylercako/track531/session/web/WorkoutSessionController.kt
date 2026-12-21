package com.tylercako.track531.session.web

import com.tylercako.track531.session.app.WorkoutSessionService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/session")
class WorkoutSessionController(val workoutSessionService: WorkoutSessionService) {
    @GetMapping()
    fun currentWorkout(model: Model): String {
        return "session/workout-session";
    }

    @ModelAttribute("workout")
    fun getWorkoutPage(): WorkoutSessionView {
        return workoutSessionService.getWorkoutView("tyler@track-gym.com");
    }
}