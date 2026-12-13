package com.elit21.autokeyguard;
import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.*;
import android.widget.*;
import java.util.ArrayList;
public class MainActivity extends Activity {
 private SeekBar sensitivity; private CheckBox audio, ble, autoAlarm; private TextView status;
 private final Handler handler=new Handler(Looper.getMainLooper());
 private final Runnable refresh=new Runnable(){public void run(){status.setText(GuardService.status+"\nSignaux BLE : "+GuardService.count+" | Alertes : "+GuardService.alerts+"\nBluetooth classique : "+GuardService.classicCount+"\nWi-Fi 2,4 / 5 / 6 GHz : "+GuardService.wifi24+" / "+GuardService.wifi5+" / "+GuardService.wifi6+"\n"+GuardService.radioStatus+"\n"+GuardService.experimentStatus);handler.postDelayed(this,500);}};
 @Override public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(24,48,24,24);ScrollView sc=new ScrollView(this);sc.addView(l);setContentView(sc);
 TextView title=new TextView(this);title.setText("AutoKey Guard 1.3.0");title.setTextSize(28);l.addView(title);status=new TextView(this);l.addView(status);
 ble=new CheckBox(this);ble.setText("Surveillance radio : BLE, Bluetooth classique, Wi-Fi");ble.setChecked(true);l.addView(ble);audio=new CheckBox(this);audio.setText("Surveillance acoustique expérimentale");audio.setChecked(false);audio.setVisibility(android.view.View.GONE);l.addView(audio);autoAlarm=new CheckBox(this);autoAlarm.setText("Sirène automatique sur anomalies BLE/audio (faux positifs possibles)");autoAlarm.setEnabled(false);autoAlarm.setText("Sirène automatique verrouillée : signature non validée");l.addView(autoAlarm);
 TextView label=new TextView(this);label.setText("Seuil BLE : -55 dBm");l.addView(label);sensitivity=new SeekBar(this);sensitivity.setMax(50);sensitivity.setProgress(35);l.addView(sensitivity);sensitivity.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar s,int p,boolean u){label.setText("Seuil BLE : "+(p-90)+" dBm");GuardService.threshold=p-90;}public void onStartTrackingTouch(SeekBar s){}public void onStopTrackingTouch(SeekBar s){}});
 button(l,"Activer la surveillance",()->start(false));button(l,"Tester la sirène (10 secondes)",()->start(true));button(l,"Couper la sirène",()->send("MUTE"));button(l,"Arrêter la surveillance",()->stopService(new Intent(this,GuardService.class)));
 TextView w=new TextView(this);w.setText("Les alertes signalent des anomalies, pas une copie de clé. Des appareils ordinaires peuvent les déclencher. Ne confrontez personne sur cette seule base. Le microphone ne capte pas les fréquences radio des clés. Aucun audio enregistré.");l.addView(w); }
 private void button(LinearLayout l,String t,Runnable r){Button b=new Button(this);b.setText(t);l.addView(b);b.setOnClickListener(v->r.run());}
 private void send(String action){if(GuardService.active)startService(new Intent(this,GuardService.class).setAction(action));}
 private boolean pendingTest;
 private void start(boolean test){if(test&&GuardService.active){send("TEST");return;} if(!ble.isChecked()&&!audio.isChecked()){status.setText("Choisir un capteur");return;} ArrayList<String> p=new ArrayList<>();if(ble.isChecked()){if(Build.VERSION.SDK_INT>=31){p.add(Manifest.permission.BLUETOOTH_SCAN);p.add(Manifest.permission.BLUETOOTH_CONNECT);}p.add(Manifest.permission.ACCESS_FINE_LOCATION);p.add(Manifest.permission.ACCESS_COARSE_LOCATION);}if(audio.isChecked())p.add(Manifest.permission.RECORD_AUDIO);if(Build.VERSION.SDK_INT>=33)p.add(Manifest.permission.POST_NOTIFICATIONS);boolean missing=false;for(String x:p)if(checkSelfPermission(x)!=PackageManager.PERMISSION_GRANTED)missing=true;if(missing){pendingTest=test;requestPermissions(p.toArray(new String[0]),1);return;} launch(test);}
 private void launch(boolean test){Intent i=new Intent(this,GuardService.class).setAction("START").putExtra("ble",ble.isChecked()).putExtra("audio",audio.isChecked()).putExtra("autoAlarm",autoAlarm.isChecked()).putExtra("threshold",sensitivity.getProgress()-90).putExtra("test",test);if(Build.VERSION.SDK_INT>=26)startForegroundService(i);else startService(i);}
 @Override public void onRequestPermissionsResult(int r,String[] p,int[] g){super.onRequestPermissionsResult(r,p,g);if(r==1){for(int x:g)if(x!=PackageManager.PERMISSION_GRANTED){Toast.makeText(this,"Permission refusée",Toast.LENGTH_LONG).show();return;}launch(pendingTest);}}
 @Override protected void onStart(){super.onStart();handler.post(refresh);}@Override protected void onStop(){handler.removeCallbacks(refresh);super.onStop();}
}
