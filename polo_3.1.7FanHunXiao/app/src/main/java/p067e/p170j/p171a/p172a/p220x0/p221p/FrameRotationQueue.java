package p067e.p170j.p171a.p172a.p220x0.p221p;

import android.opengl.Matrix;
import p067e.p170j.p171a.p172a.p219w0.TimedValueQueue;

/* renamed from: e.j.a.a.x0.p.c */
/* loaded from: classes.dex */
public final class FrameRotationQueue {

    /* renamed from: a */
    public final float[] f16582a = new float[16];

    /* renamed from: b */
    public final float[] f16583b = new float[16];

    /* renamed from: c */
    public final TimedValueQueue<float[]> f16584c = new TimedValueQueue<>();

    /* renamed from: d */
    public boolean f16585d;

    /* renamed from: b */
    public static void m5967b(float[] fArr, float[] fArr2) {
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
    public void m5970a(long j, float[] fArr) {
        this.f16584c.m6336a(j, (long) fArr);
    }

    /* renamed from: a */
    public void m5971a() {
        this.f16584c.m6339a();
        this.f16585d = false;
    }

    /* renamed from: a */
    public boolean m5969a(float[] fArr, long j) {
        float[] c = this.f16584c.m6331c(j);
        if (c == null) {
            return false;
        }
        m5967b(this.f16583b, c);
        if (!this.f16585d) {
            m5968a(this.f16582a, this.f16583b);
            this.f16585d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f16582a, 0, this.f16583b, 0);
        return true;
    }

    /* renamed from: a */
    public static void m5968a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float sqrt = (float) Math.sqrt((fArr2[10] * fArr2[10]) + (fArr2[8] * fArr2[8]));
        fArr[0] = fArr2[10] / sqrt;
        fArr[2] = fArr2[8] / sqrt;
        fArr[8] = (-fArr2[8]) / sqrt;
        fArr[10] = fArr2[10] / sqrt;
    }
}
