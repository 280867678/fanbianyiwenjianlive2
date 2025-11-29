package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.source.dash.DashSegmentIndex;

/* loaded from: classes.dex */
public final class SingleSegmentIndex implements DashSegmentIndex {

    /* renamed from: a */
    public final RangedUri f17234a;

    public SingleSegmentIndex(RangedUri rangedUri) {
        this.f17234a = rangedUri;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo27632a(long j) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo27631a(long j, long j2) {
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public boolean mo27633a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public long mo27630b() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public long mo27628b(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public RangedUri mo27629b(long j) {
        return this.f17234a;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public long mo27627c(long j) {
        return 1L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public long mo27626c(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: d */
    public long mo27625d(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: e */
    public long mo27624e(long j, long j2) {
        return 1L;
    }
}
