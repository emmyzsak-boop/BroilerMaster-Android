package com.broilermaster.app;
import android.app.*;import android.content.*;import android.os.*;
public class TaskReminderReceiver extends BroadcastReceiver{
 public void onReceive(Context c,Intent in){int i=in.getIntExtra("i",0);Intent open=new Intent(c,MainActivity.class);PendingIntent pi=PendingIntent.getActivity(c,500+i,open,PendingIntent.FLAG_UPDATE_CURRENT|(Build.VERSION.SDK_INT>=23?PendingIntent.FLAG_IMMUTABLE:0));
 Notification.Builder b=Build.VERSION.SDK_INT>=26?new Notification.Builder(c,"broilermaster_tasks"):new Notification.Builder(c);
 b.setSmallIcon(android.R.drawable.ic_popup_reminder).setContentTitle("BroilerMaster reminder").setContentText(ReminderScheduler.TITLES[i]).setAutoCancel(true).setContentIntent(pi);
 ((NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE)).notify(700+i,b.build());ReminderScheduler.scheduleAll(c);}
}
