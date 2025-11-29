package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;

/* loaded from: classes.dex */
public final class DashWrappingSegmentIndex implements DashSegmentIndex {

    /* renamed from: a */
    public final ChunkIndex f17098a;

    /* renamed from: b */
    public final long f17099b;

    public DashWrappingSegmentIndex(ChunkIndex chunkIndex, long j) {
        this.f17098a = chunkIndex;
        this.f17099b = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo27632a(long j) {
        return this.f17098a.f15030e[(int) j] - this.f17099b;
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
        ChunkIndex chunkIndex = this.f17098a;
        int i = (int) j;
        return new RangedUri(null, chunkIndex.f15028c[i], chunkIndex.f15027b[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public long mo27627c(long j) {
        return this.f17098a.f15026a;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public long mo27626c(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: d */
    public long mo27625d(long j, long j2) {
        return this.f17098a.m29378c(j + this.f17099b);
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: e */
    public long mo27624e(long j, long j2) {
        return this.f17098a.f15026a;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo27631a(long j, long j2) {
        return this.f17098a.f15029d[(int) j];
    }
}
