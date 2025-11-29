package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;
import p067e.p170j.p171a.p172a.p217v0.p218b0.CacheSpan;
import p067e.p170j.p171a.p172a.p217v0.p218b0.ContentMetadata;
import p067e.p170j.p171a.p172a.p217v0.p218b0.ContentMetadataMutations;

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
    }

    /* renamed from: com.google.android.exoplayer2.upstream.cache.Cache$a */
    /* loaded from: classes.dex */
    public interface AbstractC1516a {
        /* renamed from: a */
        void mo6510a(Cache cache, CacheSpan gVar);

        /* renamed from: a */
        void mo6509a(Cache cache, CacheSpan gVar, CacheSpan gVar2);

        /* renamed from: b */
        void mo6506b(Cache cache, CacheSpan gVar);
    }

    /* renamed from: a */
    ContentMetadata mo6499a(String str);

    /* renamed from: a */
    File mo6497a(String str, long j, long j2) throws CacheException;

    /* renamed from: a */
    Set<String> mo6505a();

    /* renamed from: a */
    void mo6504a(CacheSpan gVar) throws CacheException;

    /* renamed from: a */
    void mo6500a(File file) throws CacheException;

    /* renamed from: a */
    void mo6498a(String str, long j) throws CacheException;

    /* renamed from: a */
    void mo6496a(String str, ContentMetadataMutations mVar) throws CacheException;

    /* renamed from: b */
    long mo6495b();

    /* renamed from: b */
    long mo6490b(String str);

    /* renamed from: b */
    long mo6488b(String str, long j, long j2);

    /* renamed from: b */
    CacheSpan mo6489b(String str, long j) throws InterruptedException, CacheException;

    /* renamed from: b */
    void mo6494b(CacheSpan gVar);

    @Nullable
    /* renamed from: c */
    CacheSpan mo6483c(String str, long j) throws CacheException;

    /* renamed from: c */
    NavigableSet<CacheSpan> mo6484c(String str);

    void release();
}
