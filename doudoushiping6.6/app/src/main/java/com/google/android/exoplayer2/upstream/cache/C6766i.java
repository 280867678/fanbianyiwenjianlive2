package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.AbstractC0208af;
import android.util.Log;
import com.google.android.exoplayer2.extractor.C6088a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.cache.i */
/* loaded from: classes4.dex */
public final class C6766i implements Cache.AbstractC6753a {

    /* renamed from: a */
    public static final int f22295a = -1;

    /* renamed from: b */
    public static final int f22296b = -2;

    /* renamed from: c */
    private static final String f22297c = "CachedRegionTracker";

    /* renamed from: d */
    private final Cache f22298d;

    /* renamed from: e */
    private final String f22299e;

    /* renamed from: f */
    private final C6088a f22300f;

    /* renamed from: g */
    private final TreeSet<C6767a> f22301g = new TreeSet<>();

    /* renamed from: h */
    private final C6767a f22302h = new C6767a(0, 0);

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC6753a
    /* renamed from: a */
    public void mo47957a(Cache cache, C6761e eVar, C6761e eVar2) {
    }

    public C6766i(Cache cache, String str, C6088a aVar) {
        this.f22298d = cache;
        this.f22299e = str;
        this.f22300f = aVar;
        synchronized (this) {
            Iterator<C6761e> descendingIterator = cache.mo47944a(str, this).descendingIterator();
            while (descendingIterator.hasNext()) {
                m47989a(descendingIterator.next());
            }
        }
    }

    /* renamed from: a */
    public void m47991a() {
        this.f22298d.mo47934b(this.f22299e, this);
    }

    /* renamed from: a */
    public synchronized int m47990a(long j) {
        this.f22302h.f22303a = j;
        C6767a floor = this.f22301g.floor(this.f22302h);
        if (!(floor == null || j > floor.f22304b || floor.f22305c == -1)) {
            int i = floor.f22305c;
            if (i == this.f22300f.f17966a - 1) {
                if (floor.f22304b == this.f22300f.f17968c[i] + this.f22300f.f17967b[i]) {
                    return -2;
                }
            }
            return (int) ((this.f22300f.f17970e[i] + ((this.f22300f.f17969d[i] * (floor.f22304b - this.f22300f.f17968c[i])) / this.f22300f.f17967b[i])) / 1000);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC6753a
    /* renamed from: a */
    public synchronized void mo47958a(Cache cache, C6761e eVar) {
        m47989a(eVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.AbstractC6753a
    /* renamed from: b */
    public synchronized void mo47955b(Cache cache, C6761e eVar) {
        C6767a aVar = new C6767a(eVar.f22268b, eVar.f22268b + eVar.f22269c);
        C6767a floor = this.f22301g.floor(aVar);
        if (floor == null) {
            Log.e(f22297c, "Removed a span we were not aware of");
            return;
        }
        this.f22301g.remove(floor);
        if (floor.f22303a < aVar.f22303a) {
            C6767a aVar2 = new C6767a(floor.f22303a, aVar.f22303a);
            int binarySearch = Arrays.binarySearch(this.f22300f.f17968c, aVar2.f22304b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar2.f22305c = binarySearch;
            this.f22301g.add(aVar2);
        }
        if (floor.f22304b > aVar.f22304b) {
            C6767a aVar3 = new C6767a(aVar.f22304b + 1, floor.f22304b);
            aVar3.f22305c = floor.f22305c;
            this.f22301g.add(aVar3);
        }
    }

    /* renamed from: a */
    private void m47989a(C6761e eVar) {
        C6767a aVar = new C6767a(eVar.f22268b, eVar.f22268b + eVar.f22269c);
        C6767a floor = this.f22301g.floor(aVar);
        C6767a ceiling = this.f22301g.ceiling(aVar);
        boolean a = m47988a(floor, aVar);
        if (m47988a(aVar, ceiling)) {
            if (a) {
                floor.f22304b = ceiling.f22304b;
                floor.f22305c = ceiling.f22305c;
            } else {
                aVar.f22304b = ceiling.f22304b;
                aVar.f22305c = ceiling.f22305c;
                this.f22301g.add(aVar);
            }
            this.f22301g.remove(ceiling);
        } else if (a) {
            floor.f22304b = aVar.f22304b;
            int i = floor.f22305c;
            while (i < this.f22300f.f17966a - 1) {
                int i2 = i + 1;
                if (this.f22300f.f17968c[i2] > floor.f22304b) {
                    break;
                }
                i = i2;
            }
            floor.f22305c = i;
        } else {
            int binarySearch = Arrays.binarySearch(this.f22300f.f17968c, aVar.f22304b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar.f22305c = binarySearch;
            this.f22301g.add(aVar);
        }
    }

    /* renamed from: a */
    private boolean m47988a(C6767a aVar, C6767a aVar2) {
        return (aVar == null || aVar2 == null || aVar.f22304b != aVar2.f22303a) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.cache.i$a */
    /* loaded from: classes4.dex */
    public static class C6767a implements Comparable<C6767a> {

        /* renamed from: a */
        public long f22303a;

        /* renamed from: b */
        public long f22304b;

        /* renamed from: c */
        public int f22305c;

        public C6767a(long j, long j2) {
            this.f22303a = j;
            this.f22304b = j2;
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C6767a aVar) {
            long j = this.f22303a;
            long j2 = aVar.f22303a;
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }
    }
}
