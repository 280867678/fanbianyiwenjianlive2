package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.e0.a;
import com.google.android.exoplayer2.source.dash.k.g;

/* compiled from: DashWrappingSegmentIndex.java */
/* loaded from: classes.dex */
public final class f implements d {

    /* renamed from: b  reason: collision with root package name */
    private final a f5128b;

    /* renamed from: c  reason: collision with root package name */
    private final long f5129c;

    public f(a aVar, long j) {
        this.f5128b = aVar;
        this.f5129c = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public long a(long j) {
        return this.f5128b.h[(int) j] - this.f5129c;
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
    public g b(long j) {
        a aVar = this.f5128b;
        int i = (int) j;
        return new g(null, aVar.f[i], aVar.e[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public int c(long j) {
        return this.f5128b.f4619d;
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public long a(long j, long j2) {
        return this.f5128b.g[(int) j];
    }

    @Override // com.google.android.exoplayer2.source.dash.d
    public long b(long j, long j2) {
        return this.f5128b.c(j + this.f5129c);
    }
}
