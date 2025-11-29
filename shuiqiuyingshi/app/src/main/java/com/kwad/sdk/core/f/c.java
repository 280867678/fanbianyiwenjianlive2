package com.kwad.sdk.core.f;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.umeng.analytics.pro.am;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private AdMatrixInfo.RotateInfo f3297a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f3298b = true;
    private long c = 0;
    private double d = 9.999999717180685E-10d;
    private double[] e = {0.0d, 0.0d, 0.0d};
    private double[] f = {0.0d, 0.0d, 0.0d};
    private com.kwad.sdk.core.f.a g;
    private a h;

    /* loaded from: classes6.dex */
    class a implements SensorEventListener {
        private a() {
        }

        /* synthetic */ a(c cVar, byte b2) {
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
            if (c.this.c != 0) {
                double d = (sensorEvent.timestamp - c.this.c) * c.this.d;
                double[] dArr = c.this.f;
                dArr[0] = dArr[0] + Math.toDegrees(f * d);
                double[] dArr2 = c.this.f;
                dArr2[1] = dArr2[1] + Math.toDegrees(f2 * d);
                double[] dArr3 = c.this.f;
                dArr3[2] = dArr3[2] + Math.toDegrees(f3 * d);
                c.this.b();
                c.this.c();
            }
            c.this.c = sensorEvent.timestamp;
        }
    }

    public c(AdMatrixInfo.RotateInfo rotateInfo) {
        this.f3297a = rotateInfo;
    }

    private boolean a(int i, double d, int i2) {
        if (d <= 0.0d || Math.abs(this.f[i]) < d) {
            return false;
        }
        double[] dArr = this.f;
        return (dArr[i] <= 0.0d || i2 != 1) && (dArr[i] >= 0.0d || i2 != 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (!this.f3298b) {
            return;
        }
        if (Math.abs(this.f[0]) > Math.abs(this.e[0])) {
            this.e[0] = this.f[0];
        }
        if (Math.abs(this.f[1]) > Math.abs(this.e[1])) {
            this.e[1] = this.f[1];
        }
        if (Math.abs(this.f[2]) <= Math.abs(this.e[2])) {
            return;
        }
        this.e[2] = this.f[2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        AdMatrixInfo.RotateInfo rotateInfo;
        if (!this.f3298b || (rotateInfo = this.f3297a) == null || this.g == null) {
            return;
        }
        if (!a(0, rotateInfo.x.rotateDegree, this.f3297a.x.direction) && !a(1, this.f3297a.y.rotateDegree, this.f3297a.y.direction) && !a(2, this.f3297a.z.rotateDegree, this.f3297a.z.direction)) {
            return;
        }
        this.f3298b = false;
        this.g.b(d());
        this.f = new double[]{0.0d, 0.0d, 0.0d};
        this.e = new double[]{0.0d, 0.0d, 0.0d};
    }

    private String d() {
        return "{\"x\": " + this.e[0] + ",\"y\":" + this.e[1] + ",\"z\":" + this.e[2] + "}";
    }

    public final synchronized void a() {
        this.f3298b = true;
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService(am.ac);
        Sensor defaultSensor = sensorManager.getDefaultSensor(4);
        if (defaultSensor != null) {
            if (this.h == null) {
                this.h = new a(this, (byte) 0);
            }
            sensorManager.registerListener(this.h, defaultSensor, 2);
            return;
        }
        com.kwad.sdk.core.f.a aVar = this.g;
        if (aVar == null) {
            return;
        }
        aVar.n();
    }

    public final void a(com.kwad.sdk.core.f.a aVar) {
        this.g = aVar;
    }

    public final void a(AdMatrixInfo.RotateInfo rotateInfo) {
        this.f3297a = rotateInfo;
    }

    public final synchronized void b(Context context) {
        if (context != null) {
            if (this.h != null) {
                ((SensorManager) context.getSystemService(am.ac)).unregisterListener(this.h);
                this.h = null;
            }
        }
    }
}
