package p067e.p170j.p171a.p172a.p217v0.p218b0;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;

/* renamed from: e.j.a.a.v0.b0.o */
/* loaded from: classes.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor, Comparator<CacheSpan> {

    /* renamed from: b */
    public final long f16264b;

    /* renamed from: c */
    public final TreeSet<CacheSpan> f16265c = new TreeSet<>(this);

    /* renamed from: d */
    public long f16266d;

    public LeastRecentlyUsedCacheEvictor(long j) {
        this.f16264b = j;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.p218b0.CacheEvictor
    /* renamed from: a */
    public void mo6512a() {
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.p218b0.CacheEvictor
    /* renamed from: a */
    public void mo6508a(Cache cache, String str, long j, long j2) {
        m6511a(cache, j2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC1516a
    /* renamed from: b */
    public void mo6506b(Cache cache, CacheSpan gVar) {
        this.f16265c.add(gVar);
        this.f16266d += gVar.f16240d;
        m6511a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC1516a
    /* renamed from: a */
    public void mo6510a(Cache cache, CacheSpan gVar) {
        this.f16265c.remove(gVar);
        this.f16266d -= gVar.f16240d;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC1516a
    /* renamed from: a */
    public void mo6509a(Cache cache, CacheSpan gVar, CacheSpan gVar2) {
        mo6510a(cache, gVar);
        mo6506b(cache, gVar2);
    }

    /* renamed from: a */
    public int compare(CacheSpan gVar, CacheSpan gVar2) {
        long j = gVar.f16243g;
        long j2 = gVar2.f16243g;
        if (j - j2 == 0) {
            return gVar.compareTo(gVar2);
        }
        return j < j2 ? -1 : 1;
    }

    /* renamed from: a */
    public final void m6511a(Cache cache, long j) {
        while (this.f16266d + j > this.f16264b && !this.f16265c.isEmpty()) {
            try {
                cache.mo6504a(this.f16265c.first());
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
