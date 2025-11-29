package com.bumptech.glide.p296t;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.t.h */
/* loaded from: classes.dex */
public class C3936h extends FilterInputStream {

    /* renamed from: a */
    private int f14965a = Integer.MIN_VALUE;

    public C3936h(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: b */
    private long m17433b(long j) {
        int i = this.f14965a;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    /* renamed from: d */
    private void m17434d(long j) {
        int i = this.f14965a;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f14965a = (int) (i - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f14965a;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f14965a = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m17433b(1L) == -1) {
            return -1;
        }
        int read = super.read();
        m17434d(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int m17433b = (int) m17433b(i2);
        if (m17433b == -1) {
            return -1;
        }
        int read = super.read(bArr, i, m17433b);
        m17434d(read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f14965a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long m17433b = m17433b(j);
        if (m17433b == -1) {
            return 0L;
        }
        long skip = super.skip(m17433b);
        m17434d(skip);
        return skip;
    }
}
