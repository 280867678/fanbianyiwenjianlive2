package com.google.android.exoplayer2.p323ui.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.google.android.exoplayer2.video.p325a0.C4577c;
import com.taobao.sophix.PatchStatus;

/* renamed from: com.google.android.exoplayer2.ui.spherical.d */
/* loaded from: classes.dex */
final class C4446d implements SensorEventListener {

    /* renamed from: a */
    private final float[] f17248a = new float[16];

    /* renamed from: b */
    private final float[] f17249b = new float[16];

    /* renamed from: c */
    private final float[] f17250c = new float[16];

    /* renamed from: d */
    private final float[] f17251d = new float[3];

    /* renamed from: e */
    private final Display f17252e;

    /* renamed from: f */
    private final AbstractC4447a[] f17253f;

    /* renamed from: g */
    private boolean f17254g;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC4447a {
        /* renamed from: a */
        void mo15674a(float[] fArr, float f);
    }

    public C4446d(Display display, AbstractC4447a... abstractC4447aArr) {
        this.f17252e = display;
        this.f17253f = abstractC4447aArr;
    }

    /* renamed from: a */
    private float m19392a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, PatchStatus.CODE_LOAD_LIB_UNDEFINED, this.f17249b);
        SensorManager.getOrientation(this.f17249b, this.f17251d);
        return this.f17251d[2];
    }

    /* renamed from: b */
    private void m19393b(float[] fArr, float f) {
        for (AbstractC4447a abstractC4447a : this.f17253f) {
            abstractC4447a.mo15674a(fArr, f);
        }
    }

    /* renamed from: c */
    private void m19394c(float[] fArr) {
        if (!this.f17254g) {
            C4577c.m19846a(this.f17250c, fArr);
            this.f17254g = true;
        }
        float[] fArr2 = this.f17249b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f17249b, 0, this.f17250c, 0);
    }

    /* renamed from: d */
    private void m19395d(float[] fArr, int i) {
        if (i != 0) {
            int i2 = 130;
            int i3 = 129;
            if (i == 1) {
                i2 = 2;
            } else if (i == 2) {
                i2 = 129;
                i3 = 130;
            } else if (i != 3) {
                throw new IllegalStateException();
            } else {
                i3 = 1;
            }
            float[] fArr2 = this.f17249b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f17249b, i2, i3, fArr);
        }
    }

    /* renamed from: e */
    private static void m19396e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f17248a, sensorEvent.values);
        m19395d(this.f17248a, this.f17252e.getRotation());
        float m19392a = m19392a(this.f17248a);
        m19396e(this.f17248a);
        m19394c(this.f17248a);
        m19393b(this.f17248a, m19392a);
    }
}
