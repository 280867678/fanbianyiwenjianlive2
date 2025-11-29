package com.p232b;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StrictLineReader.java */
/* renamed from: com.b.al */
/* loaded from: classes.dex */
public final class C2535al implements Closeable {

    /* renamed from: a */
    private final InputStream f12479a;

    /* renamed from: b */
    private final Charset f12480b;

    /* renamed from: c */
    private byte[] f12481c;

    /* renamed from: d */
    private int f12482d;

    /* renamed from: e */
    private int f12483e;

    public C2535al(InputStream inputStream, Charset charset) {
        this(inputStream, charset, (byte) 0);
    }

    private C2535al(InputStream inputStream, Charset charset, byte b) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (charset.equals(C2537am.f12485a)) {
            this.f12479a = inputStream;
            this.f12480b = charset;
            this.f12481c = new byte[8192];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    /* renamed from: b */
    private void m12473b() throws IOException {
        InputStream inputStream = this.f12479a;
        byte[] bArr = this.f12481c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f12482d = 0;
            this.f12483e = read;
            return;
        }
        throw new EOFException();
    }

    /* renamed from: a */
    public final String m12475a() throws IOException {
        int i;
        int i2;
        synchronized (this.f12479a) {
            if (this.f12481c != null) {
                if (this.f12482d >= this.f12483e) {
                    m12473b();
                }
                for (int i3 = this.f12482d; i3 != this.f12483e; i3++) {
                    if (this.f12481c[i3] == 10) {
                        if (i3 != this.f12482d) {
                            i2 = i3 - 1;
                            if (this.f12481c[i2] == 13) {
                                String str = new String(this.f12481c, this.f12482d, i2 - this.f12482d, this.f12480b.name());
                                this.f12482d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        String str2 = new String(this.f12481c, this.f12482d, i2 - this.f12482d, this.f12480b.name());
                        this.f12482d = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f12483e - this.f12482d) + 80) { // from class: com.b.al.1
                    @Override // java.io.ByteArrayOutputStream
                    public final String toString() {
                        try {
                            return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, C2535al.this.f12480b.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byteArrayOutputStream.write(this.f12481c, this.f12482d, this.f12483e - this.f12482d);
                    this.f12483e = -1;
                    m12473b();
                    i = this.f12482d;
                    while (i != this.f12483e) {
                        if (this.f12481c[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                if (i != this.f12482d) {
                    byteArrayOutputStream.write(this.f12481c, this.f12482d, i - this.f12482d);
                }
                this.f12482d = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.f12479a) {
            if (this.f12481c != null) {
                this.f12481c = null;
                this.f12479a.close();
            }
        }
    }
}
