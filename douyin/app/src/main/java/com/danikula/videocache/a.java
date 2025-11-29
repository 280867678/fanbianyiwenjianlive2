package com.danikula.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* compiled from: ByteArrayCache.java */
/* loaded from: classes.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private volatile byte[] f4326a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f4327b;

    public a() {
        this(new byte[0]);
    }

    @Override // com.danikula.videocache.c
    public boolean Q() {
        return this.f4327b;
    }

    @Override // com.danikula.videocache.c
    public void S() {
        this.f4327b = true;
    }

    @Override // com.danikula.videocache.c
    public int a(byte[] bArr, long j, int i) throws ProxyCacheException {
        if (j >= this.f4326a.length) {
            return -1;
        }
        if (j <= 2147483647L) {
            return new ByteArrayInputStream(this.f4326a).read(bArr, (int) j, i);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j);
    }

    @Override // com.danikula.videocache.c
    public long available() throws ProxyCacheException {
        return this.f4326a.length;
    }

    @Override // com.danikula.videocache.c
    public void close() throws ProxyCacheException {
    }

    public a(byte[] bArr) {
        this.f4326a = (byte[]) n.a(bArr);
    }

    @Override // com.danikula.videocache.c
    public void a(byte[] bArr, int i) throws ProxyCacheException {
        n.a(this.f4326a);
        n.a(i >= 0 && i <= bArr.length);
        byte[] copyOf = Arrays.copyOf(this.f4326a, this.f4326a.length + i);
        System.arraycopy(bArr, 0, copyOf, this.f4326a.length, i);
        this.f4326a = copyOf;
    }
}
