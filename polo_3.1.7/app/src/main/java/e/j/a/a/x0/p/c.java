package e.j.a.a.x0.p;

import android.opengl.Matrix;
import e.j.a.a.w0.e0;

/* compiled from: FrameRotationQueue.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f10964a = new float[16];

    /* renamed from: b  reason: collision with root package name */
    public final float[] f10965b = new float[16];

    /* renamed from: c  reason: collision with root package name */
    public final e0<float[]> f10966c = new e0<>();

    /* renamed from: d  reason: collision with root package name */
    public boolean f10967d;

    public static void b(float[] fArr, float[] fArr2) {
        float f2 = fArr2[0];
        float f3 = -fArr2[1];
        float f4 = -fArr2[2];
        float length = Matrix.length(f2, f3, f4);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f2 / length, f3 / length, f4 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    public void a(long j, float[] fArr) {
        this.f10966c.a(j, (long) fArr);
    }

    public void a() {
        this.f10966c.a();
        this.f10967d = false;
    }

    public boolean a(float[] fArr, long j) {
        float[] c2 = this.f10966c.c(j);
        if (c2 == null) {
            return false;
        }
        b(this.f10965b, c2);
        if (!this.f10967d) {
            a(this.f10964a, this.f10965b);
            this.f10967d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f10964a, 0, this.f10965b, 0);
        return true;
    }

    public static void a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float sqrt = (float) Math.sqrt((fArr2[10] * fArr2[10]) + (fArr2[8] * fArr2[8]));
        fArr[0] = fArr2[10] / sqrt;
        fArr[2] = fArr2[8] / sqrt;
        fArr[8] = (-fArr2[8]) / sqrt;
        fArr[10] = fArr2[10] / sqrt;
    }
}
