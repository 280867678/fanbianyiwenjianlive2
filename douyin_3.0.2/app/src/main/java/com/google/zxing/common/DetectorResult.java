package com.google.zxing.common;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.common.f */
/* loaded from: classes.dex */
public class DetectorResult {

    /* renamed from: a */
    private final BitMatrix f23884a;

    /* renamed from: b */
    private final ResultPoint[] f23885b;

    public DetectorResult(BitMatrix bVar, ResultPoint[] lVarArr) {
        this.f23884a = bVar;
        this.f23885b = lVarArr;
    }

    /* renamed from: d */
    public final BitMatrix m13064d() {
        return this.f23884a;
    }

    /* renamed from: e */
    public final ResultPoint[] m13063e() {
        return this.f23885b;
    }
}
