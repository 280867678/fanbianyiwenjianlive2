package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.FileDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;

/* renamed from: com.google.android.exoplayer2.upstream.cache.b */
/* loaded from: classes.dex */
public final class CacheDataSourceFactory implements DataSource.AbstractC2848a {

    /* renamed from: a */
    private final Cache f20147a;

    /* renamed from: b */
    private final DataSource.AbstractC2848a f20148b;

    /* renamed from: c */
    private final DataSource.AbstractC2848a f20149c;

    /* renamed from: d */
    private final DataSink.AbstractC2847a f20150d;

    /* renamed from: e */
    private final int f20151e;

    /* renamed from: f */
    private final CacheDataSource.AbstractC2843a f20152f;

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2848a aVar) {
        this(cache, aVar, 0);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2848a aVar, int i) {
        this(cache, aVar, i, 2097152L);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2848a aVar, int i, long j) {
        this(cache, aVar, new FileDataSourceFactory(), new CacheDataSinkFactory(cache, j), i, null);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2848a aVar, DataSource.AbstractC2848a aVar2, DataSink.AbstractC2847a aVar3, int i, CacheDataSource.AbstractC2843a aVar4) {
        this.f20147a = cache;
        this.f20148b = aVar;
        this.f20149c = aVar2;
        this.f20150d = aVar3;
        this.f20151e = i;
        this.f20152f = aVar4;
    }

    /* renamed from: b */
    public CacheDataSource mo23015a() {
        Cache cache = this.f20147a;
        DataSource a = this.f20148b.mo23015a();
        DataSource a2 = this.f20149c.mo23015a();
        DataSink.AbstractC2847a aVar = this.f20150d;
        return new CacheDataSource(cache, a, a2, aVar != null ? aVar.mo23063a() : null, this.f20151e, this.f20152f);
    }
}
