package com.danikula.videocache;

/* compiled from: Cache.java */
/* loaded from: classes.dex */
public interface a {
    int a(byte[] bArr, long j, int i) throws ProxyCacheException;

    void a(byte[] bArr, int i) throws ProxyCacheException;

    boolean a();

    long available() throws ProxyCacheException;

    void close() throws ProxyCacheException;

    void complete() throws ProxyCacheException;
}
