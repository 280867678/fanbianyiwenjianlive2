package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;

/* loaded from: classes.dex */
public final class OrientationListener implements SensorEventListener {

    /* renamed from: a */
    public final float[] f19778a = new float[16];

    /* renamed from: b */
    public final float[] f19779b = new float[16];

    /* renamed from: c */
    public final float[] f19780c = new float[16];

    /* renamed from: d */
    public final float[] f19781d = new float[3];

    /* renamed from: e */
    public final Display f19782e;

    /* renamed from: f */
    public final Listener[] f19783f;

    /* renamed from: g */
    public boolean f19784g;

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo25010a(float[] fArr, float f);
    }

    public OrientationListener(Display display, Listener... listenerArr) {
        this.f19782e = display;
        this.f19783f = listenerArr;
    }

    /* renamed from: c */
    public static void m25051c(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    /* renamed from: a */
    public final void m25054a(float[] fArr, float f) {
        for (Listener listener : this.f19783f) {
            listener.mo25010a(fArr, f);
        }
    }

    /* renamed from: b */
    public final void m25052b(float[] fArr) {
        if (!this.f19784g) {
            FrameRotationQueue.m25057a(this.f19780c, fArr);
            this.f19784g = true;
        }
        float[] fArr2 = this.f19779b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f19779b, 0, this.f19780c, 0);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    @BinderThread
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f19778a, sensorEvent.values);
        m25053a(this.f19778a, this.f19782e.getRotation());
        float a = m25055a(this.f19778a);
        m25051c(this.f19778a);
        m25052b(this.f19778a);
        m25054a(this.f19778a, a);
    }

    /* renamed from: a */
    public final float m25055a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f19779b);
        SensorManager.getOrientation(this.f19779b, this.f19781d);
        return this.f19781d[2];
    }

    /* renamed from: a */
    public final void m25053a(float[] fArr, int i) {
        if (i != 0) {
            int i2 = 130;
            int i3 = 129;
            if (i == 1) {
                i2 = 2;
            } else if (i == 2) {
                i2 = 129;
                i3 = 130;
            } else if (i == 3) {
                i3 = 1;
            } else {
                throw new IllegalStateException();
            }
            float[] fArr2 = this.f19779b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f19779b, i2, i3, fArr);
        }
    }
}
