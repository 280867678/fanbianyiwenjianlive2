package com.android.volley.toolbox;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: com.android.volley.toolbox.q */
/* loaded from: classes2.dex */
public class C3152q extends ByteArrayOutputStream {

    /* renamed from: a */
    private static final int f9435a = 256;

    /* renamed from: b */
    private final C3125d f9436b;

    public C3152q(C3125d dVar) {
        this(dVar, 256);
    }

    public C3152q(C3125d dVar, int i) {
        this.f9436b = dVar;
        this.buf = this.f9436b.m61676a(Math.max(i, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f9436b.m61675a(this.buf);
        this.buf = null;
        super.close();
    }

    public void finalize() {
        this.f9436b.m61675a(this.buf);
    }

    /* renamed from: a */
    private void m61593a(int i) {
        if (this.count + i > this.buf.length) {
            byte[] a = this.f9436b.m61676a((this.count + i) * 2);
            System.arraycopy(this.buf, 0, a, 0, this.count);
            this.f9436b.m61675a(this.buf);
            this.buf = a;
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        m61593a(i2);
        super.write(bArr, i, i2);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int i) {
        m61593a(1);
        super.write(i);
    }
}
