package tencent.p308j5;

import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.j5.h */
/* loaded from: classes.dex */
public final class VbriSeeker implements Seeker {

    /* renamed from: a */
    public final long[] f11527a;

    /* renamed from: b */
    public final long[] f11528b;

    /* renamed from: c */
    public final long f11529c;

    /* renamed from: d */
    public final long f11530d;

    public VbriSeeker(long[] jArr, long[] jArr2, long j, long j2) {
        this.f11527a = jArr;
        this.f11528b = jArr2;
        this.f11529c = j;
        this.f11530d = j2;
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: b */
    public long mo7823b(long j) {
        return this.f11527a[C6958m0.m623f(this.f11528b, j, true, true)];
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: d */
    public long mo7822d() {
        return this.f11530d;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return true;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        int f = C6958m0.m623f(this.f11527a, j, true, true);
        long[] jArr = this.f11527a;
        long j2 = jArr[f];
        long[] jArr2 = this.f11528b;
        SeekPoint sVar = new SeekPoint(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new SeekMap.C1490a(sVar);
        }
        int i = f + 1;
        return new SeekMap.C1490a(sVar, new SeekPoint(jArr[i], jArr2[i]));
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f11529c;
    }
}
