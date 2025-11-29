package com.bumptech.glide.p138a;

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
    private static final byte f12967a = 13;

    /* renamed from: b */
    private static final byte f12968b = 10;

    /* renamed from: c */
    private final InputStream f12969c;

    /* renamed from: d */
    private final Charset f12970d;

    /* renamed from: e */
    private byte[] f12971e;

    /* renamed from: f */
    private int f12972f;

    /* renamed from: g */
    private int f12973g;

    public StrictLineReader(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public StrictLineReader(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(C2025c.f12975a)) {
            this.f12969c = inputStream;
            this.f12970d = charset;
            this.f12971e = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f12969c) {
            if (this.f12971e != null) {
                this.f12971e = null;
                this.f12969c.close();
            }
        }
    }

    /* renamed from: a */
    public String m28673a() throws IOException {
        int i;
        int i2;
        synchronized (this.f12969c) {
            if (this.f12971e != null) {
                if (this.f12972f >= this.f12973g) {
                    m28670c();
                }
                for (int i3 = this.f12972f; i3 != this.f12973g; i3++) {
                    if (this.f12971e[i3] == 10) {
                        if (i3 != this.f12972f) {
                            i2 = i3 - 1;
                            if (this.f12971e[i2] == 13) {
                                String str = new String(this.f12971e, this.f12972f, i2 - this.f12972f, this.f12970d.name());
                                this.f12972f = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f12971e, this.f12972f, i2 - this.f12972f, this.f12970d.name());
                        this.f12972f = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f12973g - this.f12972f) + 80) { // from class: com.bumptech.glide.a.b.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        try {
                            return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, StrictLineReader.this.f12970d.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byteArrayOutputStream.write(this.f12971e, this.f12972f, this.f12973g - this.f12972f);
                    this.f12973g = -1;
                    m28670c();
                    i = this.f12972f;
                    while (i != this.f12973g) {
                        if (this.f12971e[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f12972f) {
                    byteArrayOutputStream.write(this.f12971e, this.f12972f, i - this.f12972f);
                }
                this.f12972f = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    /* renamed from: b */
    public boolean m28671b() {
        return this.f12973g == -1;
    }

    /* renamed from: c */
    private void m28670c() throws IOException {
        InputStream inputStream = this.f12969c;
        byte[] bArr = this.f12971e;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f12972f = 0;
            this.f12973g = read;
            return;
        }
        throw new EOFException();
    }
}
