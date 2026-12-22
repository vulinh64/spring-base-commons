package com.vulinh.utils.springcron;

import com.vulinh.utils.springcron.data.*;
import com.vulinh.utils.springcron.input.*;
import java.time.DayOfWeek;
import java.time.Month;
import java.util.Arrays;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;

/** Convenient methods to easily convert to Spring Cron input objects. */
public class SpringCronAdapter {

  private SpringCronAdapter() {}

  public static SecondMinuteCronInput everyNSecondsMinutes(int n) {
    return build(SecondMinuteExpression.EVERY_N, SecondMinuteCronInput.builder(), n);
  }

  public static SecondMinuteCronInput betweenSecondsMinutes(int from, int to) {
    return build(SecondMinuteExpression.BETWEEN, SecondMinuteCronInput.builder(), from, to);
  }

  public static SecondMinuteCronInput specificSecondsMinutes(int... values) {
    return build(SecondMinuteExpression.SPECIFIC_VALUES, SecondMinuteCronInput.builder(), values);
  }

  public static SecondMinuteCronInput specificSecondMinuteIntervals(Interval... intervals) {
    return specificIntervals(
        SecondMinuteExpression.SPECIFIC_INTERVALS,
        SecondMinuteCronInput.builder(),
        IntervalType.INFLEXIBLE,
        intervals);
  }

  public static HourCronInput everyNHours(int n) {
    return build(HourExpression.EVERY_N_HOUR, HourCronInput.builder(), n);
  }

  public static HourCronInput betweenHours(int from, int to) {
    return build(HourExpression.BETWEEN_HOURS, HourCronInput.builder(), from, to);
  }

  public static HourCronInput specificHours(int... hours) {
    return build(HourExpression.SPECIFIC_HOURS, HourCronInput.builder(), hours);
  }

  public static HourCronInput specificHourRanges(Interval... intervals) {
    return specificIntervals(
        HourExpression.SPECIFIC_HOUR_INTERVALS,
        HourCronInput.builder(),
        IntervalType.INFLEXIBLE,
        intervals);
  }

  public static DayCronInput everyNDays(int n) {
    return build(DayExpression.EVERY_N_DAY, DayCronInput.builder(), n);
  }

  public static DayCronInput betweenDays(int from, int to) {
    return build(DayExpression.BETWEEN_DAYS, DayCronInput.builder(), from, to);
  }

  public static DayCronInput specificDays(int... days) {
    return build(DayExpression.SPECIFIC_DAYS, DayCronInput.builder(), days);
  }

  public static DayCronInput specificDayRanges(Interval... intervals) {
    return specificIntervals(
        DayExpression.SPECIFIC_DAY_INTERVALS,
        DayCronInput.builder(),
        IntervalType.INFLEXIBLE,
        intervals);
  }

  public static DayCronInput nToLastDayOfMonth(int n) {
    return build(DayExpression.N_TO_LAST_DAY, DayCronInput.builder(), n);
  }

  public static MonthCronInput everyNMonths(int n) {
    return build(MonthExpression.EVERY_N_MONTH, MonthCronInput.builder(), n);
  }

  public static MonthCronInput betweenMonths(Month from, Month to) {
    return build(
        MonthExpression.BETWEEN_MONTHS, MonthCronInput.builder(), from.getValue(), to.getValue());
  }

  public static MonthCronInput specificMonths(Month... months) {
    return build(
        MonthExpression.SPECIFIC_MONTHS,
        MonthCronInput.builder(),
        toIntArray(Month::getValue, months));
  }

  public static MonthCronInput specificMonthRanges(MonthRange... monthRanges) {
    return specificIntervals(
        MonthExpression.SPECIFIC_MONTH_INTERVAL,
        MonthCronInput.builder(),
        IntervalType.FLEXIBLE,
        Arrays.stream(monthRanges).map(MonthRange::toInterval).toArray(Interval[]::new));
  }

  public static WeekDayCronInput everyNWeekDays(int n) {
    return build(WeekDayExpression.EVERY_N_WEEK_DAY, WeekDayCronInput.builder(), n);
  }

  public static WeekDayCronInput betweenWeekDays(DayOfWeek from, DayOfWeek to) {
    return build(
        WeekDayExpression.BETWEEN_WEEK_DAYS,
        WeekDayCronInput.builder(),
        from.getValue(),
        to.getValue());
  }

  public static WeekDayCronInput specificWeekDays(DayOfWeek... weekDays) {
    return build(
        WeekDayExpression.SPECIFIC_WEEK_DAYS,
        WeekDayCronInput.builder(),
        toIntArray(DayOfWeek::getValue, weekDays));
  }

  public static WeekDayCronInput nthOccurrence(DayOfWeek weekDay, int nth) {
    return build(
        WeekDayExpression.NTH_OCCURRENCE, WeekDayCronInput.builder(), weekDay.getValue(), nth);
  }

  public static WeekDayCronInput lastWeekDayOfMonth(DayOfWeek weekDay) {
    return build(WeekDayExpression.LAST_OF_MONTH, WeekDayCronInput.builder(), weekDay.getValue());
  }

  private static <P extends PartExpression, C extends CronInput<P>> C build(
      P expression, CronInputBuilder<P, C> builder, int... arguments) {
    return builder.expression(expression).arguments(arguments).build();
  }

  private static <P extends PartExpression, C extends CronInput<P>> C specificIntervals(
      P expression,
      CronInputBuilder<P, C> builder,
      IntervalType intervalType,
      Interval... intervals) {
    return build(
        expression,
        builder,
        Arrays.stream(intervals)
            .map(s -> Interval.of(s.start(), s.end(), intervalType))
            .flatMapToInt(s -> IntStream.of(s.start(), s.end()))
            .toArray());
  }

  @SafeVarargs
  private static <T> int[] toIntArray(ToIntFunction<? super T> intMapper, T... values) {
    return Arrays.stream(values).mapToInt(intMapper).toArray();
  }
}
