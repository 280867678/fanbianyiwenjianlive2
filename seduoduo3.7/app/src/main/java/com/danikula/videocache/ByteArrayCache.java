package com.danikula.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ByteArrayCache implements Cache {

    /* renamed from: a */
    public volatile byte[] f12537a;

    /* renamed from: b */
    public volatile boolean f12538b;

    public ByteArrayCache() {
        this(new byte[0]);
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: a */
    public int mo31680a(byte[] bArr, long j, int i) throws ProxyCacheException {
        if (j >= this.f12537a.length) {
            return -1;
        }
        if (j <= 2147483647L) {
            return new ByteArrayInputStream(this.f12537a).read(bArr, (int) j, i);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j);
    }

    @Override // com.danikula.videocache.Cache
    public long available() throws ProxyCacheException {
        return this.f12537a.length;
    }

    @Override // com.danikula.videocache.Cache
    public void close() throws ProxyCacheException {
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: e */
    public void mo31679e() {
        this.f12538b = true;
    }

    public ByteArrayCache(byte[] bArr) {
        Preconditions.m31714a(bArr);
        this.f12537a = bArr;
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: a */
    public void mo31681a(byte[] bArr, int i) throws ProxyCacheException {
        Preconditions.m31714a(this.f12537a);
        Preconditions.m31712a(i >= 0 && i <= bArr.length);
        byte[] copyOf = Arrays.copyOf(this.f12537a, this.f12537a.length + i);
        System.arraycopy(bArr, 0, copyOf, this.f12537a.length, i);
        this.f12537a = copyOf;
    }

    @Override // com.danikula.videocache.Cache
    /* renamed from: a */
    public boolean mo31683a() {
        return this.f12538b;
    }
}
