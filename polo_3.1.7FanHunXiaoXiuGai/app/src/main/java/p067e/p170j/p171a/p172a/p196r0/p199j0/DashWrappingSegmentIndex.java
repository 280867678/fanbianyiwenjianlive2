package p067e.p170j.p171a.p172a.p196r0.p199j0;

import p067e.p170j.p171a.p172a.p179m0.ChunkIndex;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.RangedUri;

/* renamed from: e.j.a.a.r0.j0.g */
/* loaded from: classes.dex */
public final class DashWrappingSegmentIndex implements DashSegmentIndex {

    /* renamed from: a */
    public final ChunkIndex f15142a;

    /* renamed from: b */
    public final long f15143b;

    public DashWrappingSegmentIndex(ChunkIndex bVar, long j) {
        this.f15142a = bVar;
        this.f15143b = j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: a */
    public long mo7336a(long j) {
        return this.f15142a.f13830e[(int) j] - this.f15143b;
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
    public RangedUri mo7333b(long j) {
        ChunkIndex bVar = this.f15142a;
        int i = (int) j;
        return new RangedUri(null, bVar.f13828c[i], bVar.f13827b[i]);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: c */
    public int mo7331c(long j) {
        return this.f15142a.f13826a;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: a */
    public long mo7335a(long j, long j2) {
        return this.f15142a.f13829d[(int) j];
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
    /* renamed from: b */
    public long mo7332b(long j, long j2) {
        return this.f15142a.m8309c(j + this.f15143b);
    }
}
