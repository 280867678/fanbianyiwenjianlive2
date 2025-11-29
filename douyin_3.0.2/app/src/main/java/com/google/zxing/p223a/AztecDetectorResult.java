package com.google.zxing.p223a;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;

/* renamed from: com.google.zxing.a.a */
/* loaded from: classes.dex */
public final class AztecDetectorResult extends DetectorResult {

    /* renamed from: a */
    private final boolean f23638a;

    /* renamed from: b */
    private final int f23639b;

    /* renamed from: c */
    private final int f23640c;

    public AztecDetectorResult(BitMatrix bVar, ResultPoint[] lVarArr, boolean z, int i, int i2) {
        super(bVar, lVarArr);
        this.f23638a = z;
        this.f23639b = i;
        this.f23640c = i2;
    }

    /* renamed from: a */
    public int m13417a() {
        return this.f23640c;
    }

    /* renamed from: b */
    public int m13416b() {
        return this.f23639b;
    }

    /* renamed from: c */
    public boolean m13415c() {
        return this.f23638a;
    }
}
