package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.g;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.q;

/* compiled from: CacheDataSourceFactory.java */
/* loaded from: classes.dex */
public final class b implements h.a {

    /* renamed from: a  reason: collision with root package name */
    private final Cache f5533a;

    /* renamed from: b  reason: collision with root package name */
    private final h.a f5534b;

    /* renamed from: c  reason: collision with root package name */
    private final h.a f5535c;

    /* renamed from: d  reason: collision with root package name */
    private final g.a f5536d;
    private final int e;
    private final CacheDataSource.a f;

    public b(Cache cache, h.a aVar) {
        this(cache, aVar, 0);
    }

    public b(Cache cache, h.a aVar, int i) {
        this(cache, aVar, i, 2097152L);
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    public CacheDataSource b() {
        Cache cache = this.f5533a;
        h b2 = this.f5534b.b();
        h b3 = this.f5535c.b();
        g.a aVar = this.f5536d;
        return new CacheDataSource(cache, b2, b3, aVar != null ? aVar.a() : null, this.e, this.f);
    }

    public b(Cache cache, h.a aVar, int i, long j) {
        this(cache, aVar, new q(), new a(cache, j), i, null);
    }

    public b(Cache cache, h.a aVar, h.a aVar2, g.a aVar3, int i, CacheDataSource.a aVar4) {
        this.f5533a = cache;
        this.f5534b = aVar;
        this.f5535c = aVar2;
        this.f5536d = aVar3;
        this.e = i;
        this.f = aVar4;
    }
}
