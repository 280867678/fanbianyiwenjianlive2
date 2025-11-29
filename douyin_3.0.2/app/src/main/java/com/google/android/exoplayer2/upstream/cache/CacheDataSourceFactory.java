package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.FileDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;

/* renamed from: com.google.android.exoplayer2.upstream.cache.b */
/* loaded from: classes.dex */
public final class CacheDataSourceFactory implements DataSource.AbstractC2486a {

    /* renamed from: a */
    private final Cache f18121a;

    /* renamed from: b */
    private final DataSource.AbstractC2486a f18122b;

    /* renamed from: c */
    private final DataSource.AbstractC2486a f18123c;

    /* renamed from: d */
    private final DataSink.AbstractC2485a f18124d;

    /* renamed from: e */
    private final int f18125e;

    /* renamed from: f */
    private final CacheDataSource.AbstractC2481a f18126f;

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2486a aVar) {
        this(cache, aVar, 0);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2486a aVar, int i) {
        this(cache, aVar, i, 2097152L);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2486a aVar, int i, long j) {
        this(cache, aVar, new FileDataSourceFactory(), new CacheDataSinkFactory(cache, j), i, null);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.AbstractC2486a aVar, DataSource.AbstractC2486a aVar2, DataSink.AbstractC2485a aVar3, int i, CacheDataSource.AbstractC2481a aVar4) {
        this.f18121a = cache;
        this.f18122b = aVar;
        this.f18123c = aVar2;
        this.f18124d = aVar3;
        this.f18125e = i;
        this.f18126f = aVar4;
    }

    /* renamed from: b */
    public CacheDataSource mo20430a() {
        Cache cache = this.f18121a;
        DataSource a = this.f18122b.mo20430a();
        DataSource a2 = this.f18123c.mo20430a();
        DataSink.AbstractC2485a aVar = this.f18124d;
        return new CacheDataSource(cache, a, a2, aVar != null ? aVar.mo20478a() : null, this.f18125e, this.f18126f);
    }
}
