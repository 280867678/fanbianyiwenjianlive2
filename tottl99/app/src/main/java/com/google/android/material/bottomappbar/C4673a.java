package com.google.android.material.bottomappbar;

import p063c.p118i.p119a.p166b.p180y.C2586f;
import p063c.p118i.p119a.p166b.p180y.C2604o;

/* renamed from: com.google.android.material.bottomappbar.a */
/* loaded from: classes.dex */
public class C4673a extends C2586f implements Cloneable {

    /* renamed from: a */
    private float f18120a;

    /* renamed from: b */
    private float f18121b;

    /* renamed from: c */
    private float f18122c;

    /* renamed from: d */
    private float f18123d;

    /* renamed from: e */
    private float f18124e = 0.0f;

    public C4673a(float f, float f2, float f3) {
        this.f18121b = f;
        this.f18120a = f2;
        mo16349h(f3);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2586f
    /* renamed from: b */
    public void mo9284b(float f, float f2, float f3, C2604o c2604o) {
        float f4 = this.f18122c;
        if (f4 == 0.0f) {
            c2604o.mo9393m(f, 0.0f);
            return;
        }
        float f5 = ((this.f18121b * 2.0f) + f4) / 2.0f;
        float f6 = f3 * this.f18120a;
        float f7 = f2 + this.f18124e;
        float f8 = (this.f18123d * f3) + ((1.0f - f3) * f5);
        if (f8 / f5 >= 1.0f) {
            c2604o.mo9393m(f, 0.0f);
            return;
        }
        float f9 = f5 + f6;
        float f10 = f8 + f6;
        float sqrt = (float) Math.sqrt((f9 * f9) - (f10 * f10));
        float f11 = f7 - sqrt;
        float f12 = f7 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f10));
        float f13 = 90.0f - degrees;
        c2604o.mo9393m(f11, 0.0f);
        float f14 = f6 * 2.0f;
        c2604o.mo9385a(f11 - f6, 0.0f, f11 + f6, f14, 270.0f, degrees);
        c2604o.mo9385a(f7 - f5, (-f5) - f8, f7 + f5, f5 - f8, 180.0f - f13, (f13 * 2.0f) - 180.0f);
        c2604o.mo9385a(f12 - f6, 0.0f, f12 + f6, f14, 270.0f - degrees, degrees);
        c2604o.mo9393m(f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float mo16344c() {
        return this.f18123d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float mo16345d() {
        return this.f18121b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float mo16346e() {
        return this.f18120a;
    }

    /* renamed from: f */
    public float mo16347f() {
        return this.f18122c;
    }

    /* renamed from: g */
    public float mo16348g() {
        return this.f18124e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo16349h(float f) {
        if (f >= 0.0f) {
            this.f18123d = f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo16350i(float f) {
        this.f18121b = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void mo16351j(float f) {
        this.f18120a = f;
    }

    /* renamed from: k */
    public void mo16352k(float f) {
        this.f18122c = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void mo16353m(float f) {
        this.f18124e = f;
    }
}
