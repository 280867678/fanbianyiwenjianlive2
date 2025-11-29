package com.bumptech.glide.p131a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.a.b */
/* loaded from: classes.dex */
class StrictLineReader implements Closeable {

    /* renamed from: a */
    private static final byte f11223a = 13;

    /* renamed from: b */
    private static final byte f11224b = 10;

    /* renamed from: c */
    private final InputStream f11225c;

    /* renamed from: d */
    private final Charset f11226d;

    /* renamed from: e */
    private byte[] f11227e;

    /* renamed from: f */
    private int f11228f;

    /* renamed from: g */
    private int f11229g;

    public StrictLineReader(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public StrictLineReader(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(C1741c.f11231a)) {
            this.f11225c = inputStream;
            this.f11226d = charset;
            this.f11227e = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f11225c) {
            if (this.f11227e != null) {
                this.f11227e = null;
                this.f11225c.close();
            }
        }
    }

    /* renamed from: a */
    public String m25540a() throws IOException {
        int i;
        int i2;
        synchronized (this.f11225c) {
            if (this.f11227e != null) {
                if (this.f11228f >= this.f11229g) {
                    m25537c();
                }
                for (int i3 = this.f11228f; i3 != this.f11229g; i3++) {
                    if (this.f11227e[i3] == 10) {
                        if (i3 != this.f11228f) {
                            i2 = i3 - 1;
                            if (this.f11227e[i2] == 13) {
                                String str = new String(this.f11227e, this.f11228f, i2 - this.f11228f, this.f11226d.name());
                                this.f11228f = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f11227e, this.f11228f, i2 - this.f11228f, this.f11226d.name());
                        this.f11228f = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f11229g - this.f11228f) + 80) { // from class: com.bumptech.glide.a.b.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        try {
                            return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, StrictLineReader.this.f11226d.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byteArrayOutputStream.write(this.f11227e, this.f11228f, this.f11229g - this.f11228f);
                    this.f11229g = -1;
                    m25537c();
                    i = this.f11228f;
                    while (i != this.f11229g) {
                        if (this.f11227e[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f11228f) {
                    byteArrayOutputStream.write(this.f11227e, this.f11228f, i - this.f11228f);
                }
                this.f11228f = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    /* renamed from: b */
    public boolean m25538b() {
        return this.f11229g == -1;
    }

    /* renamed from: c */
    private void m25537c() throws IOException {
        InputStream inputStream = this.f11225c;
        byte[] bArr = this.f11227e;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f11228f = 0;
            this.f11229g = read;
            return;
        }
        throw new EOFException();
    }
}
