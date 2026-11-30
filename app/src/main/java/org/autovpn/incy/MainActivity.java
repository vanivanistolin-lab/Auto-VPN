package org.autovpn.incy;
import android.app.*; import android.os.*; import android.content.*; import android.provider.Settings; import android.widget.*;
public class MainActivity extends Activity {
 static void connect(Context c){Intent i=new Intent("llc.itdev.incy.CONNECT");i.setClassName("llc.itdev.incy","llc.itdev.incy.receiver.VpnIntentReceiver");c.sendBroadcast(i);}
 boolean allowed(){AppOpsManager a=(AppOpsManager)getSystemService(APP_OPS_SERVICE);return a.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS,android.os.Process.myUid(),getPackageName())==AppOpsManager.MODE_ALLOWED;}
 public void onCreate(Bundle b){super.onCreate(b);LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(32,64,32,32);TextView t=new TextView(this);t.setText("Auto VPN 1.2\n\n1. Разрешите доступ к статистике использования.\n2. Вернитесь и нажмите Запустить.\nСлужба отслеживает запуск ChatGPT, Gemini и Google локально. VPN остаётся включённым.");t.setTextSize(18);l.addView(t);
 Button a=new Button(this);a.setText("1. Доступ к статистике");a.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)));l.addView(a);
 Button s=new Button(this);s.setText("2. Запустить");s.setOnClickListener(v->{if(!allowed()){Toast.makeText(this,"Сначала разрешите статистику",1).show();return;}if(Build.VERSION.SDK_INT>=33&&checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=0)requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},1);startForegroundService(new Intent(this,WatchService.class));Toast.makeText(this,"Служба запущена",0).show();});l.addView(s);
 Button stop=new Button(this);stop.setText("Остановить");stop.setOnClickListener(v->stopService(new Intent(this,WatchService.class)));l.addView(stop);
 Button test=new Button(this);test.setText("Проверить INCY");test.setOnClickListener(v->connect(this));l.addView(test);setContentView(l);}
}