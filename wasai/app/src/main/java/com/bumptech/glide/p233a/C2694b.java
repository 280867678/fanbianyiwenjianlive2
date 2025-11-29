package com.bumptech.glide.p233a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StrictLineReader.java */
/* renamed from: com.bumptech.glide.a.b */
/* loaded from: classes.dex */
class C2694b implements Closeable {

    /* renamed from: a */
    private final InputStream f13395a;

    /* renamed from: b */
    private final Charset f13396b;

    /* renamed from: c */
    private byte[] f13397c;

    /* renamed from: d */
    private int f13398d;

    /* renamed from: e */
    private int f13399e;

    public C2694b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public C2694b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(C2696c.f13401a)) {
            this.f13395a = inputStream;
            this.f13396b = charset;
            this.f13397c = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f13395a) {
            if (this.f13397c != null) {
                this.f13397c = null;
                this.f13395a.close();
            }
        }
    }

    /* renamed from: a */
    public String m11530a() throws IOException {
        int i;
        int i2;
        synchronized (this.f13395a) {
            if (this.f13397c != null) {
                if (this.f13398d >= this.f13399e) {
                    m11527c();
                }
                for (int i3 = this.f13398d; i3 != this.f13399e; i3++) {
                    if (this.f13397c[i3] == 10) {
                        if (i3 != this.f13398d) {
                            i2 = i3 - 1;
                            if (this.f13397c[i2] == 13) {
                                String str = new String(this.f13397c, this.f13398d, i2 - this.f13398d, this.f13396b.name());
                                this.f13398d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f13397c, this.f13398d, i2 - this.f13398d, this.f13396b.name());
                        this.f13398d = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f13399e - this.f13398d) + 80) { // from class: com.bumptech.glide.a.b.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        try {
                            return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, C2694b.this.f13396b.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byteArrayOutputStream.write(this.f13397c, this.f13398d, this.f13399e - this.f13398d);
                    this.f13399e = -1;
                    m11527c();
                    i = this.f13398d;
                    while (i != this.f13399e) {
                        if (this.f13397c[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f13398d) {
                    byteArrayOutputStream.write(this.f13397c, this.f13398d, i - this.f13398d);
                }
                this.f13398d = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    /* renamed from: b */
    public boolean m11528b() {
        return this.f13399e == -1;
    }

    /* renamed from: c */
    private void m11527c() throws IOException {
        InputStream inputStream = this.f13395a;
        byte[] bArr = this.f13397c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f13398d = 0;
            this.f13399e = read;
            return;
        }
        throw new EOFException();
    }
}
