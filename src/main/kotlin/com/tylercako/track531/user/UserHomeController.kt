package com.tylercako.track531.user

import com.tylercako.track531.entity.User
import com.tylercako.track531.user.workout.WorkoutPage
import com.tylercako.track531.user.workout.WorkoutService
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping

@RequestMapping("/home")
public class UserHomeController(
    val timeService: TimeService,
    val userService: UserService,
    val workoutService: WorkoutService
) {
    @GetMapping("/")
    fun getHome(model: Model): String {
        return "home";
    }

    @ModelAttribute("timeBasedGreeting")
    fun getGreeting(): String {
        return "Good ${timeService.getTimeOfDayStr()} ${userService.getUser().name}!"
    }

    @ModelAttribute("user")
    fun getUser(): User {
        return userService.getUser();
    }

    @ModelAttribute("workout")
    fun getWorkout(): WorkoutPage {
        return workoutService.getUserWorkout();
    }
}