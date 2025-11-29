package com.amazonaws.services.p092s3.internal;

import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.internal.RepeatableFileInputStream */
/* loaded from: classes2.dex */
public class RepeatableFileInputStream extends SdkInputStream {

    /* renamed from: a */
    private static final Log f8414a = LogFactory.m65836a("RepeatableFIS");

    /* renamed from: b */
    private final File f8415b;

    /* renamed from: c */
    private FileInputStream f8416c;

    /* renamed from: d */
    private long f8417d = 0;

    /* renamed from: e */
    private long f8418e = 0;

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public RepeatableFileInputStream(File file) throws FileNotFoundException {
        this.f8416c = null;
        if (file != null) {
            this.f8416c = new FileInputStream(file);
            this.f8415b = file;
            return;
        }
        throw new IllegalArgumentException("File cannot be null");
    }

    /* renamed from: b */
    public File m63285b() {
        return this.f8415b;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f8416c.close();
        m65898e();
        this.f8416c = new FileInputStream(this.f8415b);
        long j = this.f8418e;
        while (j > 0) {
            j -= this.f8416c.skip(j);
        }
        if (f8414a.mo65855a()) {
            Log log = f8414a;
            log.mo65850b("Reset to mark point " + this.f8418e + " after returning " + this.f8417d + " bytes");
        }
        this.f8417d = 0L;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        m65898e();
        this.f8418e += this.f8417d;
        this.f8417d = 0L;
        if (f8414a.mo65855a()) {
            f8414a.mo65850b("Input stream marked at " + this.f8418e + " bytes");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        m65898e();
        return this.f8416c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f8416c.close();
        m65898e();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        m65898e();
        int read = this.f8416c.read();
        if (read == -1) {
            return -1;
        }
        this.f8417d++;
        return read;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        m65898e();
        long skip = this.f8416c.skip(j);
        this.f8417d += skip;
        return skip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m65898e();
        int read = this.f8416c.read(bArr, i, i2);
        this.f8417d += read;
        return read;
    }

    @Override // com.amazonaws.internal.SdkInputStream
    /* renamed from: a */
    public InputStream mo63227a() {
        return this.f8416c;
    }
}
