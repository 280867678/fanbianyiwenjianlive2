package p067e.p170j.p171a.p172a.p217v0.p218b0;

import com.google.android.exoplayer2.upstream.cache.Cache;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSink;
import p067e.p170j.p171a.p172a.p217v0.FileDataSourceFactory;
import p067e.p170j.p171a.p172a.p217v0.p218b0.CacheDataSource;

/* renamed from: e.j.a.a.v0.b0.d */
/* loaded from: classes.dex */
public final class CacheDataSourceFactory implements AbstractC4625j.AbstractC4626a {

    /* renamed from: a */
    public final Cache f16232a;

    /* renamed from: b */
    public final AbstractC4625j.AbstractC4626a f16233b;

    /* renamed from: c */
    public final AbstractC4625j.AbstractC4626a f16234c;

    /* renamed from: d */
    public final DataSink.AbstractC4624a f16235d;

    /* renamed from: e */
    public final int f16236e;

    /* renamed from: f */
    public final CacheDataSource.AbstractC4620a f16237f;

    public CacheDataSourceFactory(Cache cache, AbstractC4625j.AbstractC4626a aVar, int i) {
        this(cache, aVar, i, 2097152L);
    }

    public CacheDataSourceFactory(Cache cache, AbstractC4625j.AbstractC4626a aVar, int i, long j) {
        this(cache, aVar, new FileDataSourceFactory(), new CacheDataSinkFactory(cache, j), i, null);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j.AbstractC4626a
    /* renamed from: a */
    public CacheDataSource mo6417a() {
        Cache cache = this.f16232a;
        AbstractC4625j a = this.f16233b.mo6417a();
        AbstractC4625j a2 = this.f16234c.mo6417a();
        DataSink.AbstractC4624a aVar = this.f16235d;
        return new CacheDataSource(cache, a, a2, aVar != null ? aVar.mo6466a() : null, this.f16236e, this.f16237f);
    }

    public CacheDataSourceFactory(Cache cache, AbstractC4625j.AbstractC4626a aVar, AbstractC4625j.AbstractC4626a aVar2, DataSink.AbstractC4624a aVar3, int i, CacheDataSource.AbstractC4620a aVar4) {
        this.f16232a = cache;
        this.f16233b = aVar;
        this.f16234c = aVar2;
        this.f16235d = aVar3;
        this.f16236e = i;
        this.f16237f = aVar4;
    }
}
