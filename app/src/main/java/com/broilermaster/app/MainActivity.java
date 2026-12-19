package com.broilermaster.app;
import android.Manifest;import android.app.*;import android.content.*;import android.content.pm.PackageManager;import android.os.*;import android.webkit.*;import android.view.*;
public class MainActivity extends Activity{
 WebView web;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xff124f2c);getWindow().setNavigationBarColor(0xff124f2c);
 if(Build.VERSION.SDK_INT>=26){NotificationChannel c=new NotificationChannel("broilermaster_tasks","Farm task reminders",NotificationManager.IMPORTANCE_HIGH);c.setDescription("Daily broiler farm task reminders");getSystemService(NotificationManager.class).createNotificationChannel(c);}
 web=new WebView(this);WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);s.setAllowFileAccess(true);s.setSupportZoom(false);web.setWebViewClient(new WebViewClient());web.setWebChromeClient(new WebChromeClient());setContentView(web);web.loadUrl("file:///android_asset/index.html");ReminderScheduler.scheduleAll(this);
 if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},50);
 }
 public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}
