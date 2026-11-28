package com.tylercako.track531.user.workout

import com.tylercako.track531.user.workout.SubmittedWorkout
import com.tylercako.track531.user.workout.WorkoutPage
import com.tylercako.track531.user.workout.WorkoutService
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.SessionAttributes

@Controller
@SessionAttributes("workout")
@RequestMapping("/workout")
class WorkoutController(val workoutService: WorkoutService) {

    @GetMapping()
    fun currentWorkout(): String {
        return "workout/currentWorkout";
    }

    @GetMapping("/new")
    fun newWorkout(): String {
        return "workout/newWorkout";
    }

    @PostMapping()
    fun submitWorkout(submittedWorkout: SubmittedWorkout, @ModelAttribute workout: WorkoutPage): String {
        println("Workout: $submittedWorkout")

        return "redirect:/workout/currentWorkout"
    }

    @ModelAttribute("workout")
    fun getWorkoutPage(): WorkoutPage {
        return workoutService.getUserWorkout();
    }
}