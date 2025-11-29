package com.danikula.videocache;

import java.io.ByteArrayInputStream;

/* compiled from: ByteArraySource.java */
/* loaded from: classes.dex */
public class b implements q {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f4328a;

    /* renamed from: b  reason: collision with root package name */
    private ByteArrayInputStream f4329b;

    public b(byte[] bArr) {
        this.f4328a = bArr;
    }

    @Override // com.danikula.videocache.q
    public void a(long j) throws ProxyCacheException {
        this.f4329b = new ByteArrayInputStream(this.f4328a);
        this.f4329b.skip(j);
    }

    @Override // com.danikula.videocache.q
    public void close() throws ProxyCacheException {
    }

    @Override // com.danikula.videocache.q
    public long length() throws ProxyCacheException {
        return this.f4328a.length;
    }

    @Override // com.danikula.videocache.q
    public int read(byte[] bArr) throws ProxyCacheException {
        return this.f4329b.read(bArr, 0, bArr.length);
    }
}
