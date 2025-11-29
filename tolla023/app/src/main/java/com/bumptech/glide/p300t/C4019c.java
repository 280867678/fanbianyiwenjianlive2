package com.bumptech.glide.p300t;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.t.c */
/* loaded from: classes.dex */
public final class C4019c extends FilterInputStream {

    /* renamed from: a */
    private final long f15130a;

    /* renamed from: b */
    private int f15131b;

    private C4019c(InputStream inputStream, long j) {
        super(inputStream);
        this.f15130a = j;
    }

    /* renamed from: b */
    private int m13897b(int i) {
        if (i >= 0) {
            this.f15131b += i;
        } else if (this.f15130a - this.f15131b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f15130a + ", but read: " + this.f15131b);
        }
        return i;
    }

    /* renamed from: d */
    public static InputStream m13896d(InputStream inputStream, long j) {
        return new C4019c(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f15130a - this.f15131b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        m13897b(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        return m13897b(super.read(bArr, i, i2));
    }
}
