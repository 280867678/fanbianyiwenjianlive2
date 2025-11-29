package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;

/* renamed from: com.google.android.exoplayer2.upstream.cache.a */
/* loaded from: classes.dex */
public final class CacheDataSinkFactory implements DataSink.AbstractC2485a {

    /* renamed from: a */
    private final Cache f18118a;

    /* renamed from: b */
    private final long f18119b;

    /* renamed from: c */
    private final int f18120c;

    public CacheDataSinkFactory(Cache cache, long j) {
        this(cache, j, CacheDataSink.f18077a);
    }

    public CacheDataSinkFactory(Cache cache, long j, int i) {
        this.f18118a = cache;
        this.f18119b = j;
        this.f18120c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink.AbstractC2485a
    /* renamed from: a */
    public DataSink mo20478a() {
        return new CacheDataSink(this.f18118a, this.f18119b, this.f18120c);
    }
}
