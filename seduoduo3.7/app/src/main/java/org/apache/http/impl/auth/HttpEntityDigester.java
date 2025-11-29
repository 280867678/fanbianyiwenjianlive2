package org.apache.http.impl.auth;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public class HttpEntityDigester extends OutputStream {

    /* renamed from: a */
    public final MessageDigest f43102a;

    /* renamed from: b */
    public boolean f43103b;

    /* renamed from: c */
    public byte[] f43104c;

    public HttpEntityDigester(MessageDigest messageDigest) {
        this.f43102a = messageDigest;
        this.f43102a.reset();
    }

    /* renamed from: a */
    public byte[] m1641a() {
        return this.f43104c;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f43103b) {
            this.f43103b = true;
            this.f43104c = this.f43102a.digest();
            super.close();
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (!this.f43103b) {
            this.f43102a.update((byte) i);
            return;
        }
        throw new IOException("Stream has been already closed");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f43103b) {
            this.f43102a.update(bArr, i, i2);
            return;
        }
        throw new IOException("Stream has been already closed");
    }
}
