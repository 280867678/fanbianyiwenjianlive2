package com.google.zxing.qrcode.p262a;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.qrcode.a.a */
/* loaded from: classes2.dex */
public final class AlignmentPattern extends ResultPoint {

    /* renamed from: a */
    private final float f26446a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AlignmentPattern(float f, float f2, float f3) {
        super(f, f2);
        this.f26446a = f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m15037a(float f, float f2, float f3) {
        if (Math.abs(f2 - m15249b()) > f || Math.abs(f3 - m15253a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f26446a);
        return abs <= 1.0f || abs <= this.f26446a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AlignmentPattern m15036b(float f, float f2, float f3) {
        return new AlignmentPattern((m15253a() + f2) / 2.0f, (m15249b() + f) / 2.0f, (this.f26446a + f3) / 2.0f);
    }
}
