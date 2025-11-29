package org.apache.http.client.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* loaded from: classes3.dex */
public class DeflateInputStream extends InputStream {

    /* renamed from: a */
    public final InputStream f42667a;

    /* loaded from: classes3.dex */
    static class DeflateStream extends InflaterInputStream {
        public boolean closed = false;

        public DeflateStream(InputStream inputStream, Inflater inflater) {
            super(inputStream, inflater);
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.closed) {
                this.closed = true;
                ((InflaterInputStream) this).inf.end();
                super.close();
            }
        }
    }

    public DeflateInputStream(InputStream inputStream) throws IOException {
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 2);
        int read = pushbackInputStream.read();
        int read2 = pushbackInputStream.read();
        if (read == -1 || read2 == -1) {
            throw new ZipException("Unexpected end of stream");
        }
        pushbackInputStream.unread(read2);
        pushbackInputStream.unread(read);
        boolean z = true;
        int i = read & 255;
        int i2 = (i >> 4) & 15;
        int i3 = read2 & 255;
        if ((i & 15) == 8 && i2 <= 7 && ((i << 8) | i3) % 31 == 0) {
            z = false;
        }
        this.f42667a = new DeflateStream(pushbackInputStream, new Inflater(z));
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f42667a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42667a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f42667a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f42667a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.f42667a.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f42667a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        return this.f42667a.skip(j);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return this.f42667a.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.f42667a.read(bArr, i, i2);
    }
}
