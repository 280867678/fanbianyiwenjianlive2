package p063c.p118i.p195d.p199u;

/* renamed from: c.i.d.u.k */
/* loaded from: classes.dex */
public final class C2949k {

    /* renamed from: a */
    private final float f12527a;

    /* renamed from: b */
    private final float f12528b;

    /* renamed from: c */
    private final float f12529c;

    /* renamed from: d */
    private final float f12530d;

    /* renamed from: e */
    private final float f12531e;

    /* renamed from: f */
    private final float f12532f;

    /* renamed from: g */
    private final float f12533g;

    /* renamed from: h */
    private final float f12534h;

    /* renamed from: i */
    private final float f12535i;

    private C2949k(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f12527a = f;
        this.f12528b = f4;
        this.f12529c = f7;
        this.f12530d = f2;
        this.f12531e = f5;
        this.f12532f = f8;
        this.f12533g = f3;
        this.f12534h = f6;
        this.f12535i = f9;
    }

    /* renamed from: b */
    public static C2949k m14089b(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return m14091d(f9, f10, f11, f12, f13, f14, f15, f16).mo10227e(m14090c(f, f2, f3, f4, f5, f6, f7, f8));
    }

    /* renamed from: c */
    public static C2949k m14090c(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m14091d(f, f2, f3, f4, f5, f6, f7, f8).mo10226a();
    }

    /* renamed from: d */
    public static C2949k m14091d(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = ((f - f3) + f5) - f7;
        float f10 = ((f2 - f4) + f6) - f8;
        if (f9 == 0.0f && f10 == 0.0f) {
            return new C2949k(f3 - f, f5 - f3, f, f4 - f2, f6 - f4, f2, 0.0f, 0.0f, 1.0f);
        }
        float f11 = f3 - f5;
        float f12 = f7 - f5;
        float f13 = f4 - f6;
        float f14 = f8 - f6;
        float f15 = (f11 * f14) - (f12 * f13);
        float f16 = ((f14 * f9) - (f12 * f10)) / f15;
        float f17 = ((f11 * f10) - (f9 * f13)) / f15;
        return new C2949k((f16 * f3) + (f3 - f), (f17 * f7) + (f7 - f), f, (f4 - f2) + (f16 * f4), (f8 - f2) + (f17 * f8), f2, f16, f17, 1.0f);
    }

    /* renamed from: a */
    C2949k mo10226a() {
        float f = this.f12531e;
        float f2 = this.f12535i;
        float f3 = this.f12532f;
        float f4 = this.f12534h;
        float f5 = (f * f2) - (f3 * f4);
        float f6 = this.f12533g;
        float f7 = this.f12530d;
        float f8 = (f3 * f6) - (f7 * f2);
        float f9 = (f7 * f4) - (f * f6);
        float f10 = this.f12529c;
        float f11 = this.f12528b;
        float f12 = (f10 * f4) - (f11 * f2);
        float f13 = this.f12527a;
        return new C2949k(f5, f8, f9, f12, (f2 * f13) - (f10 * f6), (f6 * f11) - (f4 * f13), (f11 * f3) - (f10 * f), (f10 * f7) - (f3 * f13), (f13 * f) - (f11 * f7));
    }

    /* renamed from: e */
    C2949k mo10227e(C2949k c2949k) {
        float f = this.f12527a;
        float f2 = c2949k.f12527a;
        float f3 = this.f12530d;
        float f4 = c2949k.f12528b;
        float f5 = this.f12533g;
        float f6 = c2949k.f12529c;
        float f7 = (f * f2) + (f3 * f4) + (f5 * f6);
        float f8 = c2949k.f12530d;
        float f9 = c2949k.f12531e;
        float f10 = c2949k.f12532f;
        float f11 = (f * f8) + (f3 * f9) + (f5 * f10);
        float f12 = c2949k.f12533g;
        float f13 = c2949k.f12534h;
        float f14 = c2949k.f12535i;
        float f15 = (f * f12) + (f3 * f13) + (f5 * f14);
        float f16 = this.f12528b;
        float f17 = this.f12531e;
        float f18 = this.f12534h;
        float f19 = (f18 * f14) + (f16 * f12) + (f17 * f13);
        float f20 = this.f12529c;
        float f21 = this.f12532f;
        float f22 = (f2 * f20) + (f4 * f21);
        float f23 = this.f12535i;
        return new C2949k(f7, f11, f15, (f16 * f2) + (f17 * f4) + (f18 * f6), (f16 * f8) + (f17 * f9) + (f18 * f10), f19, (f6 * f23) + f22, (f8 * f20) + (f9 * f21) + (f10 * f23), (f20 * f12) + (f21 * f13) + (f23 * f14));
    }

    /* renamed from: f */
    public void mo10228f(float[] fArr) {
        int length = fArr.length;
        float f = this.f12527a;
        float f2 = this.f12528b;
        float f3 = this.f12529c;
        float f4 = this.f12530d;
        float f5 = this.f12531e;
        float f6 = this.f12532f;
        float f7 = this.f12533g;
        float f8 = this.f12534h;
        float f9 = this.f12535i;
        for (int i = 0; i < length; i += 2) {
            float f10 = fArr[i];
            int i2 = i + 1;
            float f11 = fArr[i2];
            float f12 = (f3 * f10) + (f6 * f11) + f9;
            fArr[i] = (((f * f10) + (f4 * f11)) + f7) / f12;
            fArr[i2] = (((f10 * f2) + (f11 * f5)) + f8) / f12;
        }
    }
}
