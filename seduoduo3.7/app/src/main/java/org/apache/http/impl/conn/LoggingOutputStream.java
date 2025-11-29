package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class LoggingOutputStream extends OutputStream {

    /* renamed from: a */
    public final OutputStream f43712a;

    /* renamed from: b */
    public final Wire f43713b;

    public LoggingOutputStream(OutputStream outputStream, Wire wire) {
        this.f43712a = outputStream;
        this.f43713b = wire;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.f43712a.close();
        } catch (IOException e) {
            Wire wire = this.f43713b;
            wire.m958b("[close] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f43712a.flush();
        } catch (IOException e) {
            Wire wire = this.f43713b;
            wire.m958b("[flush] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        try {
            this.f43713b.m959b(i);
        } catch (IOException e) {
            Wire wire = this.f43713b;
            wire.m958b("[write] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f43713b.m957b(bArr);
            this.f43712a.write(bArr);
        } catch (IOException e) {
            Wire wire = this.f43713b;
            wire.m958b("[write] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            this.f43713b.m956b(bArr, i, i2);
            this.f43712a.write(bArr, i, i2);
        } catch (IOException e) {
            Wire wire = this.f43713b;
            wire.m958b("[write] I/O error: " + e.getMessage());
            throw e;
        }
    }
}
