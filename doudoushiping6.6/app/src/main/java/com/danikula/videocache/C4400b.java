package com.danikula.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* renamed from: com.danikula.videocache.b */
/* loaded from: classes2.dex */
public class C4400b implements AbstractC4439d {

    /* renamed from: a */
    private volatile byte[] f12863a;

    /* renamed from: b */
    private volatile boolean f12864b;

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: b */
    public void mo55783b() throws ProxyCacheException {
    }

    public C4400b() {
        this(new byte[0]);
    }

    public C4400b(byte[] bArr) {
        this.f12863a = (byte[]) C4475o.m55617a(bArr);
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: a */
    public int mo55784a(byte[] bArr, long j, int i) throws ProxyCacheException {
        if (j >= this.f12863a.length) {
            return -1;
        }
        if (j <= 2147483647L) {
            return new ByteArrayInputStream(this.f12863a).read(bArr, (int) j, i);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j);
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: a */
    public long mo55786a() throws ProxyCacheException {
        return this.f12863a.length;
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: a */
    public void mo55785a(byte[] bArr, int i) throws ProxyCacheException {
        C4475o.m55617a(this.f12863a);
        C4475o.m55615a(i >= 0 && i <= bArr.length);
        byte[] copyOf = Arrays.copyOf(this.f12863a, this.f12863a.length + i);
        System.arraycopy(bArr, 0, copyOf, this.f12863a.length, i);
        this.f12863a = copyOf;
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: c */
    public void mo55782c() {
        this.f12864b = true;
    }

    @Override // com.danikula.videocache.AbstractC4439d
    /* renamed from: d */
    public boolean mo55781d() {
        return this.f12864b;
    }
}
