package com.bumptech.glide.p295t;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.t.h */
/* loaded from: classes.dex */
public class C3954h extends FilterInputStream {

    /* renamed from: a */
    private int f14971a = Integer.MIN_VALUE;

    public C3954h(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: b */
    private long m12967b(long j) {
        int i = this.f14971a;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    /* renamed from: d */
    private void m12966d(long j) {
        int i = this.f14971a;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f14971a = (int) (i - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f14971a;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f14971a = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m12967b(1L) == -1) {
            return -1;
        }
        int read = super.read();
        m12966d(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int m12967b = (int) m12967b(i2);
        if (m12967b == -1) {
            return -1;
        }
        int read = super.read(bArr, i, m12967b);
        m12966d(read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f14971a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long m12967b = m12967b(j);
        if (m12967b == -1) {
            return 0L;
        }
        long skip = super.skip(m12967b);
        m12966d(skip);
        return skip;
    }
}
