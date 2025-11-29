package com.danikula.videocache;

import java.io.ByteArrayInputStream;

/* loaded from: classes.dex */
public class ByteArraySource implements Source {

    /* renamed from: a */
    public final byte[] f12539a;

    /* renamed from: b */
    public ByteArrayInputStream f12540b;

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public void mo31687a(long j) throws ProxyCacheException {
        this.f12540b = new ByteArrayInputStream(this.f12539a);
        this.f12540b.skip(j);
    }

    @Override // com.danikula.videocache.Source
    public void close() throws ProxyCacheException {
    }

    @Override // com.danikula.videocache.Source
    public long length() throws ProxyCacheException {
        return this.f12539a.length;
    }

    @Override // com.danikula.videocache.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        return this.f12540b.read(bArr, 0, bArr.length);
    }
}
