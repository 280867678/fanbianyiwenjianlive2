package com.mixpanel.android.viewcrawler;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.mixpanel.android.util.C8435f;

/* renamed from: com.mixpanel.android.viewcrawler.d */
/* loaded from: classes3.dex */
class C8456d implements SensorEventListener {

    /* renamed from: f */
    private static final float f27303f = 7.8f;

    /* renamed from: g */
    private static final float f27304g = 11.8f;

    /* renamed from: h */
    private static final long f27305h = 250000000;

    /* renamed from: i */
    private static final long f27306i = 1000000000;

    /* renamed from: j */
    private static final int f27307j = -1;

    /* renamed from: k */
    private static final int f27308k = 0;

    /* renamed from: l */
    private static final int f27309l = 1;

    /* renamed from: m */
    private static final int f27310m = 0;

    /* renamed from: n */
    private static final int f27311n = 1;

    /* renamed from: o */
    private static final float f27312o = 0.7f;

    /* renamed from: p */
    private static final String f27313p = "MixpanelAPI.FlipGesture";

    /* renamed from: a */
    private int f27314a = -1;

    /* renamed from: b */
    private int f27315b = 0;

    /* renamed from: c */
    private long f27316c = -1;

    /* renamed from: d */
    private final float[] f27317d = new float[3];

    /* renamed from: e */
    private final AbstractC8457a f27318e;

    /* renamed from: com.mixpanel.android.viewcrawler.d$a */
    /* loaded from: classes3.dex */
    public interface AbstractC8457a {
        /* renamed from: a */
        void mo42294a();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public C8456d(AbstractC8457a aVar) {
        this.f27318e = aVar;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] a = m42337a(sensorEvent.values);
        int i = this.f27315b;
        float f = (a[0] * a[0]) + (a[1] * a[1]) + (a[2] * a[2]);
        this.f27315b = 0;
        if (a[2] > f27303f && a[2] < f27304g) {
            this.f27315b = -1;
        }
        if (a[2] < -7.8f && a[2] > -11.8f) {
            this.f27315b = 1;
        }
        if (f < 60.840004f || f > 139.24f) {
            this.f27315b = 0;
        }
        if (i != this.f27315b) {
            this.f27316c = sensorEvent.timestamp;
        }
        long j = sensorEvent.timestamp - this.f27316c;
        int i2 = this.f27315b;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 == 1 && j > f27305h && this.f27314a == 0) {
                    C8435f.m42394a(f27313p, "Flip gesture begun");
                    this.f27314a = 1;
                }
            } else if (j > 1000000000 && this.f27314a != 0) {
                C8435f.m42394a(f27313p, "Flip gesture abandoned");
                this.f27314a = 0;
            }
        } else if (j > f27305h && this.f27314a == 1) {
            C8435f.m42394a(f27313p, "Flip gesture completed");
            this.f27314a = 0;
            this.f27318e.mo42294a();
        }
    }

    /* renamed from: a */
    private float[] m42337a(float[] fArr) {
        int i = 0;
        while (i < 3) {
            float[] fArr2 = this.f27317d;
            float f = i < fArr2.length ? fArr2[i] : 0.0f;
            this.f27317d[i] = f + ((fArr[i] - f) * f27312o);
            i++;
        }
        return this.f27317d;
    }
}
