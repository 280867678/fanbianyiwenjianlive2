package com.amap.api.p215b.p216a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StrictLineReader.java */
/* renamed from: com.amap.api.b.a.be */
/* loaded from: classes.dex */
public class C2274be implements Closeable {

    /* renamed from: a */
    private final InputStream f11128a;

    /* renamed from: b */
    private final Charset f11129b;

    /* renamed from: c */
    private byte[] f11130c;

    /* renamed from: d */
    private int f11131d;

    /* renamed from: e */
    private int f11132e;

    public C2274be(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public C2274be(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(C2276bf.f11134a)) {
            this.f11128a = inputStream;
            this.f11129b = charset;
            this.f11130c = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f11128a) {
            if (this.f11130c != null) {
                this.f11130c = null;
                this.f11128a.close();
            }
        }
    }

    /* renamed from: a */
    public String m13435a() throws IOException {
        int i;
        int i2;
        synchronized (this.f11128a) {
            if (this.f11130c != null) {
                if (this.f11131d >= this.f11132e) {
                    m13433b();
                }
                for (int i3 = this.f11131d; i3 != this.f11132e; i3++) {
                    if (this.f11130c[i3] == 10) {
                        if (i3 != this.f11131d) {
                            i2 = i3 - 1;
                            if (this.f11130c[i2] == 13) {
                                String str = new String(this.f11130c, this.f11131d, i2 - this.f11131d, this.f11129b.name());
                                this.f11131d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f11130c, this.f11131d, i2 - this.f11131d, this.f11129b.name());
                        this.f11131d = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f11132e - this.f11131d) + 80) { // from class: com.amap.api.b.a.be.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        try {
                            return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, C2274be.this.f11129b.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byteArrayOutputStream.write(this.f11130c, this.f11131d, this.f11132e - this.f11131d);
                    this.f11132e = -1;
                    m13433b();
                    i = this.f11131d;
                    while (i != this.f11132e) {
                        if (this.f11130c[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f11131d) {
                    byteArrayOutputStream.write(this.f11130c, this.f11131d, i - this.f11131d);
                }
                this.f11131d = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    /* renamed from: b */
    private void m13433b() throws IOException {
        InputStream inputStream = this.f11128a;
        byte[] bArr = this.f11130c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f11131d = 0;
            this.f11132e = read;
            return;
        }
        throw new EOFException();
    }
}
