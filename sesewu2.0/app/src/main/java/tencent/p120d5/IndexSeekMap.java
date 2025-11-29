package tencent.p120d5;

import tencent.p120d5.SeekMap;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d5.p */
/* loaded from: classes.dex */
public final class IndexSeekMap implements SeekMap {

    /* renamed from: a */
    public final long[] f7285a;

    /* renamed from: b */
    public final long[] f7286b;

    /* renamed from: c */
    public final long f7287c;

    /* renamed from: d */
    public final boolean f7288d;

    public IndexSeekMap(long[] jArr, long[] jArr2, long j) {
        C5817h0.m2460f(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f7288d = z;
        if (!z || jArr2[0] <= 0) {
            this.f7285a = jArr;
            this.f7286b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f7285a = jArr3;
            long[] jArr4 = new long[i];
            this.f7286b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f7287c = j;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return this.f7288d;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        if (!this.f7288d) {
            return new SeekMap.C1490a(SeekPoint.f7294c);
        }
        int f = C6958m0.m623f(this.f7286b, j, true, true);
        long[] jArr = this.f7286b;
        long j2 = jArr[f];
        long[] jArr2 = this.f7285a;
        SeekPoint sVar = new SeekPoint(j2, jArr2[f]);
        if (j2 == j || f == jArr.length - 1) {
            return new SeekMap.C1490a(sVar);
        }
        int i = f + 1;
        return new SeekMap.C1490a(sVar, new SeekPoint(jArr[i], jArr2[i]));
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f7287c;
    }
}
