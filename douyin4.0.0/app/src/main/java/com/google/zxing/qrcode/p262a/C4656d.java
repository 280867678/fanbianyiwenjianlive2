package com.google.zxing.qrcode.p262a;

import com.google.zxing.ResultPoint;

/* compiled from: FinderPattern.java */
/* renamed from: com.google.zxing.qrcode.a.d */
/* loaded from: classes2.dex */
public final class C4656d extends ResultPoint {

    /* renamed from: a */
    private final float f26458a;

    /* renamed from: b */
    private final int f26459b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4656d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    private C4656d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f26458a = f3;
        this.f26459b = i;
    }

    /* renamed from: c */
    public float m15015c() {
        return this.f26458a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15014d() {
        return this.f26459b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m15017a(float f, float f2, float f3) {
        if (Math.abs(f2 - m15249b()) > f || Math.abs(f3 - m15253a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f26458a);
        return abs <= 1.0f || abs <= this.f26458a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4656d m15016b(float f, float f2, float f3) {
        int i = this.f26459b;
        int i2 = i + 1;
        float a = (i * m15253a()) + f2;
        float f4 = i2;
        return new C4656d(a / f4, ((this.f26459b * m15249b()) + f) / f4, ((this.f26459b * this.f26458a) + f3) / f4, i2);
    }
}
