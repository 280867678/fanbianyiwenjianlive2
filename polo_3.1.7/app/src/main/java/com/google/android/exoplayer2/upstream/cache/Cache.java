package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.Nullable;
import e.j.a.a.v0.b0.g;
import e.j.a.a.v0.b0.k;
import e.j.a.a.v0.b0.m;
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
    }

    /* loaded from: classes.dex */
    public interface a {
        void a(Cache cache, g gVar);

        void a(Cache cache, g gVar, g gVar2);

        void b(Cache cache, g gVar);
    }

    k a(String str);

    File a(String str, long j, long j2) throws CacheException;

    Set<String> a();

    void a(g gVar) throws CacheException;

    void a(File file) throws CacheException;

    void a(String str, long j) throws CacheException;

    void a(String str, m mVar) throws CacheException;

    long b();

    long b(String str);

    long b(String str, long j, long j2);

    g b(String str, long j) throws InterruptedException, CacheException;

    void b(g gVar);

    @Nullable
    g c(String str, long j) throws CacheException;

    NavigableSet<g> c(String str);

    void release();
}
