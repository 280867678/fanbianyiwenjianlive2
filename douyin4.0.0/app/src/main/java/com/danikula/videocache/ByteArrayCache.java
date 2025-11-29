package com.danikula.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* renamed from: com.danikula.videocache.a */
/* loaded from: classes.dex */
public class ByteArrayCache implements AbstractC2372c {

    /* renamed from: a */
    private volatile byte[] f14658a;

    /* renamed from: b */
    private volatile boolean f14659b;

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: b */
    public void mo26733b() throws ProxyCacheException {
    }

    public ByteArrayCache() {
        this(new byte[0]);
    }

    public ByteArrayCache(byte[] bArr) {
        this.f14658a = (byte[]) C2380n.m26645a(bArr);
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: a */
    public int mo26734a(byte[] bArr, long j, int i) throws ProxyCacheException {
        if (j >= this.f14658a.length) {
            return -1;
        }
        if (j <= 2147483647L) {
            return new ByteArrayInputStream(this.f14658a).read(bArr, (int) j, i);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j);
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: a */
    public long mo26736a() throws ProxyCacheException {
        return this.f14658a.length;
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: a */
    public void mo26735a(byte[] bArr, int i) throws ProxyCacheException {
        C2380n.m26645a(this.f14658a);
        C2380n.m26643a(i >= 0 && i <= bArr.length);
        byte[] copyOf = Arrays.copyOf(this.f14658a, this.f14658a.length + i);
        System.arraycopy(bArr, 0, copyOf, this.f14658a.length, i);
        this.f14658a = copyOf;
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: c */
    public void mo26732c() {
        this.f14659b = true;
    }

    @Override // com.danikula.videocache.AbstractC2372c
    /* renamed from: d */
    public boolean mo26731d() {
        return this.f14659b;
    }
}
