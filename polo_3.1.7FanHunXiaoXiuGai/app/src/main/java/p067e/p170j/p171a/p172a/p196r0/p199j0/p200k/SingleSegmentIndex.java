package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex;

/* renamed from: e.j.a.a.r0.j0.k.k */
/* loaded from: classes.dex */
public final class SingleSegmentIndex implements DashSegmentIndex {

    /* renamed from: a */
    public final RangedUri f15262a;

    public SingleSegmentIndex(RangedUri hVar) {
        this.f15262a = hVar;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: a */
    public long mo7336a(long j) {
        return 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: a */
    public long mo7335a(long j, long j2) {
        return j2;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: a */
    public boolean mo7337a() {
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: b */
    public long mo7334b() {
        return 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: b */
    public long mo7332b(long j, long j2) {
        return 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: b */
    public RangedUri mo7333b(long j) {
        return this.f15262a;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: c */
    public int mo7331c(long j) {
        return 1;
    }
}
