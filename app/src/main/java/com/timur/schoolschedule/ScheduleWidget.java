package com.timur.schoolschedule;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import java.util.Calendar;

public class ScheduleWidget extends AppWidgetProvider {

    static class Lesson {
        String name, cab;
        int startMin, endMin;
        Lesson(String n, String c, int sh, int sm, int eh, int em) {
            name = n; cab = c; startMin = sh * 60 + sm; endMin = eh * 60 + em;
        }
    }

    private static Lesson[] getLessons(int dayOfWeek) {
        switch (dayOfWeek) {
            case Calendar.MONDAY:
                return new Lesson[]{
                    new Lesson("1. Алгебра", "каб. 1", 13, 0, 13, 40),
                    new Lesson("2. Русский язык", "каб. 1", 13, 45, 14, 25),
                    new Lesson("3. Информатика", "каб. 1", 14, 40, 15, 20),
                    new Lesson("4. Литература", "каб. 1", 15, 35, 16, 15),
                    new Lesson("5. География", "каб. 1", 16, 20, 17, 0),
                    new Lesson("6. Биология", "каб. 1", 17, 5, 17, 45),
                    new Lesson("7. РОВ", "каб. 1", 17, 50, 18, 30)
                };
            case Calendar.TUESDAY:
                return new Lesson[]{
                    new Lesson("1. Геометрия", "каб. 1", 13, 0, 13, 40),
                    new Lesson("2. География", "каб. 1", 13, 45, 14, 25),
                    new Lesson("3. Литература", "каб. 1", 14, 40, 15, 20),
                    new Lesson("4. Русский язык", "каб. 1", 15, 35, 16, 15),
                    new Lesson("5. История", "каб. 14", 16, 20, 17, 0),
                    new Lesson("6. Физ-ра", "каб. 25", 17, 5, 17, 45),
                    new Lesson("7. Английский язык", "каб. 15", 17, 50, 18, 30)
                };
            case Calendar.WEDNESDAY:
                return new Lesson[]{
                    new Lesson("1. Алгебра", "каб. 1", 13, 0, 13, 40),
                    new Lesson("2. Русский язык", "каб. 1", 13, 45, 14, 25),
                    new Lesson("3. Физика", "каб. 9", 14, 40, 15, 20),
                    new Lesson("4. История", "каб. 14", 15, 35, 16, 15),
                    new Lesson("5. Труд (технология)", "каб. 1", 16, 20, 17, 0),
                    new Lesson("6. Труд (технология)", "каб. 1", 17, 5, 17, 45),
                    new Lesson("7. Башкирский язык", "каб. 5", 17, 50, 18, 30)
                };
            case Calendar.THURSDAY:
                return new Lesson[]{
                    new Lesson("1. Алгебра", "каб. 1", 13, 0, 13, 40),
                    new Lesson("2. Геометрия", "каб. 1", 13, 45, 14, 25),
                    new Lesson("3. Родной русский", "каб. 4", 14, 40, 15, 20),
                    new Lesson("4. Английский язык", "каб. 15", 15, 35, 16, 15),
                    new Lesson("5. История", "каб. 14", 16, 20, 17, 0),
                    new Lesson("6. ИЗО", "каб. 2", 17, 5, 17, 45),
                    new Lesson("7. РМГ", "каб. 1", 17, 50, 18, 30)
                };
            case Calendar.FRIDAY:
                return new Lesson[]{
                    new Lesson("1. Вероятность и стат.", "каб. 1", 13, 0, 13, 40),
                    new Lesson("2. Физика", "каб. 9", 13, 45, 14, 25),
                    new Lesson("3. Физ-ра", "каб. 25", 14, 40, 15, 20),
                    new Lesson("4. Русский язык", "каб. 1", 15, 35, 16, 15),
                    new Lesson("5. Музыка", "каб. 1", 16, 20, 17, 0),
                    new Lesson("6. Английский язык", "каб. 15", 17, 5, 17, 45)
                };
            default:
                return new Lesson[0];
        }
    }

