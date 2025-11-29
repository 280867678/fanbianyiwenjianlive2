package com.google.zxing.qrcode.detector;

import com.google.zxing.C7108l;

/* renamed from: com.google.zxing.qrcode.detector.d */
/* loaded from: classes4.dex */
public final class C7229d extends C7108l {

    /* renamed from: a */
    private final float f23850a;

    /* renamed from: b */
    private final int f23851b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7229d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    private C7229d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f23850a = f3;
        this.f23851b = i;
    }

    /* renamed from: c */
    public float m45982c() {
        return this.f23850a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m45981d() {
        return this.f23851b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m45984a(float f, float f2, float f3) {
        if (Math.abs(f2 - m46541b()) > f || Math.abs(f3 - m46545a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f23850a);
        return abs <= 1.0f || abs <= this.f23850a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7229d m45983b(float f, float f2, float f3) {
        int i = this.f23851b;
        int i2 = i + 1;
        float a = (i * m46545a()) + f2;
        float f4 = i2;
        return new C7229d(a / f4, ((this.f23851b * m46541b()) + f) / f4, ((this.f23851b * this.f23850a) + f3) / f4, i2);
    }
}
