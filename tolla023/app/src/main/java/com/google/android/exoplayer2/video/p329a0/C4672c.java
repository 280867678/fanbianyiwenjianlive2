package com.google.android.exoplayer2.video.p329a0;

import android.opengl.Matrix;
import p063c.p120j.p121a.p122a.p167p2.C2489l0;

/* renamed from: com.google.android.exoplayer2.video.a0.c */
/* loaded from: classes.dex */
public final class C4672c {

    /* renamed from: a */
    private final float[] f17828a = new float[16];

    /* renamed from: b */
    private final float[] f17829b = new float[16];

    /* renamed from: c */
    private final C2489l0<float[]> f17830c = new C2489l0<>();

    /* renamed from: d */
    private boolean f17831d;

    /* renamed from: a */
    public static void m11846a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float sqrt = (float) Math.sqrt((fArr2[10] * fArr2[10]) + (fArr2[8] * fArr2[8]));
        fArr[0] = fArr2[10] / sqrt;
        fArr[2] = fArr2[8] / sqrt;
        fArr[8] = (-fArr2[8]) / sqrt;
        fArr[10] = fArr2[10] / sqrt;
    }

    /* renamed from: b */
    private static void m11845b(float[] fArr, float[] fArr2) {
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

    /* renamed from: c */
    public boolean m11844c(float[] fArr, long j) {
        float[] m18501j = this.f17830c.m18501j(j);
        if (m18501j == null) {
            return false;
        }
        m11845b(this.f17829b, m18501j);
        if (!this.f17831d) {
            m11846a(this.f17828a, this.f17829b);
            this.f17831d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f17828a, 0, this.f17829b, 0);
        return true;
    }

    /* renamed from: d */
    public void m11843d() {
        this.f17830c.m18508c();
        this.f17831d = false;
    }

    /* renamed from: e */
    public void m11842e(long j, float[] fArr) {
        this.f17830c.m18510a(j, fArr);
    }
}
