package com.bumptech.glide.p300t;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.t.h */
/* loaded from: classes.dex */
public class C4027h extends FilterInputStream {

    /* renamed from: a */
    private int f15144a = Integer.MIN_VALUE;

    public C4027h(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: b */
    private long m13878b(long j) {
        int i = this.f15144a;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    /* renamed from: d */
    private void m13877d(long j) {
        int i = this.f15144a;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f15144a = (int) (i - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f15144a;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f15144a = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m13878b(1L) == -1) {
            return -1;
        }
        int read = super.read();
        m13877d(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int m13878b = (int) m13878b(i2);
        if (m13878b == -1) {
            return -1;
        }
        int read = super.read(bArr, i, m13878b);
        m13877d(read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f15144a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long m13878b = m13878b(j);
        if (m13878b == -1) {
            return 0L;
        }
        long skip = super.skip(m13878b);
        m13877d(skip);
        return skip;
    }
}
