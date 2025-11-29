package com.google.android.material.bottomappbar;

import p063c.p118i.p119a.p166b.p180y.C2604f;
import p063c.p118i.p119a.p166b.p180y.C2622o;

/* renamed from: com.google.android.material.bottomappbar.a */
/* loaded from: classes.dex */
public class C4695a extends C2604f implements Cloneable {

    /* renamed from: a */
    private float f18133a;

    /* renamed from: b */
    private float f18134b;

    /* renamed from: c */
    private float f18135c;

    /* renamed from: d */
    private float f18136d;

    /* renamed from: e */
    private float f18137e = 0.0f;

    public C4695a(float f, float f2, float f3) {
        this.f18134b = f;
        this.f18133a = f2;
        m10315h(f3);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2604f
    /* renamed from: b */
    public void mo10321b(float f, float f2, float f3, C2622o c2622o) {
        float f4 = this.f18135c;
        if (f4 == 0.0f) {
            c2622o.m16445m(f, 0.0f);
            return;
        }
        float f5 = ((this.f18134b * 2.0f) + f4) / 2.0f;
        float f6 = f3 * this.f18133a;
        float f7 = f2 + this.f18137e;
        float f8 = (this.f18136d * f3) + ((1.0f - f3) * f5);
        if (f8 / f5 >= 1.0f) {
            c2622o.m16445m(f, 0.0f);
            return;
        }
        float f9 = f5 + f6;
        float f10 = f8 + f6;
        float sqrt = (float) Math.sqrt((f9 * f9) - (f10 * f10));
        float f11 = f7 - sqrt;
        float f12 = f7 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f10));
        float f13 = 90.0f - degrees;
        c2622o.m16445m(f11, 0.0f);
        float f14 = f6 * 2.0f;
        c2622o.m16457a(f11 - f6, 0.0f, f11 + f6, f14, 270.0f, degrees);
        c2622o.m16457a(f7 - f5, (-f5) - f8, f7 + f5, f5 - f8, 180.0f - f13, (f13 * 2.0f) - 180.0f);
        c2622o.m16457a(f12 - f6, 0.0f, f12 + f6, f14, 270.0f - degrees, degrees);
        c2622o.m16445m(f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m10320c() {
        return this.f18136d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m10319d() {
        return this.f18134b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m10318e() {
        return this.f18133a;
    }

    /* renamed from: f */
    public float m10317f() {
        return this.f18135c;
    }

    /* renamed from: g */
    public float m10316g() {
        return this.f18137e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m10315h(float f) {
        if (f >= 0.0f) {
            this.f18136d = f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m10314i(float f) {
        this.f18134b = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m10313j(float f) {
        this.f18133a = f;
    }

    /* renamed from: k */
    public void m10312k(float f) {
        this.f18135c = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m10311m(float f) {
        this.f18137e = f;
    }
}
