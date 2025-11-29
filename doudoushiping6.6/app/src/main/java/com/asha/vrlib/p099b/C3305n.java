package com.asha.vrlib.p099b;

import android.opengl.Matrix;

/* renamed from: com.asha.vrlib.b.n */
/* loaded from: classes2.dex */
public class C3305n {

    /* renamed from: a */
    private float[] f9884a = new float[4];

    public C3305n() {
        this.f9884a[3] = 1.0f;
    }

    /* renamed from: a */
    public C3305n m60927a(float f) {
        this.f9884a[0] = f;
        return this;
    }

    /* renamed from: b */
    public C3305n m60923b(float f) {
        this.f9884a[1] = f;
        return this;
    }

    /* renamed from: c */
    public C3305n m60921c(float f) {
        this.f9884a[2] = f;
        return this;
    }

    /* renamed from: a */
    public float m60928a() {
        return this.f9884a[0];
    }

    /* renamed from: b */
    public float m60924b() {
        return this.f9884a[1];
    }

    /* renamed from: c */
    public float m60922c() {
        return this.f9884a[2];
    }

    /* renamed from: d */
    public float m60920d() {
        return this.f9884a[0];
    }

    /* renamed from: e */
    public float m60919e() {
        return this.f9884a[1];
    }

    /* renamed from: f */
    public float m60918f() {
        return this.f9884a[2];
    }

    /* renamed from: a */
    public void m60925a(float[] fArr) {
        float[] fArr2 = this.f9884a;
        Matrix.multiplyMV(fArr2, 0, fArr, 0, fArr2, 0);
    }

    public String toString() {
        return "MDVector3D{x=" + m60928a() + ", y=" + m60924b() + ", z=" + m60922c() + '}';
    }

    /* renamed from: a */
    public static float m60926a(float f, float f2, float f3) {
        return (float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
    }
}
