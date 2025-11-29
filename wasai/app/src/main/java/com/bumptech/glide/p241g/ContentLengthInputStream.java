package com.bumptech.glide.p241g;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.g.c */
/* loaded from: classes.dex */
public final class ContentLengthInputStream extends FilterInputStream {

    /* renamed from: a */
    private final long f13644a;

    /* renamed from: b */
    private int f13645b;

    /* renamed from: a */
    public static InputStream m11233a(InputStream inputStream, long j) {
        return new ContentLengthInputStream(inputStream, j);
    }

    private ContentLengthInputStream(InputStream inputStream, long j) {
        super(inputStream);
        this.f13644a = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f13644a - this.f13645b, this.in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        m11234a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return m11234a(super.read(bArr, i, i2));
    }

    /* renamed from: a */
    private int m11234a(int i) throws IOException {
        if (i >= 0) {
            this.f13645b += i;
        } else if (this.f13644a - this.f13645b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f13644a + ", but read: " + this.f13645b);
        }
        return i;
    }
}
