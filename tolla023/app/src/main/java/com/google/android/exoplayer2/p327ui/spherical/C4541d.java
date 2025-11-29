package com.google.android.exoplayer2.p327ui.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.google.android.exoplayer2.video.p329a0.C4672c;
import com.taobao.sophix.PatchStatus;

/* renamed from: com.google.android.exoplayer2.ui.spherical.d */
/* loaded from: classes.dex */
final class C4541d implements SensorEventListener {

    /* renamed from: a */
    private final float[] f17434a = new float[16];

    /* renamed from: b */
    private final float[] f17435b = new float[16];

    /* renamed from: c */
    private final float[] f17436c = new float[16];

    /* renamed from: d */
    private final float[] f17437d = new float[3];

    /* renamed from: e */
    private final Display f17438e;

    /* renamed from: f */
    private final AbstractC4542a[] f17439f;

    /* renamed from: g */
    private boolean f17440g;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC4542a {
        /* renamed from: a */
        void mo12169a(float[] fArr, float f);
    }

    public C4541d(Display display, AbstractC4542a... abstractC4542aArr) {
        this.f17438e = display;
        this.f17439f = abstractC4542aArr;
    }

    /* renamed from: a */
    private float m12188a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, PatchStatus.CODE_LOAD_LIB_UNDEFINED, this.f17435b);
        SensorManager.getOrientation(this.f17435b, this.f17437d);
        return this.f17437d[2];
    }

    /* renamed from: b */
    private void m12187b(float[] fArr, float f) {
        for (AbstractC4542a abstractC4542a : this.f17439f) {
            abstractC4542a.mo12169a(fArr, f);
        }
    }

    /* renamed from: c */
    private void m12186c(float[] fArr) {
        if (!this.f17440g) {
            C4672c.m11846a(this.f17436c, fArr);
            this.f17440g = true;
        }
        float[] fArr2 = this.f17435b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f17435b, 0, this.f17436c, 0);
    }

    /* renamed from: d */
    private void m12185d(float[] fArr, int i) {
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
            float[] fArr2 = this.f17435b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f17435b, i2, i3, fArr);
        }
    }

    /* renamed from: e */
    private static void m12184e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f17434a, sensorEvent.values);
        m12185d(this.f17434a, this.f17438e.getRotation());
        float m12188a = m12188a(this.f17434a);
        m12184e(this.f17434a);
        m12186c(this.f17434a);
        m12187b(this.f17434a, m12188a);
    }
}
