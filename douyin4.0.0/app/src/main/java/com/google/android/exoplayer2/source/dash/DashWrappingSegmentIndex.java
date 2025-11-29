package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.dash.p190a.RangedUri;

/* renamed from: com.google.android.exoplayer2.source.dash.f */
/* loaded from: classes.dex */
public final class DashWrappingSegmentIndex implements DashSegmentIndex {

    /* renamed from: b */
    private final ChunkIndex f18179b;

    /* renamed from: c */
    private final long f18180c;

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo24495a() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public boolean mo24492b() {
        return true;
    }

    public DashWrappingSegmentIndex(ChunkIndex aVar, long j) {
        this.f18179b = aVar;
        this.f18180c = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: c */
    public int mo24489c(long j) {
        return this.f18179b.f15848a;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo24494a(long j) {
        return this.f18179b.f15852e[(int) j] - this.f18180c;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public long mo24490b(long j, long j2) {
        return this.f18179b.f15851d[(int) j];
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: b */
    public RangedUri mo24491b(long j) {
        int i = (int) j;
        return new RangedUri(null, this.f18179b.f15850c[i], this.f18179b.f15849b[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* renamed from: a */
    public long mo24493a(long j, long j2) {
        return this.f18179b.m25834a(j + this.f18180c);
    }
}
