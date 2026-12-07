package com.tylercako.track531.common.time

import com.tylercako.track531.common.time.TimeOfDay
import org.springframework.stereotype.Service
import java.time.LocalTime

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