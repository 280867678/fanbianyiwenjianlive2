package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
        void a(Cache cache, d dVar);

        void a(Cache cache, d dVar, d dVar2);

        void b(Cache cache, d dVar);
    }

    i a(String str);

    File a(String str, long j, long j2) throws CacheException;

    @NonNull
    NavigableSet<d> a(String str, a aVar);

    Set<String> a();

    void a(d dVar) throws CacheException;

    void a(File file) throws CacheException;

    void a(String str, long j) throws CacheException;

    void a(String str, k kVar) throws CacheException;

    long b();

    long b(String str);

    long b(String str, long j, long j2);

    d b(String str, long j) throws InterruptedException, CacheException;

    void b(d dVar);

    void b(String str, a aVar);

    @Nullable
    d c(String str, long j) throws CacheException;

    @NonNull
    NavigableSet<d> c(String str);

    boolean c(String str, long j, long j2);

    void release() throws CacheException;
}
