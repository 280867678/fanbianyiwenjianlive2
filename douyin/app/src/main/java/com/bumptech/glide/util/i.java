package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: MarkEnforcingInputStream.java */
/* loaded from: classes.dex */
public class i extends FilterInputStream {
    private static final int p0 = Integer.MIN_VALUE;
    private static final int q0 = -1;
    private int o0 = Integer.MIN_VALUE;

    public i(@NonNull InputStream inputStream) {
        super(inputStream);
    }

    private long m(long j) {
        int i = this.o0;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    private void n(long j) {
        int i = this.o0;
        if (i != Integer.MIN_VALUE && j != -1) {
            this.o0 = (int) (i - j);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i = this.o0;
        if (i == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.o0 = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m(1L) == -1) {
            return -1;
        }
        int read = super.read();
        n(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.o0 = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long m = m(j);
        if (m == -1) {
            return 0L;
        }
        long skip = super.skip(m);
        n(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int m = (int) m(i2);
        if (m == -1) {
            return -1;
        }
        int read = super.read(bArr, i, m);
        n(read);
        return read;
    }
}
