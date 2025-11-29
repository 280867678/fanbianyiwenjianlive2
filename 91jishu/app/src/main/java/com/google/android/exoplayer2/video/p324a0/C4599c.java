package com.google.android.exoplayer2.video.p324a0;

import android.opengl.Matrix;
import p063c.p118i.p119a.p120a.p165p2.C2465l0;

/* renamed from: com.google.android.exoplayer2.video.a0.c */
/* loaded from: classes.dex */
public final class C4599c {

    /* renamed from: a */
    private final float[] f17655a = new float[16];

    /* renamed from: b */
    private final float[] f17656b = new float[16];

    /* renamed from: c */
    private final C2465l0<float[]> f17657c = new C2465l0<>();

    /* renamed from: d */
    private boolean f17658d;

    /* renamed from: a */
    public static void m10936a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float sqrt = (float) Math.sqrt((fArr2[10] * fArr2[10]) + (fArr2[8] * fArr2[8]));
        fArr[0] = fArr2[10] / sqrt;
        fArr[2] = fArr2[8] / sqrt;
        fArr[8] = (-fArr2[8]) / sqrt;
        fArr[10] = fArr2[10] / sqrt;
    }

    /* renamed from: b */
    private static void m10935b(float[] fArr, float[] fArr2) {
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
    public boolean m10934c(float[] fArr, long j) {
        float[] m17494j = this.f17657c.m17494j(j);
        if (m17494j == null) {
            return false;
        }
        m10935b(this.f17656b, m17494j);
        if (!this.f17658d) {
            m10936a(this.f17655a, this.f17656b);
            this.f17658d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f17655a, 0, this.f17656b, 0);
        return true;
    }

    /* renamed from: d */
    public void m10933d() {
        this.f17657c.m17501c();
        this.f17658d = false;
    }

    /* renamed from: e */
    public void m10932e(long j, float[] fArr) {
        this.f17657c.m17503a(j, fArr);
    }
}
