package com.google.zxing.qrcode.p242a;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.qrcode.a.a */
/* loaded from: classes.dex */
public final class AlignmentPattern extends ResultPoint {

    /* renamed from: a */
    private final float f24420a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AlignmentPattern(float f, float f2, float f3) {
        super(f, f2);
        this.f24420a = f3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m12452a(float f, float f2, float f3) {
        if (Math.abs(f2 - m12664b()) > f || Math.abs(f3 - m12668a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f24420a);
        return abs <= 1.0f || abs <= this.f24420a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AlignmentPattern m12451b(float f, float f2, float f3) {
        return new AlignmentPattern((m12668a() + f2) / 2.0f, (m12664b() + f) / 2.0f, (this.f24420a + f3) / 2.0f);
    }
}
