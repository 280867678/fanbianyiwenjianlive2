package com.google.zxing.pdf417.p241b;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.List;

/* renamed from: com.google.zxing.pdf417.b.b */
/* loaded from: classes.dex */
public final class PDF417DetectorResult {

    /* renamed from: a */
    private final BitMatrix f24356a;

    /* renamed from: b */
    private final List<ResultPoint[]> f24357b;

    public PDF417DetectorResult(BitMatrix bVar, List<ResultPoint[]> list) {
        this.f24356a = bVar;
        this.f24357b = list;
    }

    /* renamed from: a */
    public BitMatrix m12526a() {
        return this.f24356a;
    }

    /* renamed from: b */
    public List<ResultPoint[]> m12525b() {
        return this.f24357b;
    }
}
