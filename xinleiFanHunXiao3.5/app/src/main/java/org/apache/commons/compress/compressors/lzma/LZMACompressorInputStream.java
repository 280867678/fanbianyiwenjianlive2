package org.apache.commons.compress.compressors.lzma;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.tukaani.xz.LZMAInputStream;

/* loaded from: classes12.dex */
public class LZMACompressorInputStream extends CompressorInputStream {

    /* renamed from: in */
    private final InputStream f4558in;

    public LZMACompressorInputStream(InputStream inputStream) throws IOException {
        this.f4558in = new LZMAInputStream(inputStream);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int read = this.f4558in.read();
        count(read == -1 ? 0 : 1);
        return read;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = this.f4558in.read(bArr, i, i2);
        count(read);
        return read;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        return this.f4558in.skip(j);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f4558in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4558in.close();
    }
}
