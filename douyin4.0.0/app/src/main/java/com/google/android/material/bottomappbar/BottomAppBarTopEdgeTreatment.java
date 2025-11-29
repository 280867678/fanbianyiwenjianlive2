package com.google.android.material.bottomappbar;

import com.google.android.material.p230i.EdgeTreatment;
import com.google.android.material.p230i.ShapePath;

/* renamed from: com.google.android.material.bottomappbar.a */
/* loaded from: classes.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    private static final int f23890a = 90;

    /* renamed from: b */
    private static final int f23891b = 180;

    /* renamed from: c */
    private static final int f23892c = 270;

    /* renamed from: d */
    private static final int f23893d = 180;

    /* renamed from: e */
    private float f23894e;

    /* renamed from: f */
    private float f23895f;

    /* renamed from: g */
    private float f23896g;

    /* renamed from: h */
    private float f23897h;

    /* renamed from: i */
    private float f23898i;

    public BottomAppBarTopEdgeTreatment(float f, float f2, float f3) {
        this.f23895f = f;
        this.f23894e = f2;
        this.f23897h = f3;
        if (f3 >= 0.0f) {
            this.f23898i = 0.0f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    @Override // com.google.android.material.p230i.EdgeTreatment
    /* renamed from: a */
    public void mo17358a(float f, float f2, ShapePath gVar) {
        float f3 = this.f23896g;
        if (f3 == 0.0f) {
            gVar.m17382b(f, 0.0f);
            return;
        }
        float f4 = ((this.f23895f * 2.0f) + f3) / 2.0f;
        float f5 = f2 * this.f23894e;
        float f6 = (f / 2.0f) + this.f23898i;
        float f7 = (this.f23897h * f2) + ((1.0f - f2) * f4);
        if (f7 / f4 >= 1.0f) {
            gVar.m17382b(f, 0.0f);
            return;
        }
        float f8 = f4 + f5;
        float f9 = f7 + f5;
        float sqrt = (float) Math.sqrt((f8 * f8) - (f9 * f9));
        float f10 = f6 - sqrt;
        float f11 = f6 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f9));
        float f12 = 90.0f - degrees;
        float f13 = f10 - f5;
        gVar.m17382b(f13, 0.0f);
        float f14 = f5 * 2.0f;
        gVar.m17384a(f13, 0.0f, f10 + f5, f14, 270.0f, degrees);
        gVar.m17384a(f6 - f4, (-f4) - f7, f6 + f4, f4 - f7, 180.0f - f12, (f12 * 2.0f) - 180.0f);
        gVar.m17384a(f11 - f5, 0.0f, f11 + f5, f14, 270.0f - degrees, degrees);
        gVar.m17382b(f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17905a(float f) {
        this.f23898i = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m17906a() {
        return this.f23898i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m17904b() {
        return this.f23897h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m17903b(float f) {
        this.f23897h = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m17902c() {
        return this.f23896g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m17901c(float f) {
        this.f23896g = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m17900d() {
        return this.f23895f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m17899d(float f) {
        this.f23895f = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m17898e() {
        return this.f23894e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m17897e(float f) {
        this.f23894e = f;
    }
}
