package com.asha.vrlib.p099b;

import com.p107b.p108a.p109a.C3458a;

/* renamed from: com.asha.vrlib.b.l */
/* loaded from: classes2.dex */
public class C3303l {

    /* renamed from: a */
    private final float[] f9881a;

    /* renamed from: c */
    private void m60948c(float f, float f2, float f3, float f4) {
        float[] fArr = this.f9881a;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
    }

    /* renamed from: c */
    private void m60945c(float[] fArr, float[] fArr2) {
        float[] d = m60942d(fArr);
        float[] d2 = m60942d(fArr2);
        m60960a((float) Math.acos(m60939e(d, d2)), m60942d(m60941d(d, d2)));
    }

    /* renamed from: a */
    private void m60960a(float f, float[] fArr) {
        double d = f / 2.0f;
        this.f9881a[0] = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float[] fArr2 = this.f9881a;
        fArr2[1] = fArr[0] * sin;
        fArr2[2] = fArr[1] * sin;
        fArr2[3] = fArr[2] * sin;
    }

    /* renamed from: a */
    public void m60959a(C3303l lVar) {
        float[] fArr = lVar.f9881a;
        float[] fArr2 = this.f9881a;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
    }

    /* renamed from: a */
    public void m60963a() {
        m60948c(1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: d */
    private static float[] m60941d(float[] fArr, float[] fArr2) {
        return new float[]{(fArr[1] * fArr2[2]) - (fArr2[1] * fArr[2]), (fArr[2] * fArr2[0]) - (fArr2[2] * fArr[0]), (fArr[0] * fArr2[1]) - (fArr2[0] * fArr[1])};
    }

    /* renamed from: e */
    private static float m60939e(float[] fArr, float[] fArr2) {
        return (fArr[0] * fArr2[0]) + (fArr[1] * fArr2[1]) + (fArr[2] * fArr2[2]);
    }

    /* renamed from: d */
    private static float[] m60942d(float[] fArr) {
        float sqrt = (float) Math.sqrt(m60939e(fArr, fArr));
        return new float[]{fArr[0] / sqrt, fArr[1] / sqrt, fArr[2] / sqrt};
    }

    /* renamed from: a */
    public static float m60956a(float[] fArr, float[] fArr2) {
        return (float) Math.acos(Math.min(m60939e(m60942d(fArr), m60942d(fArr2)), 1.0f));
    }

    /* renamed from: b */
    public static float[] m60950b(float[] fArr, float[] fArr2) {
        return m60942d(m60941d(m60942d(fArr), m60942d(fArr2)));
    }

    public C3303l(float f, float f2, float f3, float f4) {
        this.f9881a = new float[4];
        float[] fArr = this.f9881a;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
    }

    public C3303l() {
        this.f9881a = new float[4];
        m60963a();
    }

    /* renamed from: b */
    public C3303l m60955b() {
        float[] fArr = this.f9881a;
        return new C3303l(fArr[0], -fArr[1], -fArr[2], -fArr[3]);
    }

    /* renamed from: b */
    public C3303l m60952b(C3303l lVar) {
        float[] fArr = this.f9881a;
        float f = fArr[0];
        float[] fArr2 = lVar.f9881a;
        return new C3303l(f + fArr2[0], fArr[1] + fArr2[1], fArr[2] + fArr2[2], fArr[3] + fArr2[3]);
    }

    /* renamed from: c */
    public C3303l m60947c(C3303l lVar) {
        float[] fArr = this.f9881a;
        float f = fArr[0];
        float[] fArr2 = lVar.f9881a;
        return new C3303l((((f * fArr2[0]) - (fArr[1] * fArr2[1])) - (fArr[2] * fArr2[2])) - (fArr[3] * fArr2[3]), (((fArr[0] * fArr2[1]) + (fArr[1] * fArr2[0])) + (fArr[2] * fArr2[3])) - (fArr[3] * fArr2[2]), ((fArr[0] * fArr2[2]) - (fArr[1] * fArr2[3])) + (fArr[2] * fArr2[0]) + (fArr[3] * fArr2[1]), (((fArr[0] * fArr2[3]) + (fArr[1] * fArr2[2])) - (fArr[2] * fArr2[1])) + (fArr[3] * fArr2[0]));
    }

    /* renamed from: c */
    public C3303l m60949c() {
        float[] fArr = this.f9881a;
        float f = (fArr[0] * fArr[0]) + (fArr[1] * fArr[1]) + (fArr[2] * fArr[2]) + (fArr[3] * fArr[3]);
        return new C3303l(fArr[0] / f, (-fArr[1]) / f, (-fArr[2]) / f, (-fArr[3]) / f);
    }

    /* renamed from: d */
    public C3303l m60943d(C3303l lVar) {
        return m60949c().m60947c(lVar);
    }

    /* renamed from: a */
    public float[] m60957a(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float[] fArr2 = this.f9881a;
        float f4 = (fArr2[1] * f) + (fArr2[2] * f2) + (fArr2[3] * f3);
        return new float[]{(((fArr2[0] * ((fArr2[0] * f) - ((fArr2[2] * f3) - (fArr2[3] * f2)))) + (fArr2[1] * f4)) * 2.0f) - f, (((fArr2[0] * ((fArr2[0] * f2) - ((fArr2[3] * f) - (fArr2[1] * f3)))) + (fArr2[2] * f4)) * 2.0f) - f2, (((fArr2[0] * ((fArr2[0] * f3) - ((fArr2[1] * f2) - (fArr2[2] * f)))) + (f4 * fArr2[3])) * 2.0f) - f3};
    }

    /* renamed from: b */
    public void m60951b(float[] fArr) {
        float[] fArr2 = this.f9881a;
        float f = fArr2[1] * fArr2[1];
        float f2 = fArr2[1] * fArr2[2];
        float f3 = fArr2[1] * fArr2[3];
        float f4 = fArr2[1] * fArr2[0];
        float f5 = fArr2[2] * fArr2[2];
        float f6 = fArr2[2] * fArr2[3];
        float f7 = fArr2[2] * fArr2[0];
        float f8 = fArr2[3] * fArr2[3];
        float f9 = fArr2[3] * fArr2[0];
        fArr[0] = 1.0f - ((f5 + f8) * 2.0f);
        fArr[1] = (f2 - f9) * 2.0f;
        fArr[2] = (f3 + f7) * 2.0f;
        fArr[4] = (f2 + f9) * 2.0f;
        fArr[5] = 1.0f - ((f8 + f) * 2.0f);
        fArr[6] = (f6 - f4) * 2.0f;
        fArr[8] = (f3 - f7) * 2.0f;
        fArr[9] = (f6 + f4) * 2.0f;
        fArr[10] = 1.0f - ((f + f5) * 2.0f);
        fArr[14] = 0.0f;
        fArr[13] = 0.0f;
        fArr[12] = 0.0f;
        fArr[11] = 0.0f;
        fArr[7] = 0.0f;
        fArr[3] = 0.0f;
        fArr[15] = 1.0f;
    }

    /* renamed from: c */
    public void m60946c(float[] fArr) {
        m60958a(false, fArr[0], fArr[1], fArr[2], fArr[4], fArr[5], fArr[6], fArr[8], fArr[9], fArr[10]);
    }

    /* renamed from: a */
    public void m60961a(float f, float f2, float f3, float f4) {
        m60953b(f, f2, f3, f4 * 0.017453292f);
    }

    /* renamed from: b */
    public void m60953b(float f, float f2, float f3, float f4) {
        float a = C3305n.m60926a(f, f2, f3);
        if (a == 0.0f) {
            m60963a();
            return;
        }
        float f5 = 1.0f / a;
        double d = (f4 < 0.0f ? 6.2831855f - ((-f4) % 6.2831855f) : f4 % 6.2831855f) / 2.0f;
        float sin = (float) Math.sin(d);
        m60948c((float) Math.cos(d), f * f5 * sin, f2 * f5 * sin, f5 * f3 * sin);
        m60933k();
    }

    /* renamed from: a */
    private void m60958a(boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        if (z) {
            float a = 1.0f / C3305n.m60926a(f, f2, f3);
            float a2 = 1.0f / C3305n.m60926a(f4, f5, f6);
            float a3 = 1.0f / C3305n.m60926a(f7, f8, f9);
            f *= a;
            f2 *= a;
            f3 *= a;
            f4 *= a2;
            f5 *= a2;
            f6 *= a2;
            f7 *= a3;
            f8 *= a3;
            f9 *= a3;
        }
        if (f + f5 + f9 >= 0.0f) {
            float sqrt = (float) Math.sqrt(f10 + 1.0f);
            f13 = sqrt * 0.5f;
            float f15 = 0.5f / sqrt;
            f14 = (f8 - f6) * f15;
            f12 = (f3 - f7) * f15;
            f11 = (f4 - f2) * f15;
        } else if (f > f5 && f > f9) {
            double d = f;
            Double.isNaN(d);
            double d2 = f5;
            Double.isNaN(d2);
            double d3 = (d + 1.0d) - d2;
            double d4 = f9;
            Double.isNaN(d4);
            float sqrt2 = (float) Math.sqrt(d3 - d4);
            f14 = sqrt2 * 0.5f;
            float f16 = 0.5f / sqrt2;
            f12 = (f4 + f2) * f16;
            f11 = (f3 + f7) * f16;
            f13 = (f8 - f6) * f16;
        } else if (f5 > f9) {
            double d5 = f5;
            Double.isNaN(d5);
            double d6 = f;
            Double.isNaN(d6);
            double d7 = (d5 + 1.0d) - d6;
            double d8 = f9;
            Double.isNaN(d8);
            float sqrt3 = (float) Math.sqrt(d7 - d8);
            f12 = sqrt3 * 0.5f;
            float f17 = 0.5f / sqrt3;
            f14 = (f4 + f2) * f17;
            f11 = (f8 + f6) * f17;
            f13 = (f3 - f7) * f17;
        } else {
            double d9 = f9;
            Double.isNaN(d9);
            double d10 = f;
            Double.isNaN(d10);
            double d11 = (d9 + 1.0d) - d10;
            double d12 = f5;
            Double.isNaN(d12);
            float sqrt4 = (float) Math.sqrt(d11 - d12);
            f11 = sqrt4 * 0.5f;
            float f18 = 0.5f / sqrt4;
            f14 = (f3 + f7) * f18;
            f12 = (f8 + f6) * f18;
            f13 = (f4 - f2) * f18;
        }
        m60948c(f13, f14, f12, f11);
    }

    /* renamed from: a */
    public void m60962a(float f, float f2, float f3) {
        m60954b(f * 0.017453292f, f2 * 0.017453292f, f3 * 0.017453292f);
    }

    /* renamed from: b */
    public void m60954b(float f, float f2, float f3) {
        double d = f3 * 0.5f;
        float sin = (float) Math.sin(d);
        float cos = (float) Math.cos(d);
        double d2 = f * 0.5f;
        float sin2 = (float) Math.sin(d2);
        float cos2 = (float) Math.cos(d2);
        double d3 = f2 * 0.5f;
        float sin3 = (float) Math.sin(d3);
        float cos3 = (float) Math.cos(d3);
        float f4 = cos3 * sin2;
        float f5 = sin3 * cos2;
        float f6 = cos3 * cos2;
        float f7 = sin3 * sin2;
        float[] fArr = this.f9881a;
        fArr[1] = (f4 * cos) + (f5 * sin);
        fArr[2] = (f5 * cos) - (f4 * sin);
        fArr[3] = (f6 * sin) - (f7 * cos);
        fArr[0] = (f6 * cos) + (f7 * sin);
    }

    /* renamed from: d */
    public int m60944d() {
        float[] fArr = this.f9881a;
        float f = fArr[0];
        float f2 = (fArr[2] * fArr[1]) + (fArr[3] * f);
        if (f2 > 0.499f) {
            return 1;
        }
        return f2 < -0.499f ? -1 : 0;
    }

    /* renamed from: e */
    public float m60940e() {
        float[] fArr = this.f9881a;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        int d = m60944d();
        if (d == 0) {
            return C3458a.m60404a(((f * f4) + (f3 * f2)) * 2.0f, 1.0f - (((f2 * f2) + (f4 * f4)) * 2.0f));
        }
        return d * 2.0f * C3458a.m60404a(f3, f);
    }

    /* renamed from: f */
    public float m60938f() {
        return m60940e() * 57.295776f;
    }

    /* renamed from: g */
    public float m60937g() {
        float[] fArr = this.f9881a;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        int d = m60944d();
        return d == 0 ? (float) Math.asin(C3458a.m60392b(((f * f2) - (f4 * f3)) * 2.0f, -1.0f, 1.0f)) : d * 3.1415927f * 0.5f;
    }

    /* renamed from: h */
    public float m60936h() {
        return m60937g() * 57.295776f;
    }

    /* renamed from: i */
    public float m60935i() {
        float[] fArr = this.f9881a;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        if (m60944d() == 0) {
            return C3458a.m60404a(((f * f3) + (f4 * f2)) * 2.0f, 1.0f - (((f3 * f3) + (f2 * f2)) * 2.0f));
        }
        return 0.0f;
    }

    /* renamed from: j */
    public float m60934j() {
        return m60935i() * 57.295776f;
    }

    /* renamed from: k */
    public void m60933k() {
        float[] fArr = this.f9881a;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = (f2 * f2) + (f3 * f3) + (f4 * f4) + (f * f);
        if (f5 != 0.0f && !C3458a.m60380e(f5, 1.0f)) {
            float sqrt = (float) Math.sqrt(f5);
            f /= sqrt;
            f2 /= sqrt;
            f3 /= sqrt;
            f4 /= sqrt;
        }
        m60948c(f, f2, f3, f4);
    }

    public String toString() {
        return String.format("MDQuaternion w=%f x=%f, y=%f, z=%f", Float.valueOf(this.f9881a[0]), Float.valueOf(this.f9881a[1]), Float.valueOf(this.f9881a[2]), Float.valueOf(this.f9881a[3]));
    }
}
