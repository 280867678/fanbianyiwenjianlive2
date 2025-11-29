package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;

/* renamed from: com.google.android.exoplayer2.upstream.cache.a */
/* loaded from: classes.dex */
public final class CacheDataSinkFactory implements DataSink.AbstractC2847a {

    /* renamed from: a */
    private final Cache f20144a;

    /* renamed from: b */
    private final long f20145b;

    /* renamed from: c */
    private final int f20146c;

    public CacheDataSinkFactory(Cache cache, long j) {
        this(cache, j, CacheDataSink.f20103a);
    }

    public CacheDataSinkFactory(Cache cache, long j, int i) {
        this.f20144a = cache;
        this.f20145b = j;
        this.f20146c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink.AbstractC2847a
    /* renamed from: a */
    public DataSink mo23063a() {
        return new CacheDataSink(this.f20144a, this.f20145b, this.f20146c);
    }
}
