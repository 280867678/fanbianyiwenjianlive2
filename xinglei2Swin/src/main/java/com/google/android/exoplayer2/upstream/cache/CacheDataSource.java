package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.TeeDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache.CacheException;
import java.io.IOException;

public final class CacheDataSource implements DataSource {
    public static final int CACHE_IGNORED_REASON_ERROR = 0;
    public static final int CACHE_IGNORED_REASON_UNSET_LENGTH = 1;
    private static final int CACHE_NOT_IGNORED = -1;
    public static final long DEFAULT_MAX_CACHE_FILE_SIZE = 2097152;
    public static final int FLAG_BLOCK_ON_CACHE = 1;
    public static final int FLAG_IGNORE_CACHE_FOR_UNSET_LENGTH_REQUESTS = 4;
    public static final int FLAG_IGNORE_CACHE_ON_ERROR = 2;
    private static final long MIN_READ_BEFORE_CHECKING_CACHE = 102400;
    private Uri actualUri;
    private final boolean blockOnCache;
    private long bytesRemaining;
    private final Cache cache;
    private final DataSource cacheReadDataSource;
    private final DataSource cacheWriteDataSource;
    private long checkCachePosition;
    private DataSource currentDataSource;
    private boolean currentDataSpecLengthUnset;
    private CacheSpan currentHoleSpan;
    private boolean currentRequestIgnoresCache;
    @Nullable
    private final CacheDataSource$EventListener eventListener;
    private int flags;
    private final boolean ignoreCacheForUnsetLengthRequests;
    private final boolean ignoreCacheOnError;
    private String key;
    private long readPosition;
    private boolean seenCacheError;
    private long totalCachedBytesRead;
    private final DataSource upstreamDataSource;
    private Uri uri;

    public CacheDataSource(Cache cache, DataSource dataSource) {
        this(cache, dataSource, 0, 2097152);
    }

    public CacheDataSource(Cache cache, DataSource dataSource, int i) {
        this(cache, dataSource, i, 2097152);
    }

    public CacheDataSource(Cache cache, DataSource dataSource, int i, long j) {
        this(cache, dataSource, new FileDataSource(), new CacheDataSink(cache, j), i, null);
    }

