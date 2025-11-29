package com.danikula.videocache;

import java.io.ByteArrayInputStream;

/* renamed from: com.danikula.videocache.b */
/* loaded from: classes.dex */
public class ByteArraySource implements Source {

    /* renamed from: a */
    private final byte[] f12732a;

    /* renamed from: b */
    private ByteArrayInputStream f12733b;

    @Override // com.danikula.videocache.Source
    /* renamed from: b */
    public void mo23931b() throws ProxyCacheException {
    }

    public ByteArraySource(byte[] bArr) {
        this.f12732a = bArr;
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public int mo23932a(byte[] bArr) throws ProxyCacheException {
        return this.f12733b.read(bArr, 0, bArr.length);
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public long mo23934a() throws ProxyCacheException {
        return this.f12732a.length;
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public void mo23933a(long j) throws ProxyCacheException {
        this.f12733b = new ByteArrayInputStream(this.f12732a);
        this.f12733b.skip(j);
    }
}
