package com.bumptech.glide.p296t;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.t.c */
/* loaded from: classes.dex */
public final class C3928c extends FilterInputStream {

    /* renamed from: a */
    private final long f14951a;

    /* renamed from: b */
    private int f14952b;

    private C3928c(InputStream inputStream, long j) {
        super(inputStream);
        this.f14951a = j;
    }

    /* renamed from: b */
    private int m17414b(int i) {
        if (i >= 0) {
            this.f14952b += i;
        } else if (this.f14951a - this.f14952b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f14951a + ", but read: " + this.f14952b);
        }
        return i;
    }

    /* renamed from: d */
    public static InputStream m17415d(InputStream inputStream, long j) {
        return new C3928c(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f14951a - this.f14952b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        m17414b(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        return m17414b(super.read(bArr, i, i2));
    }
}
