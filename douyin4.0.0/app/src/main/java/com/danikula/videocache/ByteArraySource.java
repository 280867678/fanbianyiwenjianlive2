package com.danikula.videocache;

import java.io.ByteArrayInputStream;

/* renamed from: com.danikula.videocache.b */
/* loaded from: classes.dex */
public class ByteArraySource implements Source {

    /* renamed from: a */
    private final byte[] f14670a;

    /* renamed from: b */
    private ByteArrayInputStream f14671b;

    @Override // com.danikula.videocache.Source
    /* renamed from: b */
    public void mo26614b() throws ProxyCacheException {
    }

    public ByteArraySource(byte[] bArr) {
        this.f14670a = bArr;
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public int mo26615a(byte[] bArr) throws ProxyCacheException {
        return this.f14671b.read(bArr, 0, bArr.length);
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public long mo26617a() throws ProxyCacheException {
        return this.f14670a.length;
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public void mo26616a(long j) throws ProxyCacheException {
        this.f14671b = new ByteArrayInputStream(this.f14670a);
        this.f14671b.skip(j);
    }
}
