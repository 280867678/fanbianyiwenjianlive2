package com.danikula.videocache;

/* loaded from: classes.dex */
public interface Source {
    /* renamed from: a */
    void mo31687a(long j) throws ProxyCacheException;

    void close() throws ProxyCacheException;

    long length() throws ProxyCacheException;

    int read(byte[] bArr) throws ProxyCacheException;
}
