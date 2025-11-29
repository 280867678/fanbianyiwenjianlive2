package p067e.p170j.p222b.p226o;

/* renamed from: e.j.b.o.j */
/* loaded from: classes.dex */
public final class PerspectiveTransform {

    /* renamed from: a */
    public final float f16695a;

    /* renamed from: b */
    public final float f16696b;

    /* renamed from: c */
    public final float f16697c;

    /* renamed from: d */
    public final float f16698d;

    /* renamed from: e */
    public final float f16699e;

    /* renamed from: f */
    public final float f16700f;

    /* renamed from: g */
    public final float f16701g;

    /* renamed from: h */
    public final float f16702h;

    /* renamed from: i */
    public final float f16703i;

    public PerspectiveTransform(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f16695a = f;
        this.f16696b = f4;
        this.f16697c = f7;
        this.f16698d = f2;
        this.f16699e = f5;
        this.f16700f = f8;
        this.f16701g = f3;
        this.f16702h = f6;
        this.f16703i = f9;
    }

    /* renamed from: a */
    public static PerspectiveTransform m5775a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return m5772b(f9, f10, f11, f12, f13, f14, f15, f16).m5774a(m5776a(f, f2, f3, f4, f5, f6, f7, f8));
    }

    /* renamed from: b */
    public static PerspectiveTransform m5772b(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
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

    /* renamed from: a */
    public void m5773a(float[] fArr) {
        int length = fArr.length;
        float f = this.f16695a;
        float f2 = this.f16696b;
        float f3 = this.f16697c;
        float f4 = this.f16698d;
        float f5 = this.f16699e;
        float f6 = this.f16700f;
        float f7 = this.f16701g;
        float f8 = this.f16702h;
        float f9 = this.f16703i;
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
    public static PerspectiveTransform m5776a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return m5772b(f, f2, f3, f4, f5, f6, f7, f8).m5777a();
    }

    /* renamed from: a */
    public PerspectiveTransform m5777a() {
        float f = this.f16699e;
        float f2 = this.f16703i;
        float f3 = this.f16700f;
        float f4 = this.f16702h;
        float f5 = (f * f2) - (f3 * f4);
        float f6 = this.f16701g;
        float f7 = this.f16698d;
        float f8 = (f3 * f6) - (f7 * f2);
        float f9 = (f7 * f4) - (f * f6);
        float f10 = this.f16697c;
        float f11 = this.f16696b;
        float f12 = (f10 * f4) - (f11 * f2);
        float f13 = this.f16695a;
        return new PerspectiveTransform(f5, f8, f9, f12, (f2 * f13) - (f10 * f6), (f6 * f11) - (f4 * f13), (f11 * f3) - (f10 * f), (f10 * f7) - (f3 * f13), (f13 * f) - (f11 * f7));
    }

    /* renamed from: a */
    public PerspectiveTransform m5774a(PerspectiveTransform jVar) {
        float f = this.f16695a;
        float f2 = jVar.f16695a;
        float f3 = this.f16698d;
        float f4 = jVar.f16696b;
        float f5 = this.f16701g;
        float f6 = jVar.f16697c;
        float f7 = (f * f2) + (f3 * f4) + (f5 * f6);
        float f8 = jVar.f16698d;
        float f9 = jVar.f16699e;
        float f10 = jVar.f16700f;
        float f11 = (f * f8) + (f3 * f9) + (f5 * f10);
        float f12 = jVar.f16701g;
        float f13 = jVar.f16702h;
        float f14 = jVar.f16703i;
        float f15 = (f * f12) + (f3 * f13) + (f5 * f14);
        float f16 = this.f16696b;
        float f17 = this.f16699e;
        float f18 = this.f16702h;
        float f19 = (f18 * f14) + (f16 * f12) + (f17 * f13);
        float f20 = this.f16697c;
        float f21 = this.f16700f;
        float f22 = (f2 * f20) + (f4 * f21);
        float f23 = this.f16703i;
        return new PerspectiveTransform(f7, f11, f15, (f16 * f2) + (f17 * f4) + (f18 * f6), (f16 * f8) + (f17 * f9) + (f18 * f10), f19, (f6 * f23) + f22, (f8 * f20) + (f9 * f21) + (f10 * f23), (f20 * f12) + (f21 * f13) + (f23 * f14));
    }
}
