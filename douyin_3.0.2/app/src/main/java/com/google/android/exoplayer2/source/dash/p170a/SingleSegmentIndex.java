package com.google.android.exoplayer2.source.dash.p170a;

import com.google.android.exoplayer2.source.dash.DashSegmentIndex;

/* renamed from: com.google.android.exoplayer2.source.dash.a.k */
/* loaded from: classes.dex */
final class SingleSegmentIndex implements DashSegmentIndex {

    /* renamed from: b */
    private final RangedUri f16066b;

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo21910a() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo21909a(long j) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo21908a(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public long mo21905b(long j, long j2) {
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public boolean mo21907b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public int mo21904c(long j) {
        return 1;
    }

    public SingleSegmentIndex(RangedUri gVar) {
        this.f16066b = gVar;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public RangedUri mo21906b(long j) {
        return this.f16066b;
    }
}
