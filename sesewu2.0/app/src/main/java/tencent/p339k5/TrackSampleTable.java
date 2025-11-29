package tencent.p339k5;

import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.k5.p */
/* loaded from: classes.dex */
public final class TrackSampleTable {

    /* renamed from: a */
    public final Track f12554a;

    /* renamed from: b */
    public final int f12555b;

    /* renamed from: c */
    public final long[] f12556c;

    /* renamed from: d */
    public final int[] f12557d;

    /* renamed from: e */
    public final int f12558e;

    /* renamed from: f */
    public final long[] f12559f;

    /* renamed from: g */
    public final int[] f12560g;

    /* renamed from: h */
    public final long f12561h;

    public TrackSampleTable(Track mVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = false;
        C5817h0.m2460f(iArr.length == jArr2.length);
        C5817h0.m2460f(jArr.length == jArr2.length);
        C5817h0.m2460f(iArr2.length == jArr2.length ? true : z);
        this.f12554a = mVar;
        this.f12556c = jArr;
        this.f12557d = iArr;
        this.f12558e = i;
        this.f12559f = jArr2;
        this.f12560g = iArr2;
        this.f12561h = j;
        this.f12555b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: a */
    public int m7459a(long j) {
        for (int f = C6958m0.m623f(this.f12559f, j, true, false); f >= 0; f--) {
            if ((this.f12560g[f] & 1) != 0) {
                return f;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m7458b(long j) {
        for (int b = C6958m0.m627b(this.f12559f, j, true, false); b < this.f12559f.length; b++) {
            if ((this.f12560g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }
}
