package p067e.p170j.p222b.p239t.p242f;

import java.util.List;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.t.f.b */
/* loaded from: classes.dex */
public final class PDF417DetectorResult {

    /* renamed from: a */
    public final BitMatrix f16947a;

    /* renamed from: b */
    public final List<ResultPoint[]> f16948b;

    public PDF417DetectorResult(BitMatrix bVar, List<ResultPoint[]> list) {
        this.f16947a = bVar;
        this.f16948b = list;
    }

    /* renamed from: a */
    public BitMatrix m5314a() {
        return this.f16947a;
    }

    /* renamed from: b */
    public List<ResultPoint[]> m5313b() {
        return this.f16948b;
    }
}
