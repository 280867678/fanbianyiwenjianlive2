package com.google.android.exoplayer2.source.dash.p190a;

import com.google.android.exoplayer2.source.dash.DashSegmentIndex;

/* renamed from: com.google.android.exoplayer2.source.dash.a.k */
/* loaded from: classes.dex */
final class SingleSegmentIndex implements DashSegmentIndex {

    /* renamed from: b */
    private final RangedUri f18092b;

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo24495a() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo24494a(long j) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo24493a(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public long mo24490b(long j, long j2) {
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public boolean mo24492b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public int mo24489c(long j) {
        return 1;
    }

    public SingleSegmentIndex(RangedUri gVar) {
        this.f18092b = gVar;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public RangedUri mo24491b(long j) {
        return this.f18092b;
    }
}
