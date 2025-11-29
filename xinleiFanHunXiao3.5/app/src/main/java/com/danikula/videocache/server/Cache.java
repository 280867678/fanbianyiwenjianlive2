package com.danikula.videocache.server;

/* loaded from: classes7.dex */
public interface Cache {

    /* renamed from: com.danikula.videocache.server.Cache$-CC  reason: invalid class name */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class CC {
        public static void $default$removeCache(Cache cache) {
        }
    }

    void append(byte[] bArr, int i) throws ProxyCacheException;

    long available() throws ProxyCacheException;

    void close() throws ProxyCacheException;

    void complete() throws ProxyCacheException;

    boolean isCompleted();

    int read(byte[] bArr, long j, int i) throws ProxyCacheException;

    void removeCache();
}
