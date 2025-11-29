package com.google.zxing;

import com.google.zxing.common.BitMatrix;

/* loaded from: classes2.dex */
public final class BinaryBitmap {

    /* renamed from: a */
    public final Binarizer f27969a;

    /* renamed from: b */
    public BitMatrix f27970b;

    /* renamed from: a */
    public BitMatrix m15152a() throws NotFoundException {
        if (this.f27970b == null) {
            this.f27970b = this.f27969a.mo15119a();
        }
        return this.f27970b;
    }

    public String toString() {
        try {
            return m15152a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
