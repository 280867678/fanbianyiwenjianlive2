package com.google.android.exoplayer2.upstream.cache;

import java.util.TreeSet;
import p013c.p017b.p018a.p019a.p054o.p055a.C1000b;

/* loaded from: classes.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {

    /* renamed from: a */
    public final long f19401a;

    /* renamed from: b */
    public final TreeSet<CacheSpan> f19402b = new TreeSet<>(C1000b.f6925a);

    /* renamed from: c */
    public long f19403c;

    public LeastRecentlyUsedCacheEvictor(long j) {
        this.f19401a = j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* renamed from: a */
    public void mo25769a(Cache cache, String str, long j, long j2) {
        if (j2 != -1) {
            m25774a(cache, j2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* renamed from: a */
    public boolean mo25772a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* renamed from: b */
    public void mo25768b() {
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* renamed from: b */
    public void mo25767b(Cache cache, CacheSpan cacheSpan) {
        this.f19402b.remove(cacheSpan);
        this.f19403c -= cacheSpan.f19352c;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* renamed from: a */
    public void mo25771a(Cache cache, CacheSpan cacheSpan) {
        this.f19402b.add(cacheSpan);
        this.f19403c += cacheSpan.f19352c;
        m25774a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* renamed from: a */
    public void mo25770a(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        mo25767b(cache, cacheSpan);
        mo25771a(cache, cacheSpan2);
    }

    /* renamed from: a */
    public final void m25774a(Cache cache, long j) {
        while (this.f19403c + j > this.f19401a && !this.f19402b.isEmpty()) {
            cache.mo25752b(this.f19402b.first());
        }
    }

    /* renamed from: a */
    public static int m25773a(CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        long j = cacheSpan.f19355f;
        long j2 = cacheSpan2.f19355f;
        if (j - j2 == 0) {
            return cacheSpan.compareTo(cacheSpan2);
        }
        return j < j2 ? -1 : 1;
    }
}
