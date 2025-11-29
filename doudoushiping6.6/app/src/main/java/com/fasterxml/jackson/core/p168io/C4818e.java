package com.fasterxml.jackson.core.p168io;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.fasterxml.jackson.core.io.e */
/* loaded from: classes4.dex */
public final class C4818e extends InputStream {

    /* renamed from: a */
    private final C4816c f14389a;

    /* renamed from: b */
    private final InputStream f14390b;

    /* renamed from: c */
    private byte[] f14391c;

    /* renamed from: d */
    private int f14392d;

    /* renamed from: e */
    private final int f14393e;

    public C4818e(C4816c cVar, InputStream inputStream, byte[] bArr, int i, int i2) {
        this.f14389a = cVar;
        this.f14390b = inputStream;
        this.f14391c = bArr;
        this.f14392d = i;
        this.f14393e = i2;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.f14391c != null) {
            return this.f14393e - this.f14392d;
        }
        return this.f14390b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m54083a();
        this.f14390b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        if (this.f14391c == null) {
            this.f14390b.mark(i);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f14391c == null && this.f14390b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.f14391c;
        if (bArr == null) {
            return this.f14390b.read();
        }
        int i = this.f14392d;
        this.f14392d = i + 1;
        int i2 = bArr[i] & 255;
        if (this.f14392d >= this.f14393e) {
            m54083a();
        }
        return i2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f14391c == null) {
            return this.f14390b.read(bArr, i, i2);
        }
        int i3 = this.f14393e - this.f14392d;
        if (i2 > i3) {
            i2 = i3;
        }
        System.arraycopy(this.f14391c, this.f14392d, bArr, i, i2);
        this.f14392d += i2;
        if (this.f14392d >= this.f14393e) {
            m54083a();
        }
        return i2;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        if (this.f14391c == null) {
            this.f14390b.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        long j2;
        if (this.f14391c != null) {
            int i = this.f14393e;
            int i2 = this.f14392d;
            long j3 = i - i2;
            if (j3 > j) {
                this.f14392d = i2 + ((int) j);
                return j;
            }
            m54083a();
            j2 = j3 + 0;
            j -= j3;
        } else {
            j2 = 0;
        }
        return j > 0 ? j2 + this.f14390b.skip(j) : j2;
    }

    /* renamed from: a */
    private void m54083a() {
        byte[] bArr = this.f14391c;
        if (bArr != null) {
            this.f14391c = null;
            C4816c cVar = this.f14389a;
            if (cVar != null) {
                cVar.m54115a(bArr);
            }
        }
    }
}
