package com.google.android.exoplayer2.source.dash.k;

import com.google.android.exoplayer2.source.dash.d;

/* compiled from: SingleSegmentIndex.java */
/* loaded from: classes.dex */
final class k implements d {

    /* renamed from: b  reason: collision with root package name */
    private final g f5187b;

    public k(g gVar) {
        this.f5187b = gVar;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public long a(long j) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public long a(long j, long j2) {
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public long b() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public long b(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public g b(long j) {
        return this.f5187b;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public int c(long j) {
        return 1;
    }
}