    private static String getDayName(int day) {
        switch (day) {
            case Calendar.MONDAY: return "ПОНЕДЕЛЬНИК • ДО ЗВОНКА";
            case Calendar.TUESDAY: return "ВТОРНИК • ДО ЗВОНКА";
            case Calendar.WEDNESDAY: return "СРЕДА • ДО ЗВОНКА";
            case Calendar.THURSDAY: return "ЧЕТВЕРГ • ДО ЗВОНКА";
            case Calendar.FRIDAY: return "ПЯТНИЦА • ДО ЗВОНКА";
            case Calendar.SATURDAY: return "СУББОТА";
            default: return "ВОСКРЕСЕНЬЕ";
        }
    }

    private static String fmtMin(int diff) {
        if (diff <= 0) return "0 мин";
        int h = diff / 60;
        int m = diff % 60;
        if (h > 0) return String.format("%dч %02dм", h, m);
        return m + " мин";
    }

    private static String fmtClock(int totalMin) {
        return String.format("%02d:%02d", totalMin / 60, totalMin % 60);
    }

    public static void updateAll(Context context) {
        AppWidgetManager mgr = AppWidgetManager.getInstance(context);
        int[] ids = mgr.getAppWidgetIds(new ComponentName(context, ScheduleWidget.class));
        Calendar now = Calendar.getInstance();
        int day = now.get(Calendar.DAY_OF_WEEK);
        int curMin = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE);
        Lesson[] lessons = getLessons(day);

        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget);
        views.setTextViewText(R.id.tv_day, getDayName(day));

        Intent clickIntent = new Intent(context, RefreshReceiver.class);
        PendingIntent pi = PendingIntent.getBroadcast(context, 0, clickIntent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widget_root, pi);

        if (lessons.length == 0) {
            views.setTextViewText(R.id.tv_title, "Выходной");
            views.setTextViewText(R.id.tv_cab, "Уроков нет");
            views.setTextViewText(R.id.tv_timer, "CHILL");
            views.setTextViewText(R.id.tv_next_lessons, "Отдыхай перед новой неделей");
        } else {
            int currentIdx = -1;
            boolean inBreak = false;

            for (int i = 0; i < lessons.length; i++) {
                if (curMin < lessons[i].startMin) {
                    currentIdx = i;
                    inBreak = true;
                    break;
                } else if (curMin < lessons[i].endMin) {
                    currentIdx = i;
                    inBreak = false;
                    break;
                }
            }

            if (currentIdx == -1) {
                views.setTextViewText(R.id.tv_title, "Уроки закончились");
                views.setTextViewText(R.id.tv_cab, "Можно домой");
                views.setTextViewText(R.id.tv_timer, "DONE");
                views.setTextViewText(R.id.tv_next_lessons, "На сегодня всё");
            } else {
                Lesson active = lessons[currentIdx];
                if (inBreak) {
                    views.setTextViewText(R.id.tv_title, "Далее: " + active.name);
                    views.setTextViewText(R.id.tv_cab, "Начало в " + fmtClock(active.startMin) + " • " + active.cab);
                    views.setTextViewText(R.id.tv_timer, fmtMin(active.startMin - curMin));
                } else {
                    views.setTextViewText(R.id.tv_title, active.name);
                    views.setTextViewText(R.id.tv_cab, "Конец в " + fmtClock(active.endMin) + " • " + active.cab);
                    views.setTextViewText(R.id.tv_timer, fmtMin(active.endMin - curMin));
                }

                StringBuilder sb = new StringBuilder();
                int count = 0;
                for (int j = currentIdx + 1; j < lessons.length && count < 3; j++) {
                    if (count > 0) sb.append("\n");
                    sb.append(lessons[j].name)
                      .append(" • ")
                      .append(fmtClock(lessons[j].startMin))
                      .append(" (")
                      .append(lessons[j].cab)
                      .append(")");
                    count++;
                }
                views.setTextViewText(R.id.tv_next_lessons, count > 0 ? sb.toString() : "Это последний урок на сегодня");
            }
        }

        for (int id : ids) {
            mgr.updateAppWidget(id, views);
        }
        scheduleNextMinute(context);
    }

    private static void scheduleNextMinute(Context context) {
        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(context, RefreshReceiver.class);
        PendingIntent pi = PendingIntent.getBroadcast(context, 1, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        long nextMin = ((System.currentTimeMillis() / 60000L) + 1L) * 60000L;
        if (am != null) {
            am.setAndAllowWhileIdle(AlarmManager.RTC, nextMin, pi);
        }
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        updateAll(context);
    }
}
