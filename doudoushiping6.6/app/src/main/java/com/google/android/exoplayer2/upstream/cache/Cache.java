package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes4.dex */
public interface Cache {

    /* renamed from: com.google.android.exoplayer2.upstream.cache.Cache$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6753a {
        /* renamed from: a */
        void mo47958a(Cache cache, C6761e eVar);

        /* renamed from: a */
        void mo47957a(Cache cache, C6761e eVar, C6761e eVar2);

        /* renamed from: b */
        void mo47955b(Cache cache, C6761e eVar);
    }

    /* renamed from: a */
    C6761e mo47946a(String str, long j) throws InterruptedException, CacheException;

    /* renamed from: a */
    File mo47945a(String str, long j, long j2) throws CacheException;

    @AbstractC0208af
    /* renamed from: a */
    NavigableSet<C6761e> mo47947a(String str);

    @AbstractC0208af
    /* renamed from: a */
    NavigableSet<C6761e> mo47944a(String str, AbstractC6753a aVar);

    /* renamed from: a */
    void mo47954a() throws CacheException;

    /* renamed from: a */
    void mo47953a(C6761e eVar);

    /* renamed from: a */
    void mo47948a(File file) throws CacheException;

    /* renamed from: a */
    void mo47943a(String str, C6770l lVar) throws CacheException;

    /* renamed from: b */
    long mo47937b(String str);

    @AbstractC0209ag
    /* renamed from: b */
    C6761e mo47936b(String str, long j) throws CacheException;

    /* renamed from: b */
    Set<String> mo47942b();

    /* renamed from: b */
    void mo47941b(C6761e eVar) throws CacheException;

    /* renamed from: b */
    void mo47934b(String str, AbstractC6753a aVar);

    /* renamed from: b */
    boolean mo47935b(String str, long j, long j2);

    /* renamed from: c */
    long mo47933c();

    /* renamed from: c */
    long mo47928c(String str, long j, long j2);

    /* renamed from: c */
    AbstractC6768j mo47930c(String str);

    /* renamed from: c */
    void mo47929c(String str, long j) throws CacheException;

    /* loaded from: classes4.dex */
    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }
    }
}
