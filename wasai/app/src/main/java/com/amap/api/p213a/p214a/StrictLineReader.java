package com.amap.api.p213a.p214a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: com.amap.api.a.a.is */
/* loaded from: classes.dex */
public class StrictLineReader implements Closeable {

    /* renamed from: a */
    private final InputStream f10273a;

    /* renamed from: b */
    private final Charset f10274b;

    /* renamed from: c */
    private byte[] f10275c;

    /* renamed from: d */
    private int f10276d;

    /* renamed from: e */
    private int f10277e;

    public StrictLineReader(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public StrictLineReader(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(C2150it.f10279a)) {
            this.f10273a = inputStream;
            this.f10274b = charset;
            this.f10275c = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f10273a) {
            if (this.f10275c != null) {
                this.f10275c = null;
                this.f10273a.close();
            }
        }
    }

    /* renamed from: a */
    public String m14433a() throws IOException {
        int i;
        int i2;
        synchronized (this.f10273a) {
            if (this.f10275c != null) {
                if (this.f10276d >= this.f10277e) {
                    m14431b();
                }
                for (int i3 = this.f10276d; i3 != this.f10277e; i3++) {
                    if (this.f10275c[i3] == 10) {
                        if (i3 != this.f10276d) {
                            i2 = i3 - 1;
                            if (this.f10275c[i2] == 13) {
                                String str = new String(this.f10275c, this.f10276d, i2 - this.f10276d, this.f10274b.name());
                                this.f10276d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f10275c, this.f10276d, i2 - this.f10276d, this.f10274b.name());
                        this.f10276d = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f10277e - this.f10276d) + 80) { // from class: com.amap.api.a.a.is.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        try {
                            return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, StrictLineReader.this.f10274b.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byteArrayOutputStream.write(this.f10275c, this.f10276d, this.f10277e - this.f10276d);
                    this.f10277e = -1;
                    m14431b();
                    i = this.f10276d;
                    while (i != this.f10277e) {
                        if (this.f10275c[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f10276d) {
                    byteArrayOutputStream.write(this.f10275c, this.f10276d, i - this.f10276d);
                }
                this.f10276d = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    /* renamed from: b */
    private void m14431b() throws IOException {
        InputStream inputStream = this.f10273a;
        byte[] bArr = this.f10275c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f10276d = 0;
            this.f10277e = read;
            return;
        }
        throw new EOFException();
    }
}
