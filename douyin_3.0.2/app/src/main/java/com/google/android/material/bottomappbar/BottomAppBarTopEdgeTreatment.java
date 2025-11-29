package com.google.android.material.bottomappbar;

import com.google.android.material.p210i.EdgeTreatment;
import com.google.android.material.p210i.ShapePath;

/* renamed from: com.google.android.material.bottomappbar.a */
/* loaded from: classes.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    private static final int f21864a = 90;

    /* renamed from: b */
    private static final int f21865b = 180;

    /* renamed from: c */
    private static final int f21866c = 270;

    /* renamed from: d */
    private static final int f21867d = 180;

    /* renamed from: e */
    private float f21868e;

    /* renamed from: f */
    private float f21869f;

    /* renamed from: g */
    private float f21870g;

    /* renamed from: h */
    private float f21871h;

    /* renamed from: i */
    private float f21872i;

    public BottomAppBarTopEdgeTreatment(float f, float f2, float f3) {
        this.f21869f = f;
        this.f21868e = f2;
        this.f21871h = f3;
        if (f3 >= 0.0f) {
            this.f21872i = 0.0f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    @Override // com.google.android.material.p210i.EdgeTreatment
    /* renamed from: a */
    public void mo14773a(float f, float f2, ShapePath gVar) {
        float f3 = this.f21870g;
        if (f3 == 0.0f) {
            gVar.m14797b(f, 0.0f);
            return;
        }
        float f4 = ((this.f21869f * 2.0f) + f3) / 2.0f;
        float f5 = f2 * this.f21868e;
        float f6 = (f / 2.0f) + this.f21872i;
        float f7 = (this.f21871h * f2) + ((1.0f - f2) * f4);
        if (f7 / f4 >= 1.0f) {
            gVar.m14797b(f, 0.0f);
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
        gVar.m14797b(f13, 0.0f);
        float f14 = f5 * 2.0f;
        gVar.m14799a(f13, 0.0f, f10 + f5, f14, 270.0f, degrees);
        gVar.m14799a(f6 - f4, (-f4) - f7, f6 + f4, f4 - f7, 180.0f - f12, (f12 * 2.0f) - 180.0f);
        gVar.m14799a(f11 - f5, 0.0f, f11 + f5, f14, 270.0f - degrees, degrees);
        gVar.m14797b(f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15320a(float f) {
        this.f21872i = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m15321a() {
        return this.f21872i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m15319b() {
        return this.f21871h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15318b(float f) {
        this.f21871h = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m15317c() {
        return this.f21870g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m15316c(float f) {
        this.f21870g = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m15315d() {
        return this.f21869f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m15314d(float f) {
        this.f21869f = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m15313e() {
        return this.f21868e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m15312e(float f) {
        this.f21868e = f;
    }
}
