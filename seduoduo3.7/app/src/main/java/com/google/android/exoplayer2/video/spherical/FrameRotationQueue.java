package com.google.android.exoplayer2.video.spherical;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.TimedValueQueue;

/* loaded from: classes.dex */
public final class FrameRotationQueue {

    /* renamed from: a */
    public final float[] f19774a = new float[16];

    /* renamed from: b */
    public final float[] f19775b = new float[16];

    /* renamed from: c */
    public final TimedValueQueue<float[]> f19776c = new TimedValueQueue<>();

    /* renamed from: d */
    public boolean f19777d;

    /* renamed from: b */
    public static void m25056b(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = -fArr2[1];
        float f3 = -fArr2[2];
        float length = Matrix.length(f, f2, f3);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    /* renamed from: a */
    public void m25059a(long j, float[] fArr) {
        this.f19776c.m25392a(j, (long) fArr);
    }

    /* renamed from: a */
    public void m25060a() {
        this.f19776c.m25395a();
        this.f19777d = false;
    }

    /* renamed from: a */
    public boolean m25058a(float[] fArr, long j) {
        float[] c = this.f19776c.m25386c(j);
        if (c == null) {
            return false;
        }
        m25056b(this.f19775b, c);
        if (!this.f19777d) {
            m25057a(this.f19774a, this.f19775b);
            this.f19777d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f19774a, 0, this.f19775b, 0);
        return true;
    }

    /* renamed from: a */
    public static void m25057a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float sqrt = (float) Math.sqrt((fArr2[10] * fArr2[10]) + (fArr2[8] * fArr2[8]));
        fArr[0] = fArr2[10] / sqrt;
        fArr[2] = fArr2[8] / sqrt;
        fArr[8] = (-fArr2[8]) / sqrt;
        fArr[10] = fArr2[10] / sqrt;
    }
}
