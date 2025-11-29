package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.n */
/* loaded from: classes4.dex */
public final class C6772n implements AbstractC6760d, Comparator<C6761e> {

    /* renamed from: a */
    private final long f22316a;

    /* renamed from: b */
    private final TreeSet<C6761e> f22317b = new TreeSet<>(this);

    /* renamed from: c */
    private long f22318c;

    @Override // com.google.android.exoplayer2.upstream.cache.AbstractC6760d
    /* renamed from: a */
    public void mo47959a() {
    }

    public C6772n(long j) {
        this.f22316a = j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.AbstractC6760d
    /* renamed from: a */
    public void mo47956a(Cache cache, String str, long j, long j2) {
        m47961a(cache, j2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC6753a
    /* renamed from: a */
    public void mo47958a(Cache cache, C6761e eVar) {
        this.f22317b.add(eVar);
        this.f22318c += eVar.f22269c;
        m47961a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC6753a
    /* renamed from: b */
    public void mo47955b(Cache cache, C6761e eVar) {
        this.f22317b.remove(eVar);
        this.f22318c -= eVar.f22269c;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC6753a
    /* renamed from: a */
    public void mo47957a(Cache cache, C6761e eVar, C6761e eVar2) {
        mo47955b(cache, eVar);
        mo47958a(cache, eVar2);
    }

    /* renamed from: a */
    public int compare(C6761e eVar, C6761e eVar2) {
        if (eVar.f22272f - eVar2.f22272f == 0) {
            return eVar.compareTo(eVar2);
        }
        return eVar.f22272f < eVar2.f22272f ? -1 : 1;
    }

    /* renamed from: a */
    private void m47961a(Cache cache, long j) {
        while (this.f22318c + j > this.f22316a && !this.f22317b.isEmpty()) {
            try {
                cache.mo47941b(this.f22317b.first());
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
