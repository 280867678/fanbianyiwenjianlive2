package com.danikula.videocache;

import java.io.ByteArrayInputStream;

/* renamed from: com.danikula.videocache.c */
/* loaded from: classes2.dex */
public class C4404c implements AbstractC4480s {

    /* renamed from: a */
    private final byte[] f12881a;

    /* renamed from: b */
    private ByteArrayInputStream f12882b;

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: b */
    public void mo55585b() throws ProxyCacheException {
    }

    public C4404c(byte[] bArr) {
        this.f12881a = bArr;
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public int mo55586a(byte[] bArr) throws ProxyCacheException {
        return this.f12882b.read(bArr, 0, bArr.length);
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public long mo55588a() throws ProxyCacheException {
        return this.f12881a.length;
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public void mo55587a(long j) throws ProxyCacheException {
        this.f12882b = new ByteArrayInputStream(this.f12881a);
        this.f12882b.skip(j);
    }
}
