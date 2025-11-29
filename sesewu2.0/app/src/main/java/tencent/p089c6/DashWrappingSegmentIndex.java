package tencent.p089c6;

import tencent.p120d5.ChunkIndex;
import tencent.p121d6.RangedUri;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.c6.g */
/* loaded from: classes.dex */
public final class DashWrappingSegmentIndex implements DashSegmentIndex {

    /* renamed from: a */
    public final ChunkIndex f6540a;

    /* renamed from: b */
    public final long f6541b;

    public DashWrappingSegmentIndex(ChunkIndex bVar, long j) {
        this.f6540a = bVar;
        this.f6541b = j;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: a */
    public long mo9165a(long j, long j2) {
        return C6958m0.m623f(this.f6540a.f7245e, j + this.f6541b, true, true);
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: b */
    public long mo9164b(long j) {
        return this.f6540a.f7245e[(int) j] - this.f6541b;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: c */
    public long mo9163c(long j, long j2) {
        return this.f6540a.f7244d[(int) j];
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: d */
    public long mo9162d(long j, long j2) {
        return 0L;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: e */
    public long mo9161e(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: f */
    public RangedUri mo9160f(long j) {
        ChunkIndex bVar = this.f6540a;
        int i = (int) j;
        return new RangedUri(null, bVar.f7243c[i], bVar.f7242b[i]);
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: g */
    public boolean mo9159g() {
        return true;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: h */
    public long mo9158h() {
        return 0L;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: i */
    public long mo9157i(long j) {
        return this.f6540a.f7241a;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: j */
    public long mo9156j(long j, long j2) {
        return this.f6540a.f7241a;
    }
}
