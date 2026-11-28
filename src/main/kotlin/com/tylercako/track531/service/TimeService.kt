package com.tylercako.track531.service

import com.tylercako.track531.model.TimeOfDay
import org.springframework.stereotype.Service
import java.text.DateFormat
import java.time.Instant
import java.time.LocalTime
import java.util.*

@Service
class TimeService {
    fun getTimeOfDayStr(): String {
        val localHour = LocalTime.now().hour;
        return when {
            localHour > 2 && localHour < 12 -> TimeOfDay.MORNING.timeString
            localHour > 12 && localHour < 6 -> TimeOfDay.AFTERNOON.timeString
            else -> TimeOfDay.EVENING.timeString
        }
    }

}