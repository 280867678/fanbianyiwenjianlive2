package com.google.zxing.p243a;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;

/* renamed from: com.google.zxing.a.a */
/* loaded from: classes2.dex */
public final class AztecDetectorResult extends DetectorResult {

    /* renamed from: a */
    private final boolean f25664a;

    /* renamed from: b */
    private final int f25665b;

    /* renamed from: c */
    private final int f25666c;

    public AztecDetectorResult(BitMatrix bVar, ResultPoint[] lVarArr, boolean z, int i, int i2) {
        super(bVar, lVarArr);
        this.f25664a = z;
        this.f25665b = i;
        this.f25666c = i2;
    }

    /* renamed from: a */
    public int m16002a() {
        return this.f25666c;
    }

    /* renamed from: b */
    public int m16001b() {
        return this.f25665b;
    }

    /* renamed from: c */
    public boolean m16000c() {
        return this.f25664a;
    }
}
