package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.util.i */
/* loaded from: classes.dex */
public class MarkEnforcingInputStream extends FilterInputStream {

    /* renamed from: a */
    private static final int f12615a = Integer.MIN_VALUE;

    /* renamed from: b */
    private static final int f12616b = -1;

    /* renamed from: c */
    private int f12617c = Integer.MIN_VALUE;

    public MarkEnforcingInputStream(@NonNull InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f12617c = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m24193a(1L) == -1) {
            return -1;
        }
        int read = super.read();
        m24192b(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int a = (int) m24193a(i2);
        if (a == -1) {
            return -1;
        }
        int read = super.read(bArr, i, a);
        m24192b(read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f12617c = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long a = m24193a(j);
        if (a == -1) {
            return 0L;
        }
        long skip = super.skip(a);
        m24192b(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i = this.f12617c;
        if (i == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i, super.available());
    }

    /* renamed from: a */
    private long m24193a(long j) {
        int i = this.f12617c;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    /* renamed from: b */
    private void m24192b(long j) {
        int i = this.f12617c;
        if (i != Integer.MIN_VALUE && j != -1) {
            this.f12617c = (int) (i - j);
        }
    }
}
