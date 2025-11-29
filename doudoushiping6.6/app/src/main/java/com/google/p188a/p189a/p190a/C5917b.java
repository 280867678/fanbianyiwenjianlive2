package com.google.p188a.p189a.p190a;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.umeng.commonsdk.proguard.C16041ao;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.a.a.a.b */
/* loaded from: classes4.dex */
public class C5917b implements AbstractC5921d {

    /* renamed from: a */
    private static final String f17082a = "b";

    /* renamed from: b */
    private boolean f17083b;

    /* renamed from: c */
    private SensorManager f17084c;

    /* renamed from: d */
    private Looper f17085d;

    /* renamed from: e */
    private SensorEventListener f17086e;

    /* renamed from: f */
    private final ArrayList<SensorEventListener> f17087f;

    /* renamed from: g */
    private int f17088g;

    public C5917b(SensorManager sensorManager, int i) {
        this.f17087f = new ArrayList<>();
        this.f17084c = sensorManager;
        this.f17088g = i;
    }

    public C5917b(SensorManager sensorManager) {
        this(sensorManager, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Sensor m51231d() {
        if (Build.MANUFACTURER.equals("HTC")) {
            return null;
        }
        return this.f17084c.getDefaultSensor(16);
    }

    @Override // com.google.p188a.p189a.p190a.AbstractC5921d
    /* renamed from: a */
    public void mo51216a() {
        if (!this.f17083b) {
            this.f17086e = new SensorEventListener() { // from class: com.google.a.a.a.b.1
                @Override // android.hardware.SensorEventListener
                public void onSensorChanged(SensorEvent sensorEvent) {
                    synchronized (C5917b.this.f17087f) {
                        Iterator it2 = C5917b.this.f17087f.iterator();
                        while (it2.hasNext()) {
                            ((SensorEventListener) it2.next()).onSensorChanged(sensorEvent);
                        }
                    }
                }

                @Override // android.hardware.SensorEventListener
                public void onAccuracyChanged(Sensor sensor, int i) {
                    synchronized (C5917b.this.f17087f) {
                        Iterator it2 = C5917b.this.f17087f.iterator();
                        while (it2.hasNext()) {
                            ((SensorEventListener) it2.next()).onAccuracyChanged(sensor, i);
                        }
                    }
                }
            };
            HandlerThread handlerThread = new HandlerThread(C16041ao.f49848aa) { // from class: com.google.a.a.a.b.2
                @Override // android.os.HandlerThread
                protected void onLooperPrepared() {
                    Handler handler = new Handler(Looper.myLooper());
                    C5917b.this.f17084c.registerListener(C5917b.this.f17086e, C5917b.this.f17084c.getDefaultSensor(1), C5917b.this.f17088g, handler);
                    Sensor d = C5917b.this.m51231d();
                    if (d == null) {
                        Log.i(C5917b.f17082a, "Uncalibrated gyroscope unavailable, default to regular gyroscope.");
                        d = C5917b.this.f17084c.getDefaultSensor(4);
                    }
                    C5917b.this.f17084c.registerListener(C5917b.this.f17086e, d, C5917b.this.f17088g, handler);
                }
            };
            handlerThread.start();
            this.f17085d = handlerThread.getLooper();
            this.f17083b = true;
        }
    }

    @Override // com.google.p188a.p189a.p190a.AbstractC5921d
    /* renamed from: b */
    public void mo51214b() {
        if (this.f17083b) {
            this.f17084c.unregisterListener(this.f17086e);
            this.f17086e = null;
            this.f17085d.quit();
            this.f17085d = null;
            this.f17083b = false;
        }
    }

    @Override // com.google.p188a.p189a.p190a.AbstractC5921d
    /* renamed from: a */
    public void mo51215a(SensorEventListener sensorEventListener) {
        synchronized (this.f17087f) {
            this.f17087f.add(sensorEventListener);
        }
    }

    @Override // com.google.p188a.p189a.p190a.AbstractC5921d
    /* renamed from: b */
    public void mo51213b(SensorEventListener sensorEventListener) {
        synchronized (this.f17087f) {
            this.f17087f.remove(sensorEventListener);
        }
    }
}
