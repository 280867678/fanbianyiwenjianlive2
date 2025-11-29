package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class RepeatableFileInputStream extends SdkInputStream {
    private static final Log e = LogFactory.a(RepeatableFileInputStream.class);
    private final File a;
    private FileInputStream b;
    private long c = 0;
    private long d = 0;

    public RepeatableFileInputStream(File file) throws FileNotFoundException {
        this.b = null;
        if (file != null) {
            this.b = new FileInputStream(file);
            this.a = file;
            return;
        }
        throw new IllegalArgumentException("File cannot be null");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        p();
        return this.b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
        p();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        p();
        this.d += this.c;
        this.c = 0L;
        if (e.isDebugEnabled()) {
            e.a("Input stream marked at " + this.d + " bytes");
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // com.amazonaws.internal.SdkInputStream
    public InputStream q() {
        return this.b;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        p();
        int read = this.b.read();
        if (read == -1) {
            return -1;
        }
        this.c++;
        return read;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.b.close();
        p();
        this.b = new FileInputStream(this.a);
        long j = this.d;
        while (j > 0) {
            j -= this.b.skip(j);
        }
        if (e.isDebugEnabled()) {
            Log log = e;
            log.a("Reset to mark point " + this.d + " after returning " + this.c + " bytes");
        }
        this.c = 0L;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        p();
        long skip = this.b.skip(j);
        this.c += skip;
        return skip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        p();
        int read = this.b.read(bArr, i, i2);
        this.c += read;
        return read;
    }
}
