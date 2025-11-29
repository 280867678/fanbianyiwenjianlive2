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
public final class CachedRegionTracker implements Cache.AbstractC2480a {

    /* renamed from: a */
    public static final int f18155a = -1;

    /* renamed from: b */
    public static final int f18156b = -2;

    /* renamed from: c */
    private static final String f18157c = "CachedRegionTracker";

    /* renamed from: d */
    private final Cache f18158d;

    /* renamed from: e */
    private final String f18159e;

    /* renamed from: f */
    private final ChunkIndex f18160f;

    /* renamed from: g */
    private final TreeSet<C2483a> f18161g = new TreeSet<>();

    /* renamed from: h */
    private final C2483a f18162h = new C2483a(0, 0);

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2480a
    /* renamed from: a */
    public void mo20526a(Cache cache, CacheSpan dVar, CacheSpan dVar2) {
    }

    public CachedRegionTracker(Cache cache, String str, ChunkIndex aVar) {
        this.f18158d = cache;
        this.f18159e = str;
        this.f18160f = aVar;
        synchronized (this) {
            Iterator<CacheSpan> descendingIterator = cache.mo20513a(str, this).descendingIterator();
            while (descendingIterator.hasNext()) {
                m20558a(descendingIterator.next());
            }
        }
    }

    /* renamed from: a */
    public void m20560a() {
        this.f18158d.mo20503b(this.f18159e, this);
    }

    /* renamed from: a */
    public synchronized int m20559a(long j) {
        this.f18162h.f18163a = j;
        C2483a floor = this.f18161g.floor(this.f18162h);
        if (!(floor == null || j > floor.f18164b || floor.f18165c == -1)) {
            int i = floor.f18165c;
            if (i == this.f18160f.f13822a - 1) {
                if (floor.f18164b == this.f18160f.f13824c[i] + this.f18160f.f13823b[i]) {
                    return -2;
                }
            }
            return (int) ((this.f18160f.f13826e[i] + ((this.f18160f.f13825d[i] * (floor.f18164b - this.f18160f.f13824c[i])) / this.f18160f.f13823b[i])) / 1000);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2480a
    /* renamed from: a */
    public synchronized void mo20527a(Cache cache, CacheSpan dVar) {
        m20558a(dVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC2480a
    /* renamed from: b */
    public synchronized void mo20524b(Cache cache, CacheSpan dVar) {
        C2483a aVar = new C2483a(dVar.f18128b, dVar.f18128b + dVar.f18129c);
        C2483a floor = this.f18161g.floor(aVar);
        if (floor == null) {
            Log.e(f18157c, "Removed a span we were not aware of");
            return;
        }
        this.f18161g.remove(floor);
        if (floor.f18163a < aVar.f18163a) {
            C2483a aVar2 = new C2483a(floor.f18163a, aVar.f18163a);
            int binarySearch = Arrays.binarySearch(this.f18160f.f13824c, aVar2.f18164b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar2.f18165c = binarySearch;
            this.f18161g.add(aVar2);
        }
        if (floor.f18164b > aVar.f18164b) {
            C2483a aVar3 = new C2483a(aVar.f18164b + 1, floor.f18164b);
            aVar3.f18165c = floor.f18165c;
            this.f18161g.add(aVar3);
        }
    }

    /* renamed from: a */
    private void m20558a(CacheSpan dVar) {
        C2483a aVar = new C2483a(dVar.f18128b, dVar.f18128b + dVar.f18129c);
        C2483a floor = this.f18161g.floor(aVar);
        C2483a ceiling = this.f18161g.ceiling(aVar);
        boolean a = m20557a(floor, aVar);
        if (m20557a(aVar, ceiling)) {
            if (a) {
                floor.f18164b = ceiling.f18164b;
                floor.f18165c = ceiling.f18165c;
            } else {
                aVar.f18164b = ceiling.f18164b;
                aVar.f18165c = ceiling.f18165c;
                this.f18161g.add(aVar);
            }
            this.f18161g.remove(ceiling);
        } else if (a) {
            floor.f18164b = aVar.f18164b;
            int i = floor.f18165c;
            while (i < this.f18160f.f13822a - 1) {
                int i2 = i + 1;
                if (this.f18160f.f13824c[i2] > floor.f18164b) {
                    break;
                }
                i = i2;
            }
            floor.f18165c = i;
        } else {
            int binarySearch = Arrays.binarySearch(this.f18160f.f13824c, aVar.f18164b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar.f18165c = binarySearch;
            this.f18161g.add(aVar);
        }
    }

    /* renamed from: a */
    private boolean m20557a(C2483a aVar, C2483a aVar2) {
        return (aVar == null || aVar2 == null || aVar.f18164b != aVar2.f18163a) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CachedRegionTracker.java */
    /* renamed from: com.google.android.exoplayer2.upstream.cache.h$a */
    /* loaded from: classes.dex */
    public static class C2483a implements Comparable<C2483a> {

        /* renamed from: a */
        public long f18163a;

        /* renamed from: b */
        public long f18164b;

        /* renamed from: c */
        public int f18165c;

        public C2483a(long j, long j2) {
            this.f18163a = j;
            this.f18164b = j2;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2483a aVar) {
            long j = this.f18163a;
            long j2 = aVar.f18163a;
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }
    }
}
