package p067e.p170j.p222b.p223n;

import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DetectorResult;

/* renamed from: e.j.b.n.a */
/* loaded from: classes.dex */
public final class AztecDetectorResult extends DetectorResult {

    /* renamed from: c */
    public final boolean f16641c;

    /* renamed from: d */
    public final int f16642d;

    /* renamed from: e */
    public final int f16643e;

    public AztecDetectorResult(BitMatrix bVar, ResultPoint[] kVarArr, boolean z, int i, int i2) {
        super(bVar, kVarArr);
        this.f16641c = z;
        this.f16642d = i;
        this.f16643e = i2;
    }

    /* renamed from: c */
    public int m5902c() {
        return this.f16642d;
    }

    /* renamed from: d */
    public int m5901d() {
        return this.f16643e;
    }

    /* renamed from: e */
    public boolean m5900e() {
        return this.f16641c;
    }
}
