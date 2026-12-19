package com.broilermaster.app;
import android.app.*;import android.content.*;import android.os.*;import java.util.*;
final class ReminderScheduler{
 static final String[] TIMES={"05:00","06:00","09:00","12:00","15:00","18:00","21:00","23:00"};
 static final String[] TITLES={"Lights ON + Check water","Morning Feeding + Check birds","Check temperature + Ventilation","Midday Feeding + Water Refill","Litter Check / Clean drinkers","Evening Feeding","Last Check + Record Mortality","Lights OFF"};
 static void scheduleAll(Context c){AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);if(am==null)return;
 for(int i=0;i<TIMES.length;i++){String[] p=TIMES[i].split(":");Calendar cal=Calendar.getInstance();cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(p[0]));cal.set(Calendar.MINUTE,Integer.parseInt(p[1]));cal.set(Calendar.SECOND,0);cal.set(Calendar.MILLISECOND,0);if(cal.getTimeInMillis()<=System.currentTimeMillis())cal.add(Calendar.DATE,1);
 Intent in=new Intent(c,TaskReminderReceiver.class);in.putExtra("i",i);PendingIntent pi=PendingIntent.getBroadcast(c,100+i,in,PendingIntent.FLAG_UPDATE_CURRENT|(Build.VERSION.SDK_INT>=23?PendingIntent.FLAG_IMMUTABLE:0));if(Build.VERSION.SDK_INT>=23)am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,cal.getTimeInMillis(),pi);else am.set(AlarmManager.RTC_WAKEUP,cal.getTimeInMillis(),pi);}
 }
}
