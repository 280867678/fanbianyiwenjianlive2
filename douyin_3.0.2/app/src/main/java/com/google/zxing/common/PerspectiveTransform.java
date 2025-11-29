package com.google.zxing.common;

/* renamed from: com.google.zxing.common.j */
/* loaded from: classes.dex */
public final class PerspectiveTransform {

    /* renamed from: a */
    private final float f23899a;

    /* renamed from: b */
    private final float f23900b;

    /* renamed from: c */
    private final float f23901c;

    /* renamed from: d */
    private final float f23902d;

    /* renamed from: e */
    private final float f23903e;

    /* renamed from: f */
    private final float f23904f;

    /* renamed from: g */
    private final float f23905g;

    /* renamed from: h */
    private final float f23906h;

    /* renamed from: i */
    private final float f23907i;

    private PerspectiveTransform(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f23899a = f;
        this.f23900b = f4;
        this.f23901c = f7;
        this.f23902d = f2;
        this.f23903e = f5;
        this.f23904f = f8;
        this.f23905g = f3;
        this.f23906h = f6;
        this.f23907i = f9;
    }

    /* renamed from: a */
    public static PerspectiveTransform m13046a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return m13047a(f9, f10, f11, f12, f13, f14, f15, f16).m13045a(m13042b(f, f2, f3, f4, f5, f6, f7, f8));
    }

    /* renamed from: a */
    public void m13044a(float[] fArr) {
        int length = fArr.length;
        float f = this.f23899a;
        float f2 = this.f23900b;
        float f3 = this.f23901c;
        float f4 = this.f23902d;
        float f5 = this.f23903e;
        float f6 = this.f23904f;
        float f7 = this.f23905g;
        float f8 = this.f23906h;
        float f9 = this.f23907i;
        for (int i = 0; i < length; i += 2) {
            float f10 = fArr[i];
            int i2 = i + 1;
            float f11 = fArr[i2];
            float f12 = (f3 * f10) + (f6 * f11) + f9;
            fArr[i] = (((f * f10) + (f4 * f11)) + f7) / f12;
            fArr[i2] = (((f10 * f2) + (f11 * f5)) + f8) / f12;
        }
    }

    /* renamed from: a */
    public void m13043a(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float f = fArr[i];
            float f2 = fArr2[i];
            float f3 = (this.f23901c * f) + (this.f23904f * f2) + this.f23907i;
            fArr[i] = (((this.f23899a * f) + (this.f23902d * f2)) + this.f23905g) / f3;
            fArr2[i] = (((this.f23900b * f) + (this.f23903e * f2)) + this.f23906h) / f3;
        }
    }

    /* renamed from: a */
    public static PerspectiveTransform m13047a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = ((f - f3) + f5) - f7;
        float f10 = ((f2 - f4) + f6) - f8;
        if (f9 == 0.0f && f10 == 0.0f) {
            return new PerspectiveTransform(f3 - f, f5 - f3, f, f4 - f2, f6 - f4, f2, 0.0f, 0.0f, 1.0f);
        }
        float f11 = f3 - f5;
        float f12 = f7 - f5;
        float f13 = f4 - f6;
        float f14 = f8 - f6;
        float f15 = (f11 * f14) - (f12 * f13);
        float f16 = ((f14 * f9) - (f12 * f10)) / f15;
        float f17 = ((f11 * f10) - (f9 * f13)) / f15;
        return new PerspectiveTransform((f16 * f3) + (f3 - f), (f17 * f7) + (f7 - f), f, (f4 - f2) + (f16 * f4), (f8 - f2) + (f17 * f8), f2, f16, f17, 1.0f);
    }

    /* renamed from: b */
    public static PerspectiveTransform m13042b(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m13047a(f, f2, f3, f4, f5, f6, f7, f8).m13048a();
    }

    /* renamed from: a */
    PerspectiveTransform m13048a() {
        float f = this.f23903e;
        float f2 = this.f23907i;
        float f3 = this.f23904f;
        float f4 = this.f23906h;
        float f5 = (f * f2) - (f3 * f4);
        float f6 = this.f23905g;
        float f7 = this.f23902d;
        float f8 = (f3 * f6) - (f7 * f2);
        float f9 = (f7 * f4) - (f * f6);
        float f10 = this.f23901c;
        float f11 = this.f23900b;
        float f12 = (f10 * f4) - (f11 * f2);
        float f13 = this.f23899a;
        return new PerspectiveTransform(f5, f8, f9, f12, (f2 * f13) - (f10 * f6), (f6 * f11) - (f4 * f13), (f11 * f3) - (f10 * f), (f10 * f7) - (f3 * f13), (f13 * f) - (f11 * f7));
    }

    /* renamed from: a */
    PerspectiveTransform m13045a(PerspectiveTransform jVar) {
        float f = this.f23899a;
        float f2 = jVar.f23899a;
        float f3 = this.f23902d;
        float f4 = jVar.f23900b;
        float f5 = this.f23905g;
        float f6 = jVar.f23901c;
        float f7 = (f * f2) + (f3 * f4) + (f5 * f6);
        float f8 = jVar.f23902d;
        float f9 = jVar.f23903e;
        float f10 = jVar.f23904f;
        float f11 = (f * f8) + (f3 * f9) + (f5 * f10);
        float f12 = jVar.f23905g;
        float f13 = jVar.f23906h;
        float f14 = jVar.f23907i;
        float f15 = (f * f12) + (f3 * f13) + (f5 * f14);
        float f16 = this.f23900b;
        float f17 = this.f23903e;
        float f18 = this.f23906h;
        float f19 = (f18 * f14) + (f16 * f12) + (f17 * f13);
        float f20 = this.f23901c;
        float f21 = this.f23904f;
        float f22 = (f2 * f20) + (f4 * f21);
        float f23 = this.f23907i;
        return new PerspectiveTransform(f7, f11, f15, (f16 * f2) + (f17 * f4) + (f18 * f6), (f16 * f8) + (f17 * f9) + (f18 * f10), f19, (f6 * f23) + f22, (f8 * f20) + (f9 * f21) + (f10 * f23), (f20 * f12) + (f21 * f13) + (f23 * f14));
    }
}
