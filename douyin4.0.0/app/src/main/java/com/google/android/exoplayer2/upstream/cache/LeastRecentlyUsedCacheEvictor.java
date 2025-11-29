package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.m */
/* loaded from: classes.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor, Comparator<CacheSpan> {

    /* renamed from: a */
    private final long f20202a;

    /* renamed from: b */
    private final TreeSet<CacheSpan> f20203b = new TreeSet<>(this);

    /* renamed from: c */
    private long f20204c;

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* renamed from: a */
    public void mo23113a() {
    }

    public LeastRecentlyUsedCacheEvictor(long j) {
        this.f20202a = j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* renamed from: a */
    public void mo23110a(Cache cache, String str, long j, long j2) {
        m23115a(cache, j2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2842a
    /* renamed from: a */
    public void mo23112a(Cache cache, CacheSpan dVar) {
        this.f20203b.add(dVar);
        this.f20204c += dVar.f20155c;
        m23115a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2842a
    /* renamed from: b */
    public void mo23109b(Cache cache, CacheSpan dVar) {
        this.f20203b.remove(dVar);
        this.f20204c -= dVar.f20155c;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2842a
    /* renamed from: a */
    public void mo23111a(Cache cache, CacheSpan dVar, CacheSpan dVar2) {
        mo23109b(cache, dVar);
        mo23112a(cache, dVar2);
    }

    /* renamed from: a */
    public int compare(CacheSpan dVar, CacheSpan dVar2) {
        if (dVar.f20158f - dVar2.f20158f == 0) {
            return dVar.compareTo(dVar2);
        }
        return dVar.f20158f < dVar2.f20158f ? -1 : 1;
    }

    /* renamed from: a */
    private void m23115a(Cache cache, long j) {
        while (this.f20204c + j > this.f20202a && !this.f20203b.isEmpty()) {
            try {
                cache.mo23095b(this.f20203b.first());
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
