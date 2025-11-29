package tencent.p121d6;

import tencent.p089c6.DashSegmentIndex;

/* renamed from: tencent.d6.l */
/* loaded from: classes.dex */
public final class SingleSegmentIndex implements DashSegmentIndex {

    /* renamed from: a */
    public final RangedUri f7396a;

    public SingleSegmentIndex(RangedUri hVar) {
        this.f7396a = hVar;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: a */
    public long mo9165a(long j, long j2) {
        return 0L;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: b */
    public long mo9164b(long j) {
        return 0L;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: c */
    public long mo9163c(long j, long j2) {
        return j2;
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
        return this.f7396a;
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
        return 1L;
    }

    @Override // tencent.p089c6.DashSegmentIndex
    /* renamed from: j */
    public long mo9156j(long j, long j2) {
        return 1L;
    }
}
