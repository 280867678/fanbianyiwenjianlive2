package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.m */
/* loaded from: classes.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor, Comparator<CacheSpan> {

    /* renamed from: a */
    private final long f18176a;

    /* renamed from: b */
    private final TreeSet<CacheSpan> f18177b = new TreeSet<>(this);

    /* renamed from: c */
    private long f18178c;

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* renamed from: a */
    public void mo20528a() {
    }

    public LeastRecentlyUsedCacheEvictor(long j) {
        this.f18176a = j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* renamed from: a */
    public void mo20525a(Cache cache, String str, long j, long j2) {
        m20530a(cache, j2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2480a
    /* renamed from: a */
    public void mo20527a(Cache cache, CacheSpan dVar) {
        this.f18177b.add(dVar);
        this.f18178c += dVar.f18129c;
        m20530a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2480a
    /* renamed from: b */
    public void mo20524b(Cache cache, CacheSpan dVar) {
        this.f18177b.remove(dVar);
        this.f18178c -= dVar.f18129c;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2480a
    /* renamed from: a */
    public void mo20526a(Cache cache, CacheSpan dVar, CacheSpan dVar2) {
        mo20524b(cache, dVar);
        mo20527a(cache, dVar2);
    }

    /* renamed from: a */
    public int compare(CacheSpan dVar, CacheSpan dVar2) {
        if (dVar.f18132f - dVar2.f18132f == 0) {
            return dVar.compareTo(dVar2);
        }
        return dVar.f18132f < dVar2.f18132f ? -1 : 1;
    }

    /* renamed from: a */
    private void m20530a(Cache cache, long j) {
        while (this.f18178c + j > this.f18176a && !this.f18177b.isEmpty()) {
            try {
                cache.mo20510b(this.f18177b.first());
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
