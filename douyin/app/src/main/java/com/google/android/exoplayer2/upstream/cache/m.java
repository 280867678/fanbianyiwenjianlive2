package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;

/* compiled from: LeastRecentlyUsedCacheEvictor.java */
/* loaded from: classes.dex */
public final class m implements c, Comparator<d> {
    private final long o0;
    private final TreeSet<d> p0 = new TreeSet<>(this);
    private long q0;

    public m(long j) {
        this.o0 = j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.c
    public void a() {
    }

    @Override // com.google.android.exoplayer2.upstream.cache.c
    public void a(Cache cache, String str, long j, long j2) {
        a(cache, j2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void b(Cache cache, d dVar) {
        this.p0.add(dVar);
        this.q0 += dVar.q0;
        a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, d dVar) {
        this.p0.remove(dVar);
        this.q0 -= dVar.q0;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, d dVar, d dVar2) {
        a(cache, dVar);
        b(cache, dVar2);
    }

    /* renamed from: a */
    public int compare(d dVar, d dVar2) {
        long j = dVar.t0;
        long j2 = dVar2.t0;
        if (j - j2 == 0) {
            return dVar.compareTo(dVar2);
        }
        return j < j2 ? -1 : 1;
    }

    private void a(Cache cache, long j) {
        while (this.q0 + j > this.o0 && !this.p0.isEmpty()) {
            try {
                cache.a(this.p0.first());
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
