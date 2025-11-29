package com.google.android.material.bottomappbar;

import p063c.p120j.p121a.p168b.p182y.C2628f;
import p063c.p120j.p121a.p168b.p182y.C2646o;

/* renamed from: com.google.android.material.bottomappbar.a */
/* loaded from: classes.dex */
public class C4768a extends C2628f implements Cloneable {

    /* renamed from: a */
    private float f18306a;

    /* renamed from: b */
    private float f18307b;

    /* renamed from: c */
    private float f18308c;

    /* renamed from: d */
    private float f18309d;

    /* renamed from: e */
    private float f18310e = 0.0f;

    public C4768a(float f, float f2, float f3) {
        this.f18307b = f;
        this.f18306a = f2;
        m11225h(f3);
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2628f
    /* renamed from: b */
    public void mo11231b(float f, float f2, float f3, C2646o c2646o) {
        float f4 = this.f18308c;
        if (f4 == 0.0f) {
            c2646o.m17452m(f, 0.0f);
            return;
        }
        float f5 = ((this.f18307b * 2.0f) + f4) / 2.0f;
        float f6 = f3 * this.f18306a;
        float f7 = f2 + this.f18310e;
        float f8 = (this.f18309d * f3) + ((1.0f - f3) * f5);
        if (f8 / f5 >= 1.0f) {
            c2646o.m17452m(f, 0.0f);
            return;
        }
        float f9 = f5 + f6;
        float f10 = f8 + f6;
        float sqrt = (float) Math.sqrt((f9 * f9) - (f10 * f10));
        float f11 = f7 - sqrt;
        float f12 = f7 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f10));
        float f13 = 90.0f - degrees;
        c2646o.m17452m(f11, 0.0f);
        float f14 = f6 * 2.0f;
        c2646o.m17464a(f11 - f6, 0.0f, f11 + f6, f14, 270.0f, degrees);
        c2646o.m17464a(f7 - f5, (-f5) - f8, f7 + f5, f5 - f8, 180.0f - f13, (f13 * 2.0f) - 180.0f);
        c2646o.m17464a(f12 - f6, 0.0f, f12 + f6, f14, 270.0f - degrees, degrees);
        c2646o.m17452m(f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m11230c() {
        return this.f18309d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m11229d() {
        return this.f18307b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m11228e() {
        return this.f18306a;
    }

    /* renamed from: f */
    public float m11227f() {
        return this.f18308c;
    }

    /* renamed from: g */
    public float m11226g() {
        return this.f18310e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m11225h(float f) {
        if (f >= 0.0f) {
            this.f18309d = f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m11224i(float f) {
        this.f18307b = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m11223j(float f) {
        this.f18306a = f;
    }

    /* renamed from: k */
    public void m11222k(float f) {
        this.f18308c = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m11221l(float f) {
        this.f18310e = f;
    }
}
