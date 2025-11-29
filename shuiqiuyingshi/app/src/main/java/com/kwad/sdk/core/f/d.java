package com.kwad.sdk.core.f;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.am;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private float f3300a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f3301b = true;
    private b c;
    private a d;

    /* loaded from: classes6.dex */
    class a implements SensorEventListener {
        private a() {
        }

        /* synthetic */ a(d dVar, byte b2) {
            this();
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float f = sensorEvent.values[0];
            float f2 = sensorEvent.values[1];
            float f3 = sensorEvent.values[2];
            double sqrt = Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
            if (!d.this.f3301b || sqrt < d.this.f3300a || d.this.c == null) {
                return;
            }
            d.this.f3301b = false;
            d.this.c.a(sqrt);
        }
    }

    public d(float f) {
        if (f <= 0.0f) {
            this.f3300a = 5.0f;
        } else {
            this.f3300a = f;
        }
    }

    public final synchronized void a() {
        this.f3301b = true;
    }

    public final void a(float f) {
        this.f3300a = f;
    }

    public final void a(Context context) {
        if (context == null) {
            com.kwad.sdk.core.d.b.a("ShakeDetector", "startDetect context is null");
            return;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService(am.ac);
        Sensor defaultSensor = sensorManager.getDefaultSensor(10);
        if (defaultSensor != null) {
            if (this.d == null) {
                this.d = new a(this, (byte) 0);
            }
            sensorManager.registerListener(this.d, defaultSensor, 2);
            return;
        }
        b bVar = this.c;
        if (bVar != null) {
            bVar.d();
        }
        com.kwad.sdk.core.d.b.a("ShakeDetector", "startDetect default linear acceleration is null");
    }

    public final void a(b bVar) {
        this.c = bVar;
    }

    public final synchronized void b(Context context) {
        if (context != null) {
            if (this.d != null) {
                ((SensorManager) context.getSystemService(am.ac)).unregisterListener(this.d);
                this.d = null;
            }
        }
    }
}
