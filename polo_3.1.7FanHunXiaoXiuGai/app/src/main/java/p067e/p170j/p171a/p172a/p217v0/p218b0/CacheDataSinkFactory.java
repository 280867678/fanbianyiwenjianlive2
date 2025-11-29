package p067e.p170j.p171a.p172a.p217v0.p218b0;

import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import p067e.p170j.p171a.p172a.p217v0.DataSink;

/* renamed from: e.j.a.a.v0.b0.b */
/* loaded from: classes.dex */
public final class CacheDataSinkFactory implements DataSink.AbstractC4624a {

    /* renamed from: a */
    public final Cache f16206a;

    /* renamed from: b */
    public final long f16207b;

    /* renamed from: c */
    public final int f16208c;

    public CacheDataSinkFactory(Cache cache, long j) {
        this(cache, j, 20480);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DataSink.AbstractC4624a
    /* renamed from: a */
    public DataSink mo6466a() {
        return new CacheDataSink(this.f16206a, this.f16207b, this.f16208c);
    }

    public CacheDataSinkFactory(Cache cache, long j, int i) {
        this.f16206a = cache;
        this.f16207b = j;
        this.f16208c = i;
    }
}
