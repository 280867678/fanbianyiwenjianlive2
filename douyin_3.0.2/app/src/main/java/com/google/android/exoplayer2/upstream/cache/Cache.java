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
    public interface AbstractC2480a {
        /* renamed from: a */
        void mo20527a(Cache cache, CacheSpan dVar);

        /* renamed from: a */
        void mo20526a(Cache cache, CacheSpan dVar, CacheSpan dVar2);

        /* renamed from: b */
        void mo20524b(Cache cache, CacheSpan dVar);
    }

    /* renamed from: a */
    CacheSpan mo20515a(String str, long j) throws InterruptedException, CacheException;

    /* renamed from: a */
    File mo20514a(String str, long j, long j2) throws CacheException;

    @NonNull
    /* renamed from: a */
    NavigableSet<CacheSpan> mo20516a(String str);

    @NonNull
    /* renamed from: a */
    NavigableSet<CacheSpan> mo20513a(String str, AbstractC2480a aVar);

    /* renamed from: a */
    void mo20523a() throws CacheException;

    /* renamed from: a */
    void mo20522a(CacheSpan dVar);

    /* renamed from: a */
    void mo20517a(File file) throws CacheException;

    /* renamed from: a */
    void mo20512a(String str, ContentMetadataMutations kVar) throws CacheException;

    /* renamed from: b */
    long mo20506b(String str);

    @Nullable
    /* renamed from: b */
    CacheSpan mo20505b(String str, long j) throws CacheException;

    /* renamed from: b */
    Set<String> mo20511b();

    /* renamed from: b */
    void mo20510b(CacheSpan dVar) throws CacheException;

    /* renamed from: b */
    void mo20503b(String str, AbstractC2480a aVar);

    /* renamed from: b */
    boolean mo20504b(String str, long j, long j2);

    /* renamed from: c */
    long mo20502c();

    /* renamed from: c */
    long mo20497c(String str, long j, long j2);

    /* renamed from: c */
    ContentMetadata mo20499c(String str);

    /* renamed from: c */
    void mo20498c(String str, long j) throws CacheException;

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
