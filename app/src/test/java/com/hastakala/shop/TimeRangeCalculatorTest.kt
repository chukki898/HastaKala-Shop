package com.hastakala.shop

import com.hastakala.shop.domain.TimeRange
import com.hastakala.shop.domain.TimeRangeCalculator
import org.junit.Test
import java.time.ZoneId

class TimeRangeCalculatorTest {
    @Test
    fun testBounds() {
        val now = System.currentTimeMillis()
        val zoneId = ZoneId.systemDefault()
        
        val todayBounds = TimeRangeCalculator.boundsMillis(TimeRange.TODAY, now, zoneId)
        val weekBounds = TimeRangeCalculator.boundsMillis(TimeRange.THIS_WEEK, now, zoneId)
        val monthBounds = TimeRangeCalculator.boundsMillis(TimeRange.THIS_MONTH, now, zoneId)

        println("now: $now")
        println("Today: $todayBounds")
        println("Week: $weekBounds")
        println("Month: $monthBounds")
    }
}
