package com;

import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: ۢۖۖۢۢۢۖۖۢۢۖۢۖۢۢۢۖۢۢۖۖۢۖۢۢۢۖۢۖۖ */
/* renamed from: com.rW */
/* loaded from: classes6.dex */
public class C11443rW extends FilterInputStream {

    /* renamed from: a */
    public int f39169a = Integer.MIN_VALUE;

    public C11443rW(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f39169a;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    /* renamed from: e */
    public final long m33543e(long j) {
        int i = this.f39169a;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    /* renamed from: f */
    public final void m33542f(long j) {
        int i = this.f39169a;
        if (i != Integer.MIN_VALUE && j != -1) {
            this.f39169a = (int) (i - j);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f39169a = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m33543e(1L) == -1) {
            return -1;
        }
        int read = super.read();
        m33542f(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int e = (int) m33543e(i2);
        if (e == -1) {
            return -1;
        }
        int read = super.read(bArr, i, e);
        m33542f(read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f39169a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long e = m33543e(j);
        if (e == -1) {
            return 0L;
        }
        long skip = super.skip(e);
        m33542f(skip);
        return skip;
    }
}
