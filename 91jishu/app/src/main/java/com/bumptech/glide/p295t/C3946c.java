package com.bumptech.glide.p295t;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.t.c */
/* loaded from: classes.dex */
public final class C3946c extends FilterInputStream {

    /* renamed from: a */
    private final long f14957a;

    /* renamed from: b */
    private int f14958b;

    private C3946c(InputStream inputStream, long j) {
        super(inputStream);
        this.f14957a = j;
    }

    /* renamed from: b */
    private int m12986b(int i) {
        if (i >= 0) {
            this.f14958b += i;
        } else if (this.f14957a - this.f14958b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f14957a + ", but read: " + this.f14958b);
        }
        return i;
    }

    /* renamed from: d */
    public static InputStream m12985d(InputStream inputStream, long j) {
        return new C3946c(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f14957a - this.f14958b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        m12986b(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        return m12986b(super.read(bArr, i, i2));
    }
}
