package com.tylercako.track531.app

import com.tylercako.track531.entity.User
import com.tylercako.track531.user.TimeService
import com.tylercako.track531.user.UserService
import com.tylercako.track531.user.workout.WorkoutPage
import com.tylercako.track531.user.workout.WorkoutService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.SessionAttributes
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping
class HomeController {
    @GetMapping
    fun getHome(): String {
        return "home";
    }
}