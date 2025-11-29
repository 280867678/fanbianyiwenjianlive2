package com.danikula.videocache;

/* loaded from: classes.dex */
public interface Cache {
    /* renamed from: a */
    int mo31680a(byte[] bArr, long j, int i) throws ProxyCacheException;

    /* renamed from: a */
    void mo31681a(byte[] bArr, int i) throws ProxyCacheException;

    /* renamed from: a */
    boolean mo31683a();

    long available() throws ProxyCacheException;

    void close() throws ProxyCacheException;

    /* renamed from: e */
    void mo31679e() throws ProxyCacheException;
}