    public CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, int i, @Nullable CacheDataSource$EventListener cacheDataSource$EventListener) {
        this.cache = cache;
        this.cacheReadDataSource = dataSource2;
        dataSource2 = null;
        this.blockOnCache = (i & 1) != null ? true : null;
        this.ignoreCacheOnError = (i & 2) != null ? true : null;
        if ((i & 4) != null) {
            dataSource2 = true;
        }
        this.ignoreCacheForUnsetLengthRequests = dataSource2;
        this.upstreamDataSource = dataSource;
        if (dataSink != null) {
            this.cacheWriteDataSource = new TeeDataSource(dataSource, dataSink);
        } else {
            this.cacheWriteDataSource = null;
        }
        this.eventListener = cacheDataSource$EventListener;
    }

    public long open(DataSpec dataSpec) throws IOException {
        try {
            this.key = CacheUtil.getKey(dataSpec);
            this.uri = dataSpec.uri;
            this.actualUri = getRedirectedUriOrDefault(this.cache, this.key, this.uri);
            this.flags = dataSpec.flags;
            this.readPosition = dataSpec.position;
            int shouldIgnoreCacheForRequest = shouldIgnoreCacheForRequest(dataSpec);
            this.currentRequestIgnoresCache = shouldIgnoreCacheForRequest != -1;
            if (this.currentRequestIgnoresCache) {
                notifyCacheIgnored(shouldIgnoreCacheForRequest);
            }
            if (dataSpec.length == -1) {
                if (!this.currentRequestIgnoresCache) {
                    this.bytesRemaining = this.cache.getContentLength(this.key);
                    if (this.bytesRemaining != -1) {
                        this.bytesRemaining -= dataSpec.position;
                        if (this.bytesRemaining <= 0) {
                            throw new DataSourceException(0);
                        }
                    }
                    openNextSource(false);
                    return this.bytesRemaining;
                }
            }
            this.bytesRemaining = dataSpec.length;
            openNextSource(false);
            return this.bytesRemaining;
        } catch (DataSpec dataSpec2) {
            handleBeforeThrow(dataSpec2);
            throw dataSpec2;
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.bytesRemaining == 0) {
            return -1;
        }
        try {
            if (this.readPosition >= this.checkCachePosition) {
                openNextSource(true);
            }
            int read = this.currentDataSource.read(bArr, i, i2);
            if (read != -1) {
                if (isReadingFromCache() != null) {
                    this.totalCachedBytesRead += (long) read;
                }
                long j = (long) read;
                this.readPosition += j;
                if (this.bytesRemaining != -1) {
                    this.bytesRemaining -= j;
                }
            } else if (this.currentDataSpecLengthUnset) {
                setNoBytesRemainingAndMaybeStoreLength();
            } else {
                if (this.bytesRemaining <= 0) {
                    if (this.bytesRemaining == -1) {
                    }
                }
                closeCurrentSource();
                openNextSource(false);
                return read(bArr, i, i2);
            }
            return read;
        } catch (byte[] bArr2) {
            if (this.currentDataSpecLengthUnset == 0 || isCausedByPositionOutOfRange(bArr2) == 0) {
                handleBeforeThrow(bArr2);
                throw bArr2;
            }
            setNoBytesRemainingAndMaybeStoreLength();
            return -1;
        }
    }

    public Uri getUri() {
        return this.actualUri;
    }

    public void close() throws IOException {
        this.uri = null;
        this.actualUri = null;
        notifyBytesRead();
        try {
            closeCurrentSource();
        } catch (IOException e) {
            handleBeforeThrow(e);
            throw e;
        }
    }

    private void openNextSource(boolean r15) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r14 = this;
        r0 = r14.currentRequestIgnoresCache;
        r1 = 0;
        if (r0 == 0) goto L_0x0007;
    L_0x0005:
        r0 = r1;
        goto L_0x002d;
    L_0x0007:
        r0 = r14.blockOnCache;
        if (r0 == 0) goto L_0x0023;
    L_0x000b:
        r0 = r14.cache;	 Catch:{ InterruptedException -> 0x0016 }
        r2 = r14.key;	 Catch:{ InterruptedException -> 0x0016 }
        r3 = r14.readPosition;	 Catch:{ InterruptedException -> 0x0016 }
        r0 = r0.startReadWrite(r2, r3);	 Catch:{ InterruptedException -> 0x0016 }
        goto L_0x002d;
    L_0x0016:
        r15 = java.lang.Thread.currentThread();
        r15.interrupt();
        r15 = new java.io.InterruptedIOException;
        r15.<init>();
        throw r15;
    L_0x0023:
        r0 = r14.cache;
        r2 = r14.key;
        r3 = r14.readPosition;
        r0 = r0.startReadWriteNonBlocking(r2, r3);
    L_0x002d:
        r2 = -1;
        if (r0 != 0) goto L_0x0045;
    L_0x0031:
        r1 = r14.upstreamDataSource;
        r12 = new com.google.android.exoplayer2.upstream.DataSpec;
        r5 = r14.uri;
        r6 = r14.readPosition;
        r8 = r14.bytesRemaining;
        r10 = r14.key;
        r11 = r14.flags;
        r4 = r12;
        r4.<init>(r5, r6, r8, r10, r11);
        r5 = r1;
        goto L_0x00a5;
    L_0x0045:
        r4 = r0.isCached;
        if (r4 == 0) goto L_0x0074;
    L_0x0049:
        r1 = r0.file;
        r5 = android.net.Uri.fromFile(r1);
        r6 = r14.readPosition;
        r8 = r0.position;
        r8 = r6 - r8;
        r6 = r0.length;
        r6 = r6 - r8;
        r10 = r14.bytesRemaining;
        r1 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1));
        if (r1 == 0) goto L_0x0062;
    L_0x005e:
        r6 = java.lang.Math.min(r6, r10);
    L_0x0062:
        r10 = r6;
        r1 = new com.google.android.exoplayer2.upstream.DataSpec;
        r6 = r14.readPosition;
        r12 = r14.key;
        r13 = r14.flags;
        r4 = r1;
        r4.<init>(r5, r6, r8, r10, r12, r13);
        r4 = r14.cacheReadDataSource;
        r5 = r4;
        r4 = r1;
        goto L_0x00a5;
    L_0x0074:
        r4 = r0.isOpenEnded();
        if (r4 == 0) goto L_0x007d;
    L_0x007a:
        r4 = r14.bytesRemaining;
        goto L_0x0089;
    L_0x007d:
        r4 = r0.length;
        r6 = r14.bytesRemaining;
        r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1));
        if (r8 == 0) goto L_0x0089;
    L_0x0085:
        r4 = java.lang.Math.min(r4, r6);
    L_0x0089:
        r10 = r4;
        r4 = new com.google.android.exoplayer2.upstream.DataSpec;
        r7 = r14.uri;
        r8 = r14.readPosition;
        r12 = r14.key;
        r13 = r14.flags;
        r6 = r4;
        r6.<init>(r7, r8, r10, r12, r13);
        r5 = r14.cacheWriteDataSource;
        if (r5 == 0) goto L_0x009d;
    L_0x009c:
        goto L_0x00a5;
    L_0x009d:
        r5 = r14.upstreamDataSource;
        r6 = r14.cache;
        r6.releaseHoleSpan(r0);
        r0 = r1;
    L_0x00a5:
        r1 = r14.currentRequestIgnoresCache;
        if (r1 != 0) goto L_0x00b4;
    L_0x00a9:
        r1 = r14.upstreamDataSource;
        if (r5 != r1) goto L_0x00b4;
    L_0x00ad:
        r6 = r14.readPosition;
        r8 = 102400; // 0x19000 float:1.43493E-40 double:5.05923E-319;
        r6 = r6 + r8;
        goto L_0x00b9;
    L_0x00b4:
        r6 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
    L_0x00b9:
        r14.checkCachePosition = r6;
        if (r15 == 0) goto L_0x00da;
    L_0x00bd:
        r15 = r14.isBypassingCache();
        com.google.android.exoplayer2.util.Assertions.checkState(r15);
        r15 = r14.upstreamDataSource;
        if (r5 != r15) goto L_0x00c9;
    L_0x00c8:
        return;
    L_0x00c9:
        r14.closeCurrentSource();	 Catch:{ all -> 0x00cd }
        goto L_0x00da;
    L_0x00cd:
        r15 = move-exception;
        r1 = r0.isHoleSpan();
        if (r1 == 0) goto L_0x00d9;
    L_0x00d4:
        r1 = r14.cache;
        r1.releaseHoleSpan(r0);
    L_0x00d9:
        throw r15;
    L_0x00da:
        if (r0 == 0) goto L_0x00e4;
    L_0x00dc:
        r15 = r0.isHoleSpan();
        if (r15 == 0) goto L_0x00e4;
    L_0x00e2:
        r14.currentHoleSpan = r0;
    L_0x00e4:
        r14.currentDataSource = r5;
        r0 = r4.length;
        r15 = 1;
        r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r6 != 0) goto L_0x00ef;
    L_0x00ed:
        r0 = 1;
        goto L_0x00f0;
    L_0x00ef:
        r0 = 0;
    L_0x00f0:
        r14.currentDataSpecLengthUnset = r0;
        r0 = r5.open(r4);
        r4 = new com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations;
        r4.<init>();
        r5 = r14.currentDataSpecLengthUnset;
        if (r5 == 0) goto L_0x010d;
    L_0x00ff:
        r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r5 == 0) goto L_0x010d;
    L_0x0103:
        r14.bytesRemaining = r0;
        r0 = r14.readPosition;
        r2 = r14.bytesRemaining;
        r0 = r0 + r2;
        com.google.android.exoplayer2.upstream.cache.ContentMetadataInternal.setContentLength(r4, r0);
    L_0x010d:
        r0 = r14.isReadingFromUpstream();
        if (r0 == 0) goto L_0x012f;
    L_0x0113:
        r0 = r14.currentDataSource;
        r0 = r0.getUri();
        r14.actualUri = r0;
        r0 = r14.uri;
        r1 = r14.actualUri;
        r0 = r0.equals(r1);
        r15 = r15 ^ r0;
        if (r15 == 0) goto L_0x012c;
    L_0x0126:
        r15 = r14.actualUri;
        com.google.android.exoplayer2.upstream.cache.ContentMetadataInternal.setRedirectedUri(r4, r15);
        goto L_0x012f;
    L_0x012c:
        com.google.android.exoplayer2.upstream.cache.ContentMetadataInternal.removeRedirectedUri(r4);
    L_0x012f:
        r15 = r14.isWritingToCache();
        if (r15 == 0) goto L_0x013c;
    L_0x0135:
        r15 = r14.cache;
        r0 = r14.key;
        r15.applyContentMetadataMutations(r0, r4);
    L_0x013c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.openNextSource(boolean):void");
    }

    private void setNoBytesRemainingAndMaybeStoreLength() throws IOException {
        this.bytesRemaining = 0;
        if (isWritingToCache()) {
            this.cache.setContentLength(this.key, this.readPosition);
        }
    }

    private static Uri getRedirectedUriOrDefault(Cache cache, String str, Uri uri) {
        cache = ContentMetadataInternal.getRedirectedUri(cache.getContentMetadata(str));
        return cache == null ? uri : cache;
    }

    private static boolean isCausedByPositionOutOfRange(IOException iOException) {
        while (iOException != null) {
            if ((iOException instanceof DataSourceException) && ((DataSourceException) iOException).reason == 0) {
                return true;
            }
            iOException = iOException.getCause();
        }
        return null;
    }

    private boolean isReadingFromUpstream() {
        return isReadingFromCache() ^ 1;
    }

    private boolean isBypassingCache() {
        return this.currentDataSource == this.upstreamDataSource;
    }

    private boolean isReadingFromCache() {
        return this.currentDataSource == this.cacheReadDataSource;
    }

    private boolean isWritingToCache() {
        return this.currentDataSource == this.cacheWriteDataSource;
    }

    private void closeCurrentSource() throws IOException {
        DataSource dataSource = this.currentDataSource;
        if (dataSource != null) {
            try {
                dataSource.close();
            } finally {
                Cache cache = null;
                this.currentDataSource = null;
                this.currentDataSpecLengthUnset = false;
                CacheSpan cacheSpan = this.currentHoleSpan;
                if (cacheSpan != null) {
                    this.cache.releaseHoleSpan(cacheSpan);
                    this.currentHoleSpan = null;
                }
            }
        }
    }

    private void handleBeforeThrow(IOException iOException) {
        if (isReadingFromCache() || (iOException instanceof CacheException) != null) {
            this.seenCacheError = true;
        }
    }

    private int shouldIgnoreCacheForRequest(DataSpec dataSpec) {
        if (this.ignoreCacheOnError && this.seenCacheError) {
            return null;
        }
        return (this.ignoreCacheForUnsetLengthRequests && dataSpec.length == -1) ? 1 : -1;
    }

    private void notifyCacheIgnored(int i) {
        CacheDataSource$EventListener cacheDataSource$EventListener = this.eventListener;
        if (cacheDataSource$EventListener != null) {
            cacheDataSource$EventListener.onCacheIgnored(i);
        }
    }

    private void notifyBytesRead() {
        CacheDataSource$EventListener cacheDataSource$EventListener = this.eventListener;
        if (cacheDataSource$EventListener != null && this.totalCachedBytesRead > 0) {
            cacheDataSource$EventListener.onCachedBytesRead(this.cache.getCacheSpace(), this.totalCachedBytesRead);
            this.totalCachedBytesRead = 0;
        }
    }
}
