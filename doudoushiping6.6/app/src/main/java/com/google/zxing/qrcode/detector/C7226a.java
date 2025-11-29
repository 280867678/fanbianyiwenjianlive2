package com.google.zxing.qrcode.detector;

import com.google.zxing.C7108l;

/* renamed from: com.google.zxing.qrcode.detector.a */
/* loaded from: classes4.dex */
public final class C7226a extends C7108l {

    /* renamed from: a */
    private final float f23838a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7226a(float f, float f2, float f3) {
        super(f, f2);
        this.f23838a = f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m46004a(float f, float f2, float f3) {
        if (Math.abs(f2 - m46541b()) > f || Math.abs(f3 - m46545a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f23838a);
        return abs <= 1.0f || abs <= this.f23838a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7226a m46003b(float f, float f2, float f3) {
        return new C7226a((m46545a() + f2) / 2.0f, (m46541b() + f) / 2.0f, (this.f23838a + f3) / 2.0f);
    }
}
