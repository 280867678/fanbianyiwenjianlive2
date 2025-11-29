package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C1933um;
import com.google.android.exoplayer2.util.ContentMetadata;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class CacheUtil {
    public static final int DEFAULT_BUFFER_SIZE_BYTES = 131072;
    public static final CacheKeyFactory DEFAULT_CACHE_KEY_FACTORY = C1933um.OooO00o;

    /* loaded from: classes6.dex */
    public interface ProgressListener {
        void onProgress(long j, long j2, long j3);
    }

    /* loaded from: classes6.dex */
    public static final class ProgressNotifier {
        public long bytesCached;
        public final ProgressListener listener;
        public long requestLength;

        public ProgressNotifier(ProgressListener progressListener) {
            this.listener = progressListener;
        }

        public void init(long j, long j2) {
            this.requestLength = j;
            this.bytesCached = j2;
            this.listener.onProgress(j, j2, 0L);
        }

        public void onBytesCached(long j) {
            long j2 = this.bytesCached + j;
            this.bytesCached = j2;
            this.listener.onProgress(this.requestLength, j2, j);
        }

        public void onRequestLengthResolved(long j) {
            if (this.requestLength == -1 && j != -1) {
                this.requestLength = j;
                this.listener.onProgress(j, this.bytesCached, 0L);
            }
        }
    }

    public static String buildCacheKey(DataSpec dataSpec, @Nullable CacheKeyFactory cacheKeyFactory) {
        if (cacheKeyFactory == null) {
            cacheKeyFactory = DEFAULT_CACHE_KEY_FACTORY;
        }
        return cacheKeyFactory.buildCacheKey(dataSpec);
    }

    @WorkerThread
    public static void cache(DataSpec dataSpec, Cache cache, @Nullable CacheKeyFactory cacheKeyFactory, DataSource dataSource, @Nullable ProgressListener progressListener, @Nullable AtomicBoolean atomicBoolean) throws IOException, InterruptedException {
        cache(dataSpec, cache, cacheKeyFactory, new CacheDataSource(cache, dataSource), new byte[131072], null, 0, progressListener, atomicBoolean, false);
    }

    public static String generateKey(Uri uri) {
        return uri.toString();
    }

    public static Pair<Long, Long> getCached(DataSpec dataSpec, Cache cache, @Nullable CacheKeyFactory cacheKeyFactory) {
        String buildCacheKey = buildCacheKey(dataSpec, cacheKeyFactory);
        long j = dataSpec.absoluteStreamPosition;
        long requestLength = getRequestLength(dataSpec, cache, buildCacheKey);
        long j2 = j;
        long j3 = requestLength;
        long j4 = 0;
        while (j3 != 0) {
            int i = (j3 > (-1L) ? 1 : (j3 == (-1L) ? 0 : -1));
            long cachedLength = cache.getCachedLength(buildCacheKey, j2, i != 0 ? j3 : Long.MAX_VALUE);
            if (cachedLength <= 0) {
                cachedLength = -cachedLength;
                if (cachedLength == Long.MAX_VALUE) {
                    break;
                }
            } else {
                j4 += cachedLength;
            }
            j2 += cachedLength;
            if (i == 0) {
                cachedLength = 0;
            }
            j3 -= cachedLength;
        }
        return Pair.create(Long.valueOf(requestLength), Long.valueOf(j4));
    }

    public static long getRequestLength(DataSpec dataSpec, Cache cache, String str) {
        long j = dataSpec.length;
        if (j != -1) {
            return j;
        }
        long OooO00o = ContentMetadata.OooO00o(cache.getContentMetadata(str));
        if (OooO00o == -1) {
            return -1L;
        }
        return OooO00o - dataSpec.absoluteStreamPosition;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isCausedByPositionOutOfRange(java.io.IOException r1) {
        /*
        L0:
            if (r1 == 0) goto L14
            boolean r0 = r1 instanceof com.google.android.exoplayer2.upstream.DataSourceException
            if (r0 == 0) goto Lf
            r0 = r1
            com.google.android.exoplayer2.upstream.DataSourceException r0 = (com.google.android.exoplayer2.upstream.DataSourceException) r0
            int r0 = r0.reason
            if (r0 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            java.lang.Throwable r1 = r1.getCause()
            goto L0
        L14:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheUtil.isCausedByPositionOutOfRange(java.io.IOException):boolean");
    }

    /* JADX WARN: Finally extract failed */
    public static long readAndDiscard(DataSpec dataSpec, long j, long j2, DataSource dataSource, byte[] bArr, @Nullable PriorityTaskManager priorityTaskManager, int i, @Nullable ProgressNotifier progressNotifier, boolean z, @Nullable AtomicBoolean atomicBoolean) throws IOException, InterruptedException {
        int i2;
        long j3;
        boolean z2;
        long j4 = j - dataSpec.absoluteStreamPosition;
        long j5 = -1;
        long j6 = j2 != -1 ? j4 + j2 : -1L;
        long j7 = j4;
        while (true) {
            if (priorityTaskManager != null) {
                priorityTaskManager.proceed(i);
            }
            throwExceptionIfInterruptedOrCancelled(atomicBoolean);
            int i3 = (j6 > j5 ? 1 : (j6 == j5 ? 0 : -1));
            try {
                if (i3 == 0) {
                    i2 = i3;
                    break;
                }
                i2 = i3;
                try {
                    j3 = dataSource.open(dataSpec.subrange(j7, j6 - j7));
                    z2 = true;
                    break;
                } catch (IOException e) {
                    if (!z) {
                        break;
                    }
                    try {
                        if (isCausedByPositionOutOfRange(e)) {
                            Util.closeQuietly(dataSource);
                        }
                    } catch (PriorityTaskManager.PriorityTooLowException unused) {
                        Util.closeQuietly(dataSource);
                        j5 = -1;
                    }
                    throw e;
                }
            } catch (Throwable th) {
                Util.closeQuietly(dataSource);
                throw th;
            }
        }
        j3 = j5;
        z2 = false;
        if (!z2) {
            j3 = dataSource.open(dataSpec.subrange(j7, j5));
        }
        if (!(!z || progressNotifier == null || j3 == j5)) {
            progressNotifier.onRequestLengthResolved(j3 + j7);
        }
        while (true) {
            if (j7 == j6) {
                break;
            }
            throwExceptionIfInterruptedOrCancelled(atomicBoolean);
            int read = dataSource.read(bArr, 0, i2 != 0 ? (int) Math.min(bArr.length, j6 - j7) : bArr.length);
            if (read != -1) {
                long j8 = read;
                j7 += j8;
                if (progressNotifier != null) {
                    progressNotifier.onBytesCached(j8);
                }
            } else if (progressNotifier != null) {
                progressNotifier.onRequestLengthResolved(j7);
            }
        }
        long j9 = j7 - j4;
        Util.closeQuietly(dataSource);
        return j9;
    }

    @WorkerThread
    public static void remove(DataSpec dataSpec, Cache cache, @Nullable CacheKeyFactory cacheKeyFactory) {
        remove(cache, buildCacheKey(dataSpec, cacheKeyFactory));
    }

    public static void throwExceptionIfInterruptedOrCancelled(@Nullable AtomicBoolean atomicBoolean) throws InterruptedException {
        if (Thread.interrupted() || (atomicBoolean != null && atomicBoolean.get())) {
            throw new InterruptedException();
        }
    }

    @WorkerThread
    public static void cache(DataSpec dataSpec, Cache cache, @Nullable CacheKeyFactory cacheKeyFactory, CacheDataSource cacheDataSource, byte[] bArr, @Nullable PriorityTaskManager priorityTaskManager, int i, @Nullable ProgressListener progressListener, @Nullable AtomicBoolean atomicBoolean, boolean z) throws IOException, InterruptedException {
        ProgressNotifier progressNotifier;
        long j;
        Assertions.checkNotNull(cacheDataSource);
        Assertions.checkNotNull(bArr);
        String buildCacheKey = buildCacheKey(dataSpec, cacheKeyFactory);
        if (progressListener != null) {
            progressNotifier = new ProgressNotifier(progressListener);
            Pair<Long, Long> cached = getCached(dataSpec, cache, cacheKeyFactory);
            progressNotifier.init(((Long) cached.first).longValue(), ((Long) cached.second).longValue());
            j = ((Long) cached.first).longValue();
        } else {
            j = getRequestLength(dataSpec, cache, buildCacheKey);
            progressNotifier = null;
        }
        ProgressNotifier progressNotifier2 = progressNotifier;
        long j2 = dataSpec.absoluteStreamPosition;
        boolean z2 = j == -1;
        long j3 = j;
        long j4 = j2;
        while (j3 != 0) {
            throwExceptionIfInterruptedOrCancelled(atomicBoolean);
            long cachedLength = cache.getCachedLength(buildCacheKey, j4, z2 ? Long.MAX_VALUE : j3);
            if (cachedLength <= 0) {
                long j5 = -cachedLength;
                long j6 = j5 == Long.MAX_VALUE ? -1L : j5;
                if (readAndDiscard(dataSpec, j4, j6, cacheDataSource, bArr, priorityTaskManager, i, progressNotifier2, j6 == j3, atomicBoolean) >= j5) {
                    cachedLength = j5;
                } else if (z && !z2) {
                    throw new EOFException();
                } else {
                    return;
                }
            }
            j4 += cachedLength;
            if (!z2) {
                j3 -= cachedLength;
            }
        }
    }

    @WorkerThread
    public static void remove(Cache cache, String str) {
        for (CacheSpan cacheSpan : cache.getCachedSpans(str)) {
            try {
                cache.removeSpan(cacheSpan);
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
