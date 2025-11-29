package com;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ۢۢۖۢۢۢۢۢۢۢۖۢۖۢۢۢۢۢۢۖۢۖۢۖۖۢۖۢۖۖ */
/* renamed from: com.nY */
/* loaded from: classes6.dex */
public final class C8538nY extends FilterInputStream {

    /* renamed from: a */
    public final long f27546a;

    /* renamed from: b */
    public int f27547b;

    public C8538nY(InputStream inputStream, long j) {
        super(inputStream);
        this.f27546a = j;
    }

    /* renamed from: a */
    public final int m42186a(int i) {
        if (i >= 0) {
            this.f27547b += i;
        } else if (this.f27546a - this.f27547b > 0) {
            StringBuilder a = C7565hQ.m44562a("Failed to read all expected data, expected: ");
            a.append(this.f27546a);
            a.append(", but read: ");
            a.append(this.f27547b);
            throw new IOException(a.toString());
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f27546a - this.f27547b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        m42186a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int read;
        read = super.read(bArr, i, i2);
        m42186a(read);
        return read;
    }
}
