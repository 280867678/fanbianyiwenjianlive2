package com.google.zxing.common;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.common.f */
/* loaded from: classes2.dex */
public class DetectorResult {

    /* renamed from: a */
    private final BitMatrix f25910a;

    /* renamed from: b */
    private final ResultPoint[] f25911b;

    public DetectorResult(BitMatrix bVar, ResultPoint[] lVarArr) {
        this.f25910a = bVar;
        this.f25911b = lVarArr;
    }

    /* renamed from: d */
    public final BitMatrix m15649d() {
        return this.f25910a;
    }

    /* renamed from: e */
    public final ResultPoint[] m15648e() {
        return this.f25911b;
    }
}
