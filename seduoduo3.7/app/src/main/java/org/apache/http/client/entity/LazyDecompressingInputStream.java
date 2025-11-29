package org.apache.http.client.entity;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class LazyDecompressingInputStream extends InputStream {

    /* renamed from: a */
    public final InputStream f42670a;

    /* renamed from: b */
    public final InputStreamFactory f42671b;

    /* renamed from: c */
    public InputStream f42672c;

    public LazyDecompressingInputStream(InputStream inputStream, InputStreamFactory inputStreamFactory) {
        this.f42670a = inputStream;
        this.f42671b = inputStreamFactory;
    }

    /* renamed from: a */
    public final void m2016a() throws IOException {
        if (this.f42672c == null) {
            this.f42672c = this.f42671b.mo2017a(this.f42670a);
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        m2016a();
        return this.f42672c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            if (this.f42672c != null) {
                this.f42672c.close();
            }
        } finally {
            this.f42670a.close();
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        m2016a();
        return this.f42672c.read();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        m2016a();
        return this.f42672c.skip(j);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        m2016a();
        return this.f42672c.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m2016a();
        return this.f42672c.read(bArr, i, i2);
    }
}
