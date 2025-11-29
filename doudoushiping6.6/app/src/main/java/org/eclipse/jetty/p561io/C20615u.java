package org.eclipse.jetty.p561io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* renamed from: org.eclipse.jetty.io.u */
/* loaded from: classes.dex */
public class C20615u extends OutputStream {

    /* renamed from: a */
    protected final Writer f64018a;

    /* renamed from: b */
    protected final String f64019b;

    /* renamed from: c */
    private final byte[] f64020c;

    public C20615u(Writer writer, String str) {
        this.f64020c = new byte[1];
        this.f64018a = writer;
        this.f64019b = str;
    }

    public C20615u(Writer writer) {
        this.f64020c = new byte[1];
        this.f64018a = writer;
        this.f64019b = null;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f64018a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f64018a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        String str = this.f64019b;
        if (str == null) {
            this.f64018a.write(new String(bArr));
        } else {
            this.f64018a.write(new String(bArr, str));
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        String str = this.f64019b;
        if (str == null) {
            this.f64018a.write(new String(bArr, i, i2));
        } else {
            this.f64018a.write(new String(bArr, i, i2, str));
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i) throws IOException {
        this.f64020c[0] = (byte) i;
        write(this.f64020c);
    }
}
