package com.google.zxing;

import com.google.zxing.common.BitMatrix;

/* loaded from: classes2.dex */
public abstract class Binarizer {

    /* renamed from: a */
    public final LuminanceSource f27968a;

    /* renamed from: a */
    public abstract BitMatrix mo15119a() throws NotFoundException;

    /* renamed from: b */
    public final LuminanceSource m15153b() {
        return this.f27968a;
    }
}
