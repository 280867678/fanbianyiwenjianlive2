package com.google.zxing.qrcode.p242a;

import com.google.zxing.ResultPoint;

/* compiled from: FinderPattern.java */
/* renamed from: com.google.zxing.qrcode.a.d */
/* loaded from: classes.dex */
public final class C4293d extends ResultPoint {

    /* renamed from: a */
    private final float f24432a;

    /* renamed from: b */
    private final int f24433b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4293d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    private C4293d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f24432a = f3;
        this.f24433b = i;
    }

    /* renamed from: c */
    public float m12430c() {
        return this.f24432a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m12429d() {
        return this.f24433b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m12432a(float f, float f2, float f3) {
        if (Math.abs(f2 - m12664b()) > f || Math.abs(f3 - m12668a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f24432a);
        return abs <= 1.0f || abs <= this.f24432a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4293d m12431b(float f, float f2, float f3) {
        int i = this.f24433b;
        int i2 = i + 1;
        float a = (i * m12668a()) + f2;
        float f4 = i2;
        return new C4293d(a / f4, ((this.f24433b * m12664b()) + f) / f4, ((this.f24433b * this.f24432a) + f3) / f4, i2);
    }
}
