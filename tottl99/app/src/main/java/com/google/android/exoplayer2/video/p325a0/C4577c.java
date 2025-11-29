package com.google.android.exoplayer2.video.p325a0;

import android.opengl.Matrix;
import p063c.p118i.p119a.p120a.p165p2.C2447l0;

/* renamed from: com.google.android.exoplayer2.video.a0.c */
/* loaded from: classes.dex */
public final class C4577c {

    /* renamed from: a */
    private final float[] f17642a = new float[16];

    /* renamed from: b */
    private final float[] f17643b = new float[16];

    /* renamed from: c */
    private final C2447l0<float[]> f17644c = new C2447l0<>();

    /* renamed from: d */
    private boolean f17645d;

    /* renamed from: a */
    public static void m19846a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float sqrt = (float) Math.sqrt((fArr2[10] * fArr2[10]) + (fArr2[8] * fArr2[8]));
        fArr[0] = fArr2[10] / sqrt;
        fArr[2] = fArr2[8] / sqrt;
        fArr[8] = (-fArr2[8]) / sqrt;
        fArr[10] = fArr2[10] / sqrt;
    }

    /* renamed from: b */
    private static void m19847b(float[] fArr, float[] fArr2) {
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
    public boolean mo15892c(float[] fArr, long j) {
        float[] mo8949j = this.f17644c.mo8949j(j);
        if (mo8949j == null) {
            return false;
        }
        m19847b(this.f17643b, mo8949j);
        if (!this.f17645d) {
            m19846a(this.f17642a, this.f17643b);
            this.f17645d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f17642a, 0, this.f17643b, 0);
        return true;
    }

    /* renamed from: d */
    public void mo15893d() {
        this.f17644c.mo8946c();
        this.f17645d = false;
    }

    /* renamed from: e */
    public void mo15894e(long j, float[] fArr) {
        this.f17644c.mo8945a(j, fArr);
    }
}
