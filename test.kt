import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

enum class TimeRange { TODAY, THIS_WEEK, THIS_MONTH }

object TimeRangeCalculator {
    fun boundsMillis(range: TimeRange, nowMillis: Long, zoneId: ZoneId = ZoneId.systemDefault()): LongRange {
        val nowDate = Instant.ofEpochMilli(nowMillis).atZone(zoneId).toLocalDate()
        return when (range) {
            TimeRange.TODAY -> {
                val start = nowDate.atStartOfDay(zoneId).toInstant().toEpochMilli()
                val endExclusive = nowDate.plusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli()
                start until endExclusive
            }
            TimeRange.THIS_WEEK -> {
                val startOfWeek = nowDate.with(DayOfWeek.MONDAY)
                val start = startOfWeek.atStartOfDay(zoneId).toInstant().toEpochMilli()
                val endExclusive = nowDate.plusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli()
                start until endExclusive
            }
            TimeRange.THIS_MONTH -> {
                val startOfMonth = LocalDate.of(nowDate.year, nowDate.month, 1)
                val start = startOfMonth.atStartOfDay(zoneId).toInstant().toEpochMilli()
                val endExclusive = nowDate.plusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli()
                start until endExclusive
            }
        }
    }
}

fun main() {
    val now = System.currentTimeMillis()
    val day = 24 * 60 * 60 * 1000L
    val sales = listOf(
        now,
        now - day,
        now - 2 * day,
        now - 5 * day
    )
    
    val todayBounds = TimeRangeCalculator.boundsMillis(TimeRange.TODAY, now)
    val weekBounds = TimeRangeCalculator.boundsMillis(TimeRange.THIS_WEEK, now)
    val monthBounds = TimeRangeCalculator.boundsMillis(TimeRange.THIS_MONTH, now)

    val todayCount = sales.count { it in todayBounds }
    val weekCount = sales.count { it in weekBounds }
    val monthCount = sales.count { it in monthBounds }

    println("Today: $todayCount")
    println("Week: $weekCount")
    println("Month: $monthCount")
}
