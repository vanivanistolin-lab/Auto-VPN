package org.autovpn.incy;
import android.accessibilityservice.AccessibilityService; import android.view.accessibility.AccessibilityEvent; import android.os.SystemClock;
public class WatchService extends AccessibilityService {
 private long last=-3000;
 @Override public void onAccessibilityEvent(AccessibilityEvent e){ if(e==null||e.getPackageName()==null)return; String p=e.getPackageName().toString(); if(!p.equals("com.openai.chatgpt")&&!p.equals("com.google.android.apps.bard"))return; long now=SystemClock.elapsedRealtime(); if(now-last<3000)return; last=now; MainActivity.connect(this); }
 @Override public void onInterrupt(){}
}