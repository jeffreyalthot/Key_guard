package com.elit21.autokeyguard;
import java.util.*;
/** Observables Android uniquement : ni spectre brut ni preuve de copie. */
public final class RadioExperiment {
 private int n; private double sum; private final ArrayList<Double> rates=new ArrayList<>(), levels=new ArrayList<>();
 private final Map<String,Integer> previous=new HashMap<>(); private long wifiStamp; private double wifiDelta=Double.NaN; private int wifiChanges; private long anomalies;
 public void reset(){n=0;sum=0;rates.clear();levels.clear();previous.clear();wifiStamp=0;wifiDelta=Double.NaN;wifiChanges=0;anomalies=0;}
 public void ble(int rssi){n++;sum+=rssi;}
 public void wifi(String id,int rssi,long stamp){if(id==null)return;Integer old=previous.get(id);if(previous.size()<1024||old!=null)previous.put(id,rssi);if(old!=null){if(stamp>wifiStamp+1000000){wifiDelta=0;wifiChanges=0;}wifiDelta=(Double.isNaN(wifiDelta)?0:wifiDelta)+Math.abs(rssi-old);wifiChanges++;}wifiStamp=Math.max(stamp,wifiStamp);}
 private static double median(List<Double> a){ArrayList<Double>b=new ArrayList<>(a);Collections.sort(b);int n=b.size();return n%2==0?(b.get(n/2-1)+b.get(n/2))/2:b.get(n/2);}
 private static double score(List<Double> a,double x,double floor){double m=median(a);ArrayList<Double>d=new ArrayList<>();for(double v:a)d.add(Math.abs(v-m));return Math.abs(x-m)/Math.max(floor,1.4826*median(d));}
 public String tick(){double rate=n/5.0,level=n==0?Double.NaN:sum/n;n=0;sum=0;String result; if(rates.size()<24){rates.add(rate);if(!Double.isNaN(level))levels.add(level);result="Étalonnage BLE : "+rates.size()+"/24 (120 s)";}else{double z=score(rates,rate,1);if(levels.size()>=12&&!Double.isNaN(level))z=Math.max(z,score(levels,level,4));boolean unusual=z>=5;if(unusual)anomalies++;else{rates.add(rate);rates.remove(0);if(!Double.isNaN(level)){levels.add(level);if(levels.size()>24)levels.remove(0);}}result=String.format(Locale.ROOT,"Écart BLE : %.2f | fenêtres atypiques : %d | %s",z,anomalies,unusual?"non attribuable":"référence");}return result+"\nWi-Fi 2,4 GHz : "+(wifiChanges==0?"aucune comparaison fraîche disponible":String.format(Locale.ROOT,"dernier écart moyen %.1f dB (pas une mesure du bruit)",wifiDelta/wifiChanges))+"\nCopie de clé : indéterminable ; sirène manuelle seulement.";}
}
