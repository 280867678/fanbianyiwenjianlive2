package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class CachedRegionTracker implements Cache.Listener {

    /* renamed from: a */
    public final ChunkIndex f19391a;

    /* renamed from: b */
    public final TreeSet<Region> f19392b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Region implements Comparable<Region> {

        /* renamed from: a */
        public long f19393a;

        /* renamed from: b */
        public long f19394b;

        /* renamed from: c */
        public int f19395c;

        public Region(long j, long j2) {
            this.f19393a = j;
            this.f19394b = j2;
        }

        /* renamed from: a */
        public int compareTo(Region region) {
            return Util.m25303b(this.f19393a, region.f19393a);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* renamed from: a */
    public synchronized void mo25771a(Cache cache, CacheSpan cacheSpan) {
        m25794a(cacheSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* renamed from: a */
    public void mo25770a(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* renamed from: b */
    public synchronized void mo25767b(Cache cache, CacheSpan cacheSpan) {
        Region region = new Region(cacheSpan.f19351b, cacheSpan.f19351b + cacheSpan.f19352c);
        Region floor = this.f19392b.floor(region);
        if (floor == null) {
            Log.m25596b("CachedRegionTracker", "Removed a span we were not aware of");
            return;
        }
        this.f19392b.remove(floor);
        if (floor.f19393a < region.f19393a) {
            Region region2 = new Region(floor.f19393a, region.f19393a);
            int binarySearch = Arrays.binarySearch(this.f19391a.f15028c, region2.f19394b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            region2.f19395c = binarySearch;
            this.f19392b.add(region2);
        }
        if (floor.f19394b > region.f19394b) {
            Region region3 = new Region(region.f19394b + 1, floor.f19394b);
            region3.f19395c = floor.f19395c;
            this.f19392b.add(region3);
        }
    }

    /* renamed from: a */
    public final void m25794a(CacheSpan cacheSpan) {
        long j = cacheSpan.f19351b;
        Region region = new Region(j, cacheSpan.f19352c + j);
        Region floor = this.f19392b.floor(region);
        Region ceiling = this.f19392b.ceiling(region);
        boolean a = m25793a(floor, region);
        if (m25793a(region, ceiling)) {
            if (a) {
                floor.f19394b = ceiling.f19394b;
                floor.f19395c = ceiling.f19395c;
            } else {
                region.f19394b = ceiling.f19394b;
                region.f19395c = ceiling.f19395c;
                this.f19392b.add(region);
            }
            this.f19392b.remove(ceiling);
        } else if (a) {
            floor.f19394b = region.f19394b;
            int i = floor.f19395c;
            while (true) {
                ChunkIndex chunkIndex = this.f19391a;
                if (i >= chunkIndex.f15026a - 1) {
                    break;
                }
                int i2 = i + 1;
                if (chunkIndex.f15028c[i2] > floor.f19394b) {
                    break;
                }
                i = i2;
            }
            floor.f19395c = i;
        } else {
            int binarySearch = Arrays.binarySearch(this.f19391a.f15028c, region.f19394b);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            region.f19395c = binarySearch;
            this.f19392b.add(region);
        }
    }

    /* renamed from: a */
    public final boolean m25793a(@Nullable Region region, @Nullable Region region2) {
        return (region == null || region2 == null || region.f19394b != region2.f19393a) ? false : true;
    }
}
