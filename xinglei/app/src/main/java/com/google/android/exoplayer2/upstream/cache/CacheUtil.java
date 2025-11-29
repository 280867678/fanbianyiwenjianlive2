package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class CacheUtil {
    public static final int DEFAULT_BUFFER_SIZE_BYTES = 131072;

    /* loaded from: classes6.dex */
    public static class CachingCounters {
        public volatile long alreadyCachedBytes;
        public volatile long contentLength = -1;
        public volatile long newlyCachedBytes;

        public long totalCachedBytes() {
            return this.alreadyCachedBytes + this.newlyCachedBytes;
        }
    }

    public static String generateKey(Uri uri) {
        return uri.toString();
    }

    public static String getKey(DataSpec dataSpec) {
        String str = dataSpec.key;
        return str != null ? str : generateKey(dataSpec.uri);
    }

    public static void getCached(DataSpec dataSpec, Cache cache, CachingCounters cachingCounters) {
        String key = getKey(dataSpec);
        long j = dataSpec.absoluteStreamPosition;
        long j2 = dataSpec.length;
        if (j2 == -1) {
            j2 = cache.getContentLength(key);
        }
        cachingCounters.contentLength = j2;
        cachingCounters.alreadyCachedBytes = 0L;
        cachingCounters.newlyCachedBytes = 0L;
        long j3 = j;
        long j4 = j2;
        while (j4 != 0) {
            long cachedLength = cache.getCachedLength(key, j3, j4 != -1 ? j4 : Long.MAX_VALUE);
            if (cachedLength > 0) {
                cachingCounters.alreadyCachedBytes += cachedLength;
            } else {
                cachedLength = -cachedLength;
                if (cachedLength == Long.MAX_VALUE) {
                    return;
                }
            }
            j3 += cachedLength;
            if (j4 == -1) {
                cachedLength = 0;
            }
            j4 -= cachedLength;
        }
    }

    public static void cache(DataSpec dataSpec, Cache cache, DataSource dataSource, @Nullable CachingCounters cachingCounters, @Nullable AtomicBoolean atomicBoolean) throws IOException, InterruptedException {
        cache(dataSpec, cache, new CacheDataSource(cache, dataSource), new byte[131072], null, 0, cachingCounters, atomicBoolean, false);
    }

    public static void cache(DataSpec dataSpec, Cache cache, CacheDataSource cacheDataSource, byte[] bArr, PriorityTaskManager priorityTaskManager, int i, @Nullable CachingCounters cachingCounters, @Nullable AtomicBoolean atomicBoolean, boolean z) throws IOException, InterruptedException {
        CachingCounters cachingCounters2 = cachingCounters;
        Assertions.checkNotNull(cacheDataSource);
        Assertions.checkNotNull(bArr);
        if (cachingCounters2 != null) {
            getCached(dataSpec, cache, cachingCounters2);
        } else {
            cachingCounters2 = new CachingCounters();
        }
        String key = getKey(dataSpec);
        long j = dataSpec.absoluteStreamPosition;
        long j2 = dataSpec.length;
        if (j2 == -1) {
            j2 = cache.getContentLength(key);
        }
        long j3 = j;
        while (j2 != 0) {
            if (atomicBoolean == null || !atomicBoolean.get()) {
                long cachedLength = cache.getCachedLength(key, j3, j2 != -1 ? j2 : Long.MAX_VALUE);
                if (cachedLength <= 0) {
                    long j4 = -cachedLength;
                    if (readAndDiscard(dataSpec, j3, j4, cacheDataSource, bArr, priorityTaskManager, i, cachingCounters2) >= j4) {
                        cachedLength = j4;
                    } else if (z && j2 != -1) {
                        throw new EOFException();
                    } else {
                        return;
                    }
                }
                j3 += cachedLength;
                if (j2 == -1) {
                    cachedLength = 0;
                }
                j2 -= cachedLength;
            } else {
                throw new InterruptedException();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long readAndDiscard(com.google.android.exoplayer2.upstream.DataSpec r16, long r17, long r19, com.google.android.exoplayer2.upstream.DataSource r21, byte[] r22, com.google.android.exoplayer2.util.PriorityTaskManager r23, int r24, com.google.android.exoplayer2.upstream.cache.CacheUtil.CachingCounters r25) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r0 = r22
            r2 = r25
            r3 = r16
        L_0x0008:
            if (r23 == 0) goto L_0x000d
            r23.proceed(r24)
        L_0x000d:
            boolean r4 = java.lang.Thread.interrupted()     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            if (r4 != 0) goto L_0x0087
            com.google.android.exoplayer2.upstream.DataSpec r4 = new com.google.android.exoplayer2.upstream.DataSpec     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            android.net.Uri r6 = r3.uri     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            byte[] r7 = r3.postBody     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r8 = r3.position     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r8 = r8 + r17
            long r10 = r3.absoluteStreamPosition     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r10 = r8 - r10
            r12 = -1
            java.lang.String r14 = r3.key     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            int r5 = r3.flags     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            r15 = r5 | 2
            r5 = r4
            r8 = r17
            r5.<init>(r6, r7, r8, r10, r12, r14, r15)     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r5 = r1.open(r4)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r2.contentLength     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r9 = -1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0044
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x0044
            long r7 = r4.absoluteStreamPosition     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r7 + r5
            r2.contentLength = r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
        L_0x0044:
            r5 = 0
        L_0x0046:
            int r3 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r3 == 0) goto L_0x0081
            boolean r3 = java.lang.Thread.interrupted()     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            if (r3 != 0) goto L_0x007b
            r3 = 0
            int r7 = (r19 > r9 ? 1 : (r19 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x005f
            int r7 = r0.length     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = (long) r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r11 = r19 - r5
            long r7 = java.lang.Math.min(r7, r11)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            int r8 = (int) r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0060
        L_0x005f:
            int r8 = r0.length     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
        L_0x0060:
            int r3 = r1.read(r0, r3, r8)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r7 = -1
            if (r3 != r7) goto L_0x0073
            long r7 = r2.contentLength     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0081
            long r7 = r4.absoluteStreamPosition     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r7 + r5
            r2.contentLength = r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0081
        L_0x0073:
            long r7 = (long) r3     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r5 = r5 + r7
            long r11 = r2.newlyCachedBytes     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r11 = r11 + r7
            r2.newlyCachedBytes = r11     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0046
        L_0x007b:
            java.lang.InterruptedException r3 = new java.lang.InterruptedException     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r3.<init>()     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            throw r3     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
        L_0x0081:
            com.google.android.exoplayer2.util.Util.closeQuietly(r21)
            return r5
        L_0x0085:
            r3 = r4
            goto L_0x0092
        L_0x0087:
            java.lang.InterruptedException r4 = new java.lang.InterruptedException     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            r4.<init>()     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            throw r4     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
        L_0x008d:
            r0 = move-exception
            com.google.android.exoplayer2.util.Util.closeQuietly(r21)
            throw r0
        L_0x0092:
            com.google.android.exoplayer2.util.Util.closeQuietly(r21)
            goto L_0x0008
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheUtil.readAndDiscard(com.google.android.exoplayer2.upstream.DataSpec, long, long, com.google.android.exoplayer2.upstream.DataSource, byte[], com.google.android.exoplayer2.util.PriorityTaskManager, int, com.google.android.exoplayer2.upstream.cache.CacheUtil$CachingCounters):long");
    }

    public static void remove(Cache cache, String str) {
        for (CacheSpan cacheSpan : cache.getCachedSpans(str)) {
            try {
                cache.removeSpan(cacheSpan);
            } catch (Cache.CacheException unused) {
            }
        }
    }

    private CacheUtil() {
    }
}
