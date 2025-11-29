package com.p271e.p272a;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.e.a.n */
/* loaded from: classes.dex */
final class MarkableInputStream extends InputStream {

    /* renamed from: a */
    private final InputStream f14689a;

    /* renamed from: b */
    private long f14690b;

    /* renamed from: c */
    private long f14691c;

    /* renamed from: d */
    private long f14692d;

    /* renamed from: e */
    private long f14693e;

    public MarkableInputStream(InputStream inputStream) {
        this(inputStream, 4096);
    }

    public MarkableInputStream(InputStream inputStream, int i) {
        this.f14693e = -1L;
        this.f14689a = !inputStream.markSupported() ? new BufferedInputStream(inputStream, i) : inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f14693e = m10114a(i);
    }

    /* renamed from: a */
    public long m10114a(int i) {
        long j = this.f14690b + i;
        if (this.f14692d < j) {
            m10111b(j);
        }
        return this.f14690b;
    }

    /* renamed from: b */
    private void m10111b(long j) {
        try {
            if (this.f14691c >= this.f14690b || this.f14690b > this.f14692d) {
                this.f14691c = this.f14690b;
                this.f14689a.mark((int) (j - this.f14690b));
            } else {
                this.f14689a.reset();
                this.f14689a.mark((int) (j - this.f14691c));
                m10112a(this.f14691c, this.f14690b);
            }
            this.f14692d = j;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to mark: " + e);
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        m10113a(this.f14693e);
    }

    /* renamed from: a */
    public void m10113a(long j) throws IOException {
        if (this.f14690b > this.f14692d || j < this.f14691c) {
            throw new IOException("Cannot reset");
        }
        this.f14689a.reset();
        m10112a(this.f14691c, j);
        this.f14690b = j;
    }

    /* renamed from: a */
    private void m10112a(long j, long j2) throws IOException {
        while (j < j2) {
            long skip = this.f14689a.skip(j2 - j);
            if (skip == 0) {
                if (read() != -1) {
                    skip = 1;
                } else {
                    return;
                }
            }
            j += skip;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int read = this.f14689a.read();
        if (read != -1) {
            this.f14690b++;
        }
        return read;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int read = this.f14689a.read(bArr);
        if (read != -1) {
            this.f14690b += read;
        }
        return read;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = this.f14689a.read(bArr, i, i2);
        if (read != -1) {
            this.f14690b += read;
        }
        return read;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        long skip = this.f14689a.skip(j);
        this.f14690b += skip;
        return skip;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f14689a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f14689a.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f14689a.markSupported();
    }
}
