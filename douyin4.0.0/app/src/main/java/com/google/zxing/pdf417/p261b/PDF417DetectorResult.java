package com.google.zxing.pdf417.p261b;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.List;

/* renamed from: com.google.zxing.pdf417.b.b */
/* loaded from: classes2.dex */
public final class PDF417DetectorResult {

    /* renamed from: a */
    private final BitMatrix f26382a;

    /* renamed from: b */
    private final List<ResultPoint[]> f26383b;

    public PDF417DetectorResult(BitMatrix bVar, List<ResultPoint[]> list) {
        this.f26382a = bVar;
        this.f26383b = list;
    }

    /* renamed from: a */
    public BitMatrix m15111a() {
        return this.f26382a;
    }

    /* renamed from: b */
    public List<ResultPoint[]> m15110b() {
        return this.f26383b;
    }
}
