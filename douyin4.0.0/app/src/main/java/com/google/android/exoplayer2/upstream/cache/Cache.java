package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes.dex */
public interface Cache {

    /* renamed from: com.google.android.exoplayer2.upstream.cache.Cache$a */
    /* loaded from: classes.dex */
    public interface AbstractC2842a {
        /* renamed from: a */
        void mo23112a(Cache cache, CacheSpan dVar);

        /* renamed from: a */
        void mo23111a(Cache cache, CacheSpan dVar, CacheSpan dVar2);

        /* renamed from: b */
        void mo23109b(Cache cache, CacheSpan dVar);
    }

    /* renamed from: a */
    CacheSpan mo23100a(String str, long j) throws InterruptedException, CacheException;

    /* renamed from: a */
    File mo23099a(String str, long j, long j2) throws CacheException;

    @NonNull
    /* renamed from: a */
    NavigableSet<CacheSpan> mo23101a(String str);

    @NonNull
    /* renamed from: a */
    NavigableSet<CacheSpan> mo23098a(String str, AbstractC2842a aVar);

    /* renamed from: a */
    void mo23108a() throws CacheException;

    /* renamed from: a */
    void mo23107a(CacheSpan dVar);

    /* renamed from: a */
    void mo23102a(File file) throws CacheException;

    /* renamed from: a */
    void mo23097a(String str, ContentMetadataMutations kVar) throws CacheException;

    /* renamed from: b */
    long mo23091b(String str);

    @Nullable
    /* renamed from: b */
    CacheSpan mo23090b(String str, long j) throws CacheException;

    /* renamed from: b */
    Set<String> mo23096b();

    /* renamed from: b */
    void mo23095b(CacheSpan dVar) throws CacheException;

    /* renamed from: b */
    void mo23088b(String str, AbstractC2842a aVar);

    /* renamed from: b */
    boolean mo23089b(String str, long j, long j2);

    /* renamed from: c */
    long mo23087c();

    /* renamed from: c */
    long mo23082c(String str, long j, long j2);

    /* renamed from: c */
    ContentMetadata mo23084c(String str);

    /* renamed from: c */
    void mo23083c(String str, long j) throws CacheException;

    /* loaded from: classes.dex */
    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }
    }
}
