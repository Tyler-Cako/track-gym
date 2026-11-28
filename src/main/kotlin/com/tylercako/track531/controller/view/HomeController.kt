package com.tylercako.track531.controller.view

import com.tylercako.track531.model.db.User
import com.tylercako.track531.model.view.WorkoutPage
import com.tylercako.track531.service.TimeService
import com.tylercako.track531.service.UserService
import com.tylercako.track531.service.WorkoutService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.SessionAttribute
import org.springframework.web.bind.annotation.SessionAttributes

@Controller
@SessionAttributes("workout")
class HomeController(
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
        return workoutService.getWorkout();
    }
}