package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class LoggingInputStream extends InputStream {

    /* renamed from: a */
    public final InputStream f43707a;

    /* renamed from: b */
    public final Wire f43708b;

    public LoggingInputStream(InputStream inputStream, Wire wire) {
        this.f43707a = inputStream;
        this.f43708b = wire;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f43707a.available();
        } catch (IOException e) {
            Wire wire = this.f43708b;
            wire.m963a("[available] I/O error : " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.f43707a.close();
        } catch (IOException e) {
            Wire wire = this.f43708b;
            wire.m963a("[close] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        super.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int read = this.f43707a.read();
            if (read == -1) {
                this.f43708b.m963a("end of stream");
            } else {
                this.f43708b.m964a(read);
            }
            return read;
        } catch (IOException e) {
            Wire wire = this.f43708b;
            wire.m963a("[read] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        super.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return super.skip(j);
        } catch (IOException e) {
            Wire wire = this.f43708b;
            wire.m963a("[skip] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int read = this.f43707a.read(bArr);
            if (read == -1) {
                this.f43708b.m963a("end of stream");
            } else if (read > 0) {
                this.f43708b.m960a(bArr, 0, read);
            }
            return read;
        } catch (IOException e) {
            Wire wire = this.f43708b;
            wire.m963a("[read] I/O error: " + e.getMessage());
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int read = this.f43707a.read(bArr, i, i2);
            if (read == -1) {
                this.f43708b.m963a("end of stream");
            } else if (read > 0) {
                this.f43708b.m960a(bArr, i, read);
            }
            return read;
        } catch (IOException e) {
            Wire wire = this.f43708b;
            wire.m963a("[read] I/O error: " + e.getMessage());
            throw e;
        }
    }
}
