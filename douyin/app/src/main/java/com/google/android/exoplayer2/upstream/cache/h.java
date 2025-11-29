package com.google.android.exoplayer2.upstream.cache;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* compiled from: CachedRegionTracker.java */
/* loaded from: classes.dex */
public final class h implements Cache.a {
    private static final String t0 = "CachedRegionTracker";
    public static final int u0 = -1;
    public static final int v0 = -2;
    private final Cache o0;
    private final String p0;
    private final com.google.android.exoplayer2.e0.a q0;
    private final TreeSet<a> r0 = new TreeSet<>();
    private final a s0 = new a(0, 0);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CachedRegionTracker.java */
    /* loaded from: classes.dex */
    public static class a implements Comparable<a> {
        public long o0;
        public long p0;
        public int q0;

        public a(long j, long j2) {
            this.o0 = j;
            this.p0 = j2;
        }

        /* renamed from: a */
        public int compareTo(@NonNull a aVar) {
            long j = this.o0;
            long j2 = aVar.o0;
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }
    }

    public h(Cache cache, String str, com.google.android.exoplayer2.e0.a aVar) {
        this.o0 = cache;
        this.p0 = str;
        this.q0 = aVar;
        synchronized (this) {
            Iterator<d> descendingIterator = cache.a(str, this).descendingIterator();
            while (descendingIterator.hasNext()) {
                a(descendingIterator.next());
            }
        }
    }

    public synchronized int a(long j) {
        this.s0.o0 = j;
        a floor = this.r0.floor(this.s0);
        if (!(floor == null || j > floor.p0 || floor.q0 == -1)) {
            int i = floor.q0;
            if (i == this.q0.f4619d - 1) {
                if (floor.p0 == this.q0.f[i] + this.q0.e[i]) {
                    return -2;
                }
            }
            return (int) ((this.q0.h[i] + ((this.q0.g[i] * (floor.p0 - this.q0.f[i])) / this.q0.e[i])) / 1000);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, d dVar, d dVar2) {
    }

    public void b() {
        this.o0.b(this.p0, this);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public synchronized void b(Cache cache, d dVar) {
        a(dVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public synchronized void a(Cache cache, d dVar) {
        a aVar = new a(dVar.p0, dVar.p0 + dVar.q0);
        a floor = this.r0.floor(aVar);
        if (floor == null) {
            Log.e(t0, "Removed a span we were not aware of");
            return;
        }
        this.r0.remove(floor);
        if (floor.o0 < aVar.o0) {
            a aVar2 = new a(floor.o0, aVar.o0);
            int binarySearch = Arrays.binarySearch(this.q0.f, aVar2.p0);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar2.q0 = binarySearch;
            this.r0.add(aVar2);
        }
        if (floor.p0 > aVar.p0) {
            a aVar3 = new a(aVar.p0 + 1, floor.p0);
            aVar3.q0 = floor.q0;
            this.r0.add(aVar3);
        }
    }

    private void a(d dVar) {
        long j = dVar.p0;
        a aVar = new a(j, dVar.q0 + j);
        a floor = this.r0.floor(aVar);
        a ceiling = this.r0.ceiling(aVar);
        boolean a2 = a(floor, aVar);
        if (a(aVar, ceiling)) {
            if (a2) {
                floor.p0 = ceiling.p0;
                floor.q0 = ceiling.q0;
            } else {
                aVar.p0 = ceiling.p0;
                aVar.q0 = ceiling.q0;
                this.r0.add(aVar);
            }
            this.r0.remove(ceiling);
        } else if (a2) {
            floor.p0 = aVar.p0;
            int i = floor.q0;
            while (true) {
                com.google.android.exoplayer2.e0.a aVar2 = this.q0;
                if (i >= aVar2.f4619d - 1) {
                    break;
                }
                int i2 = i + 1;
                if (aVar2.f[i2] > floor.p0) {
                    break;
                }
                i = i2;
            }
            floor.q0 = i;
        } else {
            int binarySearch = Arrays.binarySearch(this.q0.f, aVar.p0);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            aVar.q0 = binarySearch;
            this.r0.add(aVar);
        }
    }

    private boolean a(a aVar, a aVar2) {
        return (aVar == null || aVar2 == null || aVar.p0 != aVar2.o0) ? false : true;
    }
}
