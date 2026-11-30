package org.autovpn.incy;
import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.os.SystemClock;
import android.os.Handler;
import android.os.Looper;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
public class WatchService extends AccessibilityService {
 private long last=-5000;
 private final Handler handler=new Handler(Looper.getMainLooper());
 private boolean vpnActive(){ ConnectivityManager cm=(ConnectivityManager)getSystemService(CONNECTIVITY_SERVICE); if(cm==null)return false; for(android.net.Network n:cm.getAllNetworks()){NetworkCapabilities c=cm.getNetworkCapabilities(n);if(c!=null&&c.hasTransport(NetworkCapabilities.TRANSPORT_VPN))return true;}return false;}
 private void connect(){if(vpnActive())return; long now=SystemClock.elapsedRealtime();if(now-last<5000)return;last=now;MainActivity.connect(this);}
 @Override protected void onServiceConnected(){super.onServiceConnected();getSharedPreferences("state",0).edit().putBoolean("connected",true).apply();}
 @Override public void onAccessibilityEvent(AccessibilityEvent e){if(e==null||e.getPackageName()==null)return;String p=e.getPackageName().toString();if(p.equals("com.openai.chatgpt")||p.equals("com.google.android.apps.bard")||p.equals("com.google.android.googlequicksearchbox"))connect();}
 @Override public void onInterrupt(){}
 @Override public void onDestroy(){getSharedPreferences("state",0).edit().putBoolean("connected",false).apply();handler.removeCallbacksAndMessages(null);super.onDestroy();}
}