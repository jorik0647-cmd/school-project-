package com.timur.schoolschedule;
import android.appwidget.*; import android.content.*; import android.widget.RemoteViews; import java.util.*;
public class ScheduleWidget extends AppWidgetProvider {
static String[][][] W={
{{"Алгебра","13:00","13:40","1"},{"Русский язык","13:45","14:25","1"},{"Информатика","14:40","15:20","1"},{"Литература","15:35","16:15","1"},{"География","16:20","17:00","1"},{"Биология","17:05","17:45","1"},{"РОВ / РМГ","17:45","18:30","—"}},
{{"Геометрия","13:00","13:40","1"},{"География","13:45","14:25","1"},{"Литература","14:40","15:20","1"},{"Русский язык","15:35","16:15","1"},{"История","16:20","17:00","14"},{"Физкультура","17:05","17:45","25"},{"Английский язык","17:50","18:30","15"}},
{{"Алгебра","13:00","13:40","1"},{"Русский язык","13:45","14:25","1"},{"Физика","14:40","15:20","9"},{"История","15:35","16:15","14"},{"Труд","16:20","17:00","1"},{"Труд","17:05","17:45","1"},{"Башкирский язык","17:50","18:30","5"}},
{{"Алгебра","13:00","13:40","1"},{"Геометрия","13:45","14:25","1"},{"Родной русский язык","14:40","15:20","4"},{"Английский язык","15:35","16:15","15"},{"История","16:20","17:00","14"},{"Изо","17:05","17:45","2"},{"РОВ / РМГ","17:45","18:30","—"}},
{{"Вероятность и статистика","13:00","13:40","1"},{"Физика","13:45","14:25","9"},{"Физкультура","14:40","15:20","25"},{"Русский язык","15:35","16:15","1"},{"Музыка","16:20","17:00","1"},{"Английский язык","17:05","17:45","15"}}};
public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int id:ids) draw(c,m,id); RefreshReceiver.schedule(c);}
static void draw(Context c,AppWidgetManager m,int id){Calendar n=Calendar.getInstance(); int d=n.get(Calendar.DAY_OF_WEEK)-2; String title="Выходной",sub="Уроков больше нет",timer="Отдыхай!",room="";
if(d>=0&&d<5){title=new String[]{"ПОНЕДЕЛЬНИК","ВТОРНИК","СРЕДА","ЧЕТВЕРГ","ПЯТНИЦА"}[d]; long now=n.getTimeInMillis(); boolean found=false;
for(String[] a:W[d]){String[] p=a[1].split(":"),q=a[2].split(":"); Calendar s=(Calendar)n.clone(),e=(Calendar)n.clone(); s.set(Calendar.HOUR_OF_DAY,Integer.parseInt(p[0]));s.set(Calendar.MINUTE,Integer.parseInt(p[1]));s.set(Calendar.SECOND,0);e.set(Calendar.HOUR_OF_DAY,Integer.parseInt(q[0]));e.set(Calendar.MINUTE,Integer.parseInt(q[1]));e.set(Calendar.SECOND,0); if(now<e.getTimeInMillis()){long target=now>=s.getTimeInMillis()?e.getTimeInMillis():s.getTimeInMillis();long mins=Math.max(0,(target-now)/60000);sub=a[0];room="Кабинет "+a[3];timer=(now>=s.getTimeInMillis()?"До конца урока: ":"До урока: ")+mins+" мин";found=true;break;}}
if(!found){sub="Уроков больше нет";timer="До завтра — отдыхай";}}
RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);v.setTextViewText(R.id.day,title);v.setTextViewText(R.id.subject,sub);v.setTextViewText(R.id.timer,timer);v.setTextViewText(R.id.room,room);m.updateAppWidget(id,v);}
}