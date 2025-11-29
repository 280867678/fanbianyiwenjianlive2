package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.dash.p170a.RangedUri;

/* renamed from: com.google.android.exoplayer2.source.dash.f */
/* loaded from: classes.dex */
public final class DashWrappingSegmentIndex implements DashSegmentIndex {

    /* renamed from: b */
    private final ChunkIndex f16153b;

    /* renamed from: c */
    private final long f16154c;

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo21910a() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public boolean mo21907b() {
        return true;
    }

    public DashWrappingSegmentIndex(ChunkIndex aVar, long j) {
        this.f16153b = aVar;
        this.f16154c = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public int mo21904c(long j) {
        return this.f16153b.f13822a;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo21909a(long j) {
        return this.f16153b.f13826e[(int) j] - this.f16154c;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public long mo21905b(long j, long j2) {
        return this.f16153b.f13825d[(int) j];
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public RangedUri mo21906b(long j) {
        int i = (int) j;
        return new RangedUri(null, this.f16153b.f13824c[i], this.f16153b.f13823b[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo21908a(long j, long j2) {
        return this.f16153b.m23249a(j + this.f16154c);
    }
}
