package com.tylercako.track531.workout.web

import com.tylercako.track531.session.web.WorkoutSessionView
import com.tylercako.track531.session.app.WorkoutSessionService
import com.tylercako.track531.session.web.SubmittedWorkout
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.SessionAttributes

@Controller
@SessionAttributes("workout")
@RequestMapping("/workout")
class WorkoutController(val workoutService: WorkoutSessionService) {

    @GetMapping("/new")
    fun newWorkout(): String {
        return "user/workout/newWorkout";
    }

    @PostMapping()
    fun submitWorkout(submittedWorkout: SubmittedWorkout, @ModelAttribute workout: WorkoutSessionView): String {
        println("Workout: $submittedWorkout")

        return "redirect:/user/workout/currentWorkout"
    }
}