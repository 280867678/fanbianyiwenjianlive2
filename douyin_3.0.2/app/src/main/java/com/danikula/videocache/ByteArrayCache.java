package com.danikula.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* renamed from: com.danikula.videocache.a */
/* loaded from: classes.dex */
public class ByteArrayCache implements AbstractC2024c {

    /* renamed from: a */
    private volatile byte[] f12720a;

    /* renamed from: b */
    private volatile boolean f12721b;

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: b */
    public void mo24050b() throws ProxyCacheException {
    }

    public ByteArrayCache() {
        this(new byte[0]);
    }

    public ByteArrayCache(byte[] bArr) {
        this.f12720a = (byte[]) C2032n.m23962a(bArr);
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: a */
    public int mo24051a(byte[] bArr, long j, int i) throws ProxyCacheException {
        if (j >= this.f12720a.length) {
            return -1;
        }
        if (j <= 2147483647L) {
            return new ByteArrayInputStream(this.f12720a).read(bArr, (int) j, i);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j);
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: a */
    public long mo24053a() throws ProxyCacheException {
        return this.f12720a.length;
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: a */
    public void mo24052a(byte[] bArr, int i) throws ProxyCacheException {
        C2032n.m23962a(this.f12720a);
        C2032n.m23960a(i >= 0 && i <= bArr.length);
        byte[] copyOf = Arrays.copyOf(this.f12720a, this.f12720a.length + i);
        System.arraycopy(bArr, 0, copyOf, this.f12720a.length, i);
        this.f12720a = copyOf;
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: c */
    public void mo24049c() {
        this.f12721b = true;
    }

    @Override // com.danikula.videocache.AbstractC2024c
    /* renamed from: d */
    public boolean mo24048d() {
        return this.f12721b;
    }
}
