package com.amap.api.p213a.p214a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.WindowManager;
import com.amap.api.maps.model.Marker;

/* renamed from: com.amap.api.a.a.g */
/* loaded from: classes.dex */
public class SensorEventHelper implements SensorEventListener {

    /* renamed from: a */
    private SensorManager f9805a;

    /* renamed from: b */
    private Sensor f9806b;

    /* renamed from: d */
    private float f9808d;

    /* renamed from: e */
    private Context f9809e;

    /* renamed from: f */
    private IAMapDelegate f9810f;

    /* renamed from: g */
    private Marker f9811g;

    /* renamed from: c */
    private long f9807c = 0;

    /* renamed from: h */
    private boolean f9812h = true;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public SensorEventHelper(Context context, IAMapDelegate lmVar) {
        this.f9809e = context.getApplicationContext();
        this.f9810f = lmVar;
        try {
            this.f9805a = (SensorManager) context.getSystemService("sensor");
            if (this.f9805a != null) {
                this.f9806b = this.f9805a.getDefaultSensor(3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15050a() {
        Sensor sensor;
        SensorManager sensorManager = this.f9805a;
        if (sensorManager != null && (sensor = this.f9806b) != null) {
            sensorManager.registerListener(this, sensor, 3);
        }
    }

    /* renamed from: b */
    public void m15046b() {
        Sensor sensor;
        SensorManager sensorManager = this.f9805a;
        if (sensorManager != null && (sensor = this.f9806b) != null) {
            sensorManager.unregisterListener(this, sensor);
        }
    }

    /* renamed from: a */
    public void m15048a(Marker marker) {
        this.f9811g = marker;
    }

    /* renamed from: a */
    public void m15047a(boolean z) {
        this.f9812h = z;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            if (System.currentTimeMillis() - this.f9807c >= 100) {
                if ((this.f9810f.mo13956a() == null || this.f9810f.mo13956a().getAnimateionsCount() <= 0) && sensorEvent.sensor.getType() == 3) {
                    float a = (sensorEvent.values[0] + m15049a(this.f9809e)) % 360.0f;
                    if (a > 180.0f) {
                        a -= 360.0f;
                    } else if (a < -180.0f) {
                        a += 360.0f;
                    }
                    if (Math.abs(this.f9808d - a) >= 3.0f) {
                        if (Float.isNaN(a)) {
                            a = 0.0f;
                        }
                        this.f9808d = a;
                        if (this.f9811g != null) {
                            if (this.f9812h) {
                                this.f9810f.mo13934a(CameraUpdateFactoryDelegate.m13816d(this.f9808d));
                                this.f9811g.setRotateAngle(-this.f9808d);
                            } else {
                                this.f9811g.setRotateAngle(360.0f - this.f9808d);
                            }
                        }
                        this.f9807c = System.currentTimeMillis();
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static int m15049a(Context context) {
        WindowManager windowManager;
        if (!(context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null)) {
            switch (windowManager.getDefaultDisplay().getRotation()) {
                case 0:
                    return 0;
                case 1:
                    return 90;
                case 2:
                    return 180;
                case 3:
                    return -90;
            }
        }
        return 0;
    }
}
