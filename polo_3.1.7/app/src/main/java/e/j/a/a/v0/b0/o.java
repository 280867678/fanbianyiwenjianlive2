package e.j.a.a.v0.b0;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;

/* compiled from: LeastRecentlyUsedCacheEvictor.java */
/* loaded from: classes.dex */
public final class o implements e, Comparator<g> {

    /* renamed from: b  reason: collision with root package name */
    public final long f10720b;

    /* renamed from: c  reason: collision with root package name */
    public final TreeSet<g> f10721c = new TreeSet<>(this);

    /* renamed from: d  reason: collision with root package name */
    public long f10722d;

    public o(long j) {
        this.f10720b = j;
    }

    @Override // e.j.a.a.v0.b0.e
    public void a() {
    }

    @Override // e.j.a.a.v0.b0.e
    public void a(Cache cache, String str, long j, long j2) {
        a(cache, j2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void b(Cache cache, g gVar) {
        this.f10721c.add(gVar);
        this.f10722d += gVar.f10696d;
        a(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, g gVar) {
        this.f10721c.remove(gVar);
        this.f10722d -= gVar.f10696d;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, g gVar, g gVar2) {
        a(cache, gVar);
        b(cache, gVar2);
    }

    /* renamed from: a */
    public int compare(g gVar, g gVar2) {
        long j = gVar.f10699g;
        long j2 = gVar2.f10699g;
        if (j - j2 == 0) {
            return gVar.compareTo(gVar2);
        }
        return j < j2 ? -1 : 1;
    }

    public final void a(Cache cache, long j) {
        while (this.f10722d + j > this.f10720b && !this.f10721c.isEmpty()) {
            try {
                cache.a(this.f10721c.first());
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
