package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes.dex */
public interface Cache {

    /* loaded from: classes.dex */
    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo25771a(Cache cache, CacheSpan cacheSpan);

        /* renamed from: a */
        void mo25770a(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2);

        /* renamed from: b */
        void mo25767b(Cache cache, CacheSpan cacheSpan);
    }

    /* renamed from: a */
    ContentMetadata mo25758a(String str);

    @WorkerThread
    /* renamed from: a */
    File mo25757a(String str, long j, long j2) throws CacheException;

    /* renamed from: a */
    Set<String> mo25766a();

    /* renamed from: a */
    void mo25765a(CacheSpan cacheSpan);

    @WorkerThread
    /* renamed from: a */
    void mo25760a(File file, long j) throws CacheException;

    @WorkerThread
    /* renamed from: a */
    void mo25756a(String str, ContentMetadataMutations contentMetadataMutations) throws CacheException;

    /* renamed from: b */
    long mo25753b();

    /* renamed from: b */
    long mo25747b(String str, long j, long j2);

    @WorkerThread
    /* renamed from: b */
    void mo25752b(CacheSpan cacheSpan);

    @WorkerThread
    /* renamed from: b */
    void mo25748b(String str);

    @Nullable
    @WorkerThread
    /* renamed from: c */
    CacheSpan mo25742c(String str, long j, long j2) throws CacheException;

    /* renamed from: c */
    NavigableSet<CacheSpan> mo25743c(String str);

    /* renamed from: d */
    long mo25737d(String str, long j, long j2);

    @WorkerThread
    /* renamed from: e */
    CacheSpan mo25734e(String str, long j, long j2) throws InterruptedException, CacheException;

    @WorkerThread
    void release();
}
