package tencent.p027a7;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* renamed from: tencent.a7.g */
/* loaded from: classes.dex */
public final class OrientationListener implements SensorEventListener {

    /* renamed from: a */
    public final float[] f5365a = new float[16];

    /* renamed from: b */
    public final float[] f5366b = new float[16];

    /* renamed from: c */
    public final float[] f5367c = new float[16];

    /* renamed from: d */
    public final float[] f5368d = new float[3];

    /* renamed from: e */
    public final Display f5369e;

    /* renamed from: f */
    public final AbstractC0851a[] f5370f;

    /* renamed from: g */
    public boolean f5371g;

    /* compiled from: OrientationListener.java */
    /* renamed from: tencent.a7.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC0851a {
        /* renamed from: a */
        void mo9907a(float[] fArr, float f);
    }

    public OrientationListener(Display display, AbstractC0851a... aVarArr) {
        this.f5369e = display;
        this.f5370f = aVarArr;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f5365a, sensorEvent.values);
        float[] fArr = this.f5365a;
        int rotation = this.f5369e.getRotation();
        if (rotation != 0) {
            int i = 130;
            int i2 = 129;
            if (rotation == 1) {
                i = 2;
            } else if (rotation == 2) {
                i2 = 130;
                i = 129;
            } else if (rotation == 3) {
                i2 = 1;
            } else {
                throw new IllegalStateException();
            }
            float[] fArr2 = this.f5366b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f5366b, i, i2, fArr);
        }
        SensorManager.remapCoordinateSystem(this.f5365a, 1, 131, this.f5366b);
        SensorManager.getOrientation(this.f5366b, this.f5368d);
        float f = this.f5368d[2];
        Matrix.rotateM(this.f5365a, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        float[] fArr3 = this.f5365a;
        if (!this.f5371g) {
            FrameRotationQueue.m9910a(this.f5367c, fArr3);
            this.f5371g = true;
        }
        float[] fArr4 = this.f5366b;
        System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
        Matrix.multiplyMM(fArr3, 0, this.f5366b, 0, this.f5367c, 0);
        float[] fArr5 = this.f5365a;
        for (AbstractC0851a aVar : this.f5370f) {
            aVar.mo9907a(fArr5, f);
        }
    }
}
