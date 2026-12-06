package com.timur.schoolschedule;
import android.app.*; import android.appwidget.*; import android.content.*; import android.os.SystemClock;
public class RefreshReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){ AppWidgetManager m=AppWidgetManager.getInstance(c); for(int id:m.getAppWidgetIds(new ComponentName(c,ScheduleWidget.class))) ScheduleWidget.draw(c,m,id); schedule(c); }
 static void schedule(Context c){ AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE); Intent i=new Intent(c,RefreshReceiver.class); PendingIntent p=PendingIntent.getBroadcast(c,42,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE); a.setInexactRepeating(AlarmManager.ELAPSED_REALTIME, SystemClock.elapsedRealtime()+60000,60000,p); }
}
