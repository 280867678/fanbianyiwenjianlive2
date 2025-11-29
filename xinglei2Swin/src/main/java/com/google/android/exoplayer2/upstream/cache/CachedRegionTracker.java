package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.upstream.cache.Cache.Listener;
import java.util.Arrays;
import java.util.TreeSet;

public final class CachedRegionTracker implements Listener {
    public static final int CACHED_TO_END = -2;
    public static final int NOT_CACHED = -1;
    private static final String TAG = "CachedRegionTracker";
    private final Cache cache;
    private final String cacheKey;
    private final ChunkIndex chunkIndex;
    private final CachedRegionTracker$Region lookupRegion = new CachedRegionTracker$Region(0, 0);
    private final TreeSet<CachedRegionTracker$Region> regions = new TreeSet();

    public void onSpanTouched(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    public CachedRegionTracker(Cache cache, String str, ChunkIndex chunkIndex) {
        this.cache = cache;
        this.cacheKey = str;
        this.chunkIndex = chunkIndex;
        synchronized (this) {
            cache = cache.addListener(str, this).descendingIterator();
            while (cache.hasNext() != null) {
                mergeSpan((CacheSpan) cache.next());
            }
        }
    }

    public void release() {
        this.cache.removeListener(this.cacheKey, this);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized int getRegionEndTimeMs(long r8) {
        /*
        r7 = this;
        monitor-enter(r7);
        r0 = r7.lookupRegion;	 Catch:{ all -> 0x0066 }
        r0.startOffset = r8;	 Catch:{ all -> 0x0066 }
        r0 = r7.regions;	 Catch:{ all -> 0x0066 }
        r1 = r7.lookupRegion;	 Catch:{ all -> 0x0066 }
        r0 = r0.floor(r1);	 Catch:{ all -> 0x0066 }
        r0 = (com.google.android.exoplayer2.upstream.cache.CachedRegionTracker$Region) r0;	 Catch:{ all -> 0x0066 }
        r1 = -1;
        if (r0 == 0) goto L_0x0064;
    L_0x0012:
        r2 = r0.endOffset;	 Catch:{ all -> 0x0066 }
        r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1));
        if (r4 > 0) goto L_0x0064;
    L_0x0018:
        r8 = r0.endOffsetIndex;	 Catch:{ all -> 0x0066 }
        if (r8 != r1) goto L_0x001d;
    L_0x001c:
        goto L_0x0064;
    L_0x001d:
        r8 = r0.endOffsetIndex;	 Catch:{ all -> 0x0066 }
        r9 = r7.chunkIndex;	 Catch:{ all -> 0x0066 }
        r9 = r9.length;	 Catch:{ all -> 0x0066 }
        r9 = r9 + -1;
        if (r8 != r9) goto L_0x003e;
    L_0x0027:
        r1 = r0.endOffset;	 Catch:{ all -> 0x0066 }
        r9 = r7.chunkIndex;	 Catch:{ all -> 0x0066 }
        r9 = r9.offsets;	 Catch:{ all -> 0x0066 }
        r3 = r9[r8];	 Catch:{ all -> 0x0066 }
        r9 = r7.chunkIndex;	 Catch:{ all -> 0x0066 }
        r9 = r9.sizes;	 Catch:{ all -> 0x0066 }
        r9 = r9[r8];	 Catch:{ all -> 0x0066 }
        r5 = (long) r9;
        r3 = r3 + r5;
        r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r9 != 0) goto L_0x003e;
    L_0x003b:
        r8 = -2;
        monitor-exit(r7);
        return r8;
    L_0x003e:
        r9 = r7.chunkIndex;	 Catch:{ all -> 0x0066 }
        r9 = r9.durationsUs;	 Catch:{ all -> 0x0066 }
        r1 = r9[r8];	 Catch:{ all -> 0x0066 }
        r3 = r0.endOffset;	 Catch:{ all -> 0x0066 }
        r9 = r7.chunkIndex;	 Catch:{ all -> 0x0066 }
        r9 = r9.offsets;	 Catch:{ all -> 0x0066 }
        r5 = r9[r8];	 Catch:{ all -> 0x0066 }
        r3 = r3 - r5;
        r1 = r1 * r3;
        r9 = r7.chunkIndex;	 Catch:{ all -> 0x0066 }
        r9 = r9.sizes;	 Catch:{ all -> 0x0066 }
        r9 = r9[r8];	 Catch:{ all -> 0x0066 }
        r3 = (long) r9;	 Catch:{ all -> 0x0066 }
        r1 = r1 / r3;
        r9 = r7.chunkIndex;	 Catch:{ all -> 0x0066 }
        r9 = r9.timesUs;	 Catch:{ all -> 0x0066 }
        r8 = r9[r8];	 Catch:{ all -> 0x0066 }
        r8 = r8 + r1;
        r0 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r8 = r8 / r0;
        r9 = (int) r8;
        monitor-exit(r7);
        return r9;
    L_0x0064:
        monitor-exit(r7);
        return r1;
    L_0x0066:
        r8 = move-exception;
        monitor-exit(r7);
        throw r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CachedRegionTracker.getRegionEndTimeMs(long):int");
    }

    public synchronized void onSpanAdded(Cache cache, CacheSpan cacheSpan) {
        mergeSpan(cacheSpan);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onSpanRemoved(com.google.android.exoplayer2.upstream.cache.Cache r7, com.google.android.exoplayer2.upstream.cache.CacheSpan r8) {
        /*
        r6 = this;
        monitor-enter(r6);
        r7 = new com.google.android.exoplayer2.upstream.cache.CachedRegionTracker$Region;	 Catch:{ all -> 0x006b }
        r0 = r8.position;	 Catch:{ all -> 0x006b }
        r2 = r8.position;	 Catch:{ all -> 0x006b }
        r4 = r8.length;	 Catch:{ all -> 0x006b }
        r2 = r2 + r4;
        r7.<init>(r0, r2);	 Catch:{ all -> 0x006b }
        r8 = r6.regions;	 Catch:{ all -> 0x006b }
        r8 = r8.floor(r7);	 Catch:{ all -> 0x006b }
        r8 = (com.google.android.exoplayer2.upstream.cache.CachedRegionTracker$Region) r8;	 Catch:{ all -> 0x006b }
        if (r8 != 0) goto L_0x0020;
    L_0x0017:
        r7 = "CachedRegionTracker";
        r8 = "Removed a span we were not aware of";
        android.util.Log.e(r7, r8);	 Catch:{ all -> 0x006b }
        monitor-exit(r6);
        return;
    L_0x0020:
        r0 = r6.regions;	 Catch:{ all -> 0x006b }
        r0.remove(r8);	 Catch:{ all -> 0x006b }
        r0 = r8.startOffset;	 Catch:{ all -> 0x006b }
        r2 = r7.startOffset;	 Catch:{ all -> 0x006b }
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 >= 0) goto L_0x004c;
    L_0x002d:
        r0 = new com.google.android.exoplayer2.upstream.cache.CachedRegionTracker$Region;	 Catch:{ all -> 0x006b }
        r1 = r8.startOffset;	 Catch:{ all -> 0x006b }
        r3 = r7.startOffset;	 Catch:{ all -> 0x006b }
        r0.<init>(r1, r3);	 Catch:{ all -> 0x006b }
        r1 = r6.chunkIndex;	 Catch:{ all -> 0x006b }
        r1 = r1.offsets;	 Catch:{ all -> 0x006b }
        r2 = r0.endOffset;	 Catch:{ all -> 0x006b }
        r1 = java.util.Arrays.binarySearch(r1, r2);	 Catch:{ all -> 0x006b }
        if (r1 >= 0) goto L_0x0045;
    L_0x0042:
        r1 = -r1;
        r1 = r1 + -2;
    L_0x0045:
        r0.endOffsetIndex = r1;	 Catch:{ all -> 0x006b }
        r1 = r6.regions;	 Catch:{ all -> 0x006b }
        r1.add(r0);	 Catch:{ all -> 0x006b }
    L_0x004c:
        r0 = r8.endOffset;	 Catch:{ all -> 0x006b }
        r2 = r7.endOffset;	 Catch:{ all -> 0x006b }
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 <= 0) goto L_0x0069;
    L_0x0054:
        r0 = new com.google.android.exoplayer2.upstream.cache.CachedRegionTracker$Region;	 Catch:{ all -> 0x006b }
        r1 = r7.endOffset;	 Catch:{ all -> 0x006b }
        r3 = 1;
        r1 = r1 + r3;
        r3 = r8.endOffset;	 Catch:{ all -> 0x006b }
        r0.<init>(r1, r3);	 Catch:{ all -> 0x006b }
        r7 = r8.endOffsetIndex;	 Catch:{ all -> 0x006b }
        r0.endOffsetIndex = r7;	 Catch:{ all -> 0x006b }
        r7 = r6.regions;	 Catch:{ all -> 0x006b }
        r7.add(r0);	 Catch:{ all -> 0x006b }
    L_0x0069:
        monitor-exit(r6);
        return;
    L_0x006b:
        r7 = move-exception;
        monitor-exit(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CachedRegionTracker.onSpanRemoved(com.google.android.exoplayer2.upstream.cache.Cache, com.google.android.exoplayer2.upstream.cache.CacheSpan):void");
    }

    private void mergeSpan(CacheSpan cacheSpan) {
        long j = cacheSpan.position;
        CachedRegionTracker$Region cachedRegionTracker$Region = new CachedRegionTracker$Region(j, cacheSpan.length + j);
        CachedRegionTracker$Region cachedRegionTracker$Region2 = (CachedRegionTracker$Region) this.regions.floor(cachedRegionTracker$Region);
        CachedRegionTracker$Region cachedRegionTracker$Region3 = (CachedRegionTracker$Region) this.regions.ceiling(cachedRegionTracker$Region);
        boolean regionsConnect = regionsConnect(cachedRegionTracker$Region2, cachedRegionTracker$Region);
        if (regionsConnect(cachedRegionTracker$Region, cachedRegionTracker$Region3)) {
            if (regionsConnect) {
                cachedRegionTracker$Region2.endOffset = cachedRegionTracker$Region3.endOffset;
                cachedRegionTracker$Region2.endOffsetIndex = cachedRegionTracker$Region3.endOffsetIndex;
            } else {
                cachedRegionTracker$Region.endOffset = cachedRegionTracker$Region3.endOffset;
                cachedRegionTracker$Region.endOffsetIndex = cachedRegionTracker$Region3.endOffsetIndex;
                this.regions.add(cachedRegionTracker$Region);
            }
            this.regions.remove(cachedRegionTracker$Region3);
        } else if (regionsConnect) {
            cachedRegionTracker$Region2.endOffset = cachedRegionTracker$Region.endOffset;
            int i = cachedRegionTracker$Region2.endOffsetIndex;
            while (true) {
                ChunkIndex chunkIndex = this.chunkIndex;
                if (i >= chunkIndex.length - 1) {
                    break;
                }
                int i2 = i + 1;
                if (chunkIndex.offsets[i2] > cachedRegionTracker$Region2.endOffset) {
                    break;
                }
                i = i2;
            }
            cachedRegionTracker$Region2.endOffsetIndex = i;
        } else {
            cacheSpan = Arrays.binarySearch(this.chunkIndex.offsets, cachedRegionTracker$Region.endOffset);
            if (cacheSpan < null) {
                cacheSpan = (-cacheSpan) - 2;
            }
            cachedRegionTracker$Region.endOffsetIndex = cacheSpan;
            this.regions.add(cachedRegionTracker$Region);
        }
    }

    private boolean regionsConnect(CachedRegionTracker$Region cachedRegionTracker$Region, CachedRegionTracker$Region cachedRegionTracker$Region2) {
        return (cachedRegionTracker$Region == null || cachedRegionTracker$Region2 == null || cachedRegionTracker$Region.endOffset != cachedRegionTracker$Region2.startOffset) ? null : true;
    }
}
