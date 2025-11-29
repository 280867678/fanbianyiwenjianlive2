package com.google.android.exoplayer2.upstream.cache;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.h */
/* loaded from: classes.dex */
public final class CachedRegionTracker implements Cache.AbstractC2842a {

    /* renamed from: a */
    public static final int f20181a = -1;

    /* renamed from: b */
    public static final int f20182b = -2;

    /* renamed from: c */
    private static final String f20183c = "CachedRegionTracker";

    /* renamed from: d */
    private final Cache f20184d;

    /* renamed from: e */
    private final String f20185e;

    /* renamed from: f */
    private final ChunkIndex f20186f;

    /* renamed from: g */
    private final TreeSet<C2845a> f20187g = new TreeSet<>();

    /* renamed from: h */
    private final C2845a f20188h = new C2845a(0, 0);

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2842a
    /* renamed from: a */
    public void mo23111a(Cache cache, CacheSpan dVar, CacheSpan dVar2) {
    }

    public CachedRegionTracker(Cache cache, String str, ChunkIndex aVar) {
        this.f20184d = cache;
        this.f20185e = str;
        this.f20186f = aVar;
        synchronized (this) {
            Iterator<CacheSpan> descendingIterator = cache.mo23098a(str, this).descendingIterator();
            while (descendingIterator.hasNext()) {
                m23143a(descendingIterator.next());
            }
        }
    }

    /* renamed from: a */
    public void m23145a() {
        this.f20184d.mo23088b(this.f20185e, this);
    }

    /* renamed from: a */
    public synchronized int m23144a(long j) {
        this.f20188h.f20189a = j;
        C2845a floor = this.f20187g.floor(this.f20188h);
        if (!(floor == null || j > floor.f20190b || floor.f20191c == -1)) {
            int i = floor.f20191c;
            if (i == this.f20186f.f15848a - 1) {
                if (floor.f20190b == this.f20186f.f15850c[i] + this.f20186f.f15849b[i]) {
                    return -2;
                }
            }
            return (int) ((this.f20186f.f15852e[i] + ((this.f20186f.f15851d[i] * (floor.f20190b - this.f20186f.f15850c[i])) / this.f20186f.f15849b[i])) / 1000);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2842a
    /* renamed from: a */
    public synchronized void mo23112a(Cache cache, CacheSpan dVar) {
        m23143a(dVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2842a
    /* renamed from: b */
    public synchronized void mo23109b(Cache cache, CacheSpan dVar) {
        C2845a aVar = new C2845a(dVar.f20154b, dVar.f20154b + dVar.f20155c);
        C2845a floor = this.f20187g.floor(aVar);
        if (floor == null) {
            Log.e(f20183c, "Removed a span we were not aware of");
            return;
        }
        this.f20187g.remove(floor);
        if (floor.f20189a < aVar.f20189a) {
            C2845a aVar2 = new C2845a(floor.f20189a, aVar.f20189a);
            int binarySearch = Arrays.binarySearch(this.f20186f.f15850c, aVar2.f20190b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar2.f20191c = binarySearch;
            this.f20187g.add(aVar2);
        }
        if (floor.f20190b > aVar.f20190b) {
            C2845a aVar3 = new C2845a(aVar.f20190b + 1, floor.f20190b);
            aVar3.f20191c = floor.f20191c;
            this.f20187g.add(aVar3);
        }
    }

    /* renamed from: a */
    private void m23143a(CacheSpan dVar) {
        C2845a aVar = new C2845a(dVar.f20154b, dVar.f20154b + dVar.f20155c);
        C2845a floor = this.f20187g.floor(aVar);
        C2845a ceiling = this.f20187g.ceiling(aVar);
        boolean a = m23142a(floor, aVar);
        if (m23142a(aVar, ceiling)) {
            if (a) {
                floor.f20190b = ceiling.f20190b;
                floor.f20191c = ceiling.f20191c;
            } else {
                aVar.f20190b = ceiling.f20190b;
                aVar.f20191c = ceiling.f20191c;
                this.f20187g.add(aVar);
            }
            this.f20187g.remove(ceiling);
        } else if (a) {
            floor.f20190b = aVar.f20190b;
            int i = floor.f20191c;
            while (i < this.f20186f.f15848a - 1) {
                int i2 = i + 1;
                if (this.f20186f.f15850c[i2] > floor.f20190b) {
                    break;
                }
                i = i2;
            }
            floor.f20191c = i;
        } else {
            int binarySearch = Arrays.binarySearch(this.f20186f.f15850c, aVar.f20190b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar.f20191c = binarySearch;
            this.f20187g.add(aVar);
        }
    }

    /* renamed from: a */
    private boolean m23142a(C2845a aVar, C2845a aVar2) {
        return (aVar == null || aVar2 == null || aVar.f20190b != aVar2.f20189a) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CachedRegionTracker.java */
    /* renamed from: com.google.android.exoplayer2.upstream.cache.h$a */
    /* loaded from: classes.dex */
    public static class C2845a implements Comparable<C2845a> {

        /* renamed from: a */
        public long f20189a;

        /* renamed from: b */
        public long f20190b;

        /* renamed from: c */
        public int f20191c;

        public C2845a(long j, long j2) {
            this.f20189a = j;
            this.f20190b = j2;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2845a aVar) {
            long j = this.f20189a;
            long j2 = aVar.f20189a;
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }
    }
}
