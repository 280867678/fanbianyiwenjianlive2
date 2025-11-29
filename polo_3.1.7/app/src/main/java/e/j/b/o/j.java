package e.j.b.o;

/* compiled from: PerspectiveTransform.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final float f11073a;

    /* renamed from: b  reason: collision with root package name */
    public final float f11074b;

    /* renamed from: c  reason: collision with root package name */
    public final float f11075c;

    /* renamed from: d  reason: collision with root package name */
    public final float f11076d;

    /* renamed from: e  reason: collision with root package name */
    public final float f11077e;

    /* renamed from: f  reason: collision with root package name */
    public final float f11078f;

    /* renamed from: g  reason: collision with root package name */
    public final float f11079g;

    /* renamed from: h  reason: collision with root package name */
    public final float f11080h;

    /* renamed from: i  reason: collision with root package name */
    public final float f11081i;

    public j(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        this.f11073a = f2;
        this.f11074b = f5;
        this.f11075c = f8;
        this.f11076d = f3;
        this.f11077e = f6;
        this.f11078f = f9;
        this.f11079g = f4;
        this.f11080h = f7;
        this.f11081i = f10;
    }

    public static j a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return b(f10, f11, f12, f13, f14, f15, f16, f17).a(a(f2, f3, f4, f5, f6, f7, f8, f9));
    }

    public static j b(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = ((f2 - f4) + f6) - f8;
        float f11 = ((f3 - f5) + f7) - f9;
        if (f10 == 0.0f && f11 == 0.0f) {
            return new j(f4 - f2, f6 - f4, f2, f5 - f3, f7 - f5, f3, 0.0f, 0.0f, 1.0f);
        }
        float f12 = f4 - f6;
        float f13 = f8 - f6;
        float f14 = f5 - f7;
        float f15 = f9 - f7;
        float f16 = (f12 * f15) - (f13 * f14);
        float f17 = ((f15 * f10) - (f13 * f11)) / f16;
        float f18 = ((f12 * f11) - (f10 * f14)) / f16;
        return new j((f17 * f4) + (f4 - f2), (f18 * f8) + (f8 - f2), f2, (f5 - f3) + (f17 * f5), (f9 - f3) + (f18 * f9), f3, f17, f18, 1.0f);
    }

    public void a(float[] fArr) {
        int length = fArr.length;
        float f2 = this.f11073a;
        float f3 = this.f11074b;
        float f4 = this.f11075c;
        float f5 = this.f11076d;
        float f6 = this.f11077e;
        float f7 = this.f11078f;
        float f8 = this.f11079g;
        float f9 = this.f11080h;
        float f10 = this.f11081i;
        for (int i2 = 0; i2 < length; i2 += 2) {
            float f11 = fArr[i2];
            int i3 = i2 + 1;
            float f12 = fArr[i3];
            float f13 = (f4 * f11) + (f7 * f12) + f10;
            fArr[i2] = (((f2 * f11) + (f5 * f12)) + f8) / f13;
            fArr[i3] = (((f11 * f3) + (f12 * f6)) + f9) / f13;
        }
    }

    public static j a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        return b(f2, f3, f4, f5, f6, f7, f8, f9).a();
    }

    public j a() {
        float f2 = this.f11077e;
        float f3 = this.f11081i;
        float f4 = this.f11078f;
        float f5 = this.f11080h;
        float f6 = (f2 * f3) - (f4 * f5);
        float f7 = this.f11079g;
        float f8 = this.f11076d;
        float f9 = (f4 * f7) - (f8 * f3);
        float f10 = (f8 * f5) - (f2 * f7);
        float f11 = this.f11075c;
        float f12 = this.f11074b;
        float f13 = (f11 * f5) - (f12 * f3);
        float f14 = this.f11073a;
        return new j(f6, f9, f10, f13, (f3 * f14) - (f11 * f7), (f7 * f12) - (f5 * f14), (f12 * f4) - (f11 * f2), (f11 * f8) - (f4 * f14), (f14 * f2) - (f12 * f8));
    }

    public j a(j jVar) {
        float f2 = this.f11073a;
        float f3 = jVar.f11073a;
        float f4 = this.f11076d;
        float f5 = jVar.f11074b;
        float f6 = this.f11079g;
        float f7 = jVar.f11075c;
        float f8 = (f2 * f3) + (f4 * f5) + (f6 * f7);
        float f9 = jVar.f11076d;
        float f10 = jVar.f11077e;
        float f11 = jVar.f11078f;
        float f12 = (f2 * f9) + (f4 * f10) + (f6 * f11);
        float f13 = jVar.f11079g;
        float f14 = jVar.f11080h;
        float f15 = jVar.f11081i;
        float f16 = (f2 * f13) + (f4 * f14) + (f6 * f15);
        float f17 = this.f11074b;
        float f18 = this.f11077e;
        float f19 = this.f11080h;
        float f20 = (f19 * f15) + (f17 * f13) + (f18 * f14);
        float f21 = this.f11075c;
        float f22 = this.f11078f;
        float f23 = (f3 * f21) + (f5 * f22);
        float f24 = this.f11081i;
        return new j(f8, f12, f16, (f17 * f3) + (f18 * f5) + (f19 * f7), (f17 * f9) + (f18 * f10) + (f19 * f11), f20, (f7 * f24) + f23, (f9 * f21) + (f10 * f22) + (f11 * f24), (f21 * f13) + (f22 * f14) + (f24 * f15));
    }
}
