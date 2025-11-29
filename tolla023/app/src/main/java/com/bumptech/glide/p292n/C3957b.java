package com.bumptech.glide.p292n;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.n.b */
/* loaded from: classes.dex */
class C3957b implements Closeable {

    /* renamed from: a */
    private final InputStream f14946a;

    /* renamed from: b */
    private final Charset f14947b;

    /* renamed from: c */
    private byte[] f14948c;

    /* renamed from: d */
    private int f14949d;

    /* renamed from: e */
    private int f14950e;

    /* renamed from: com.bumptech.glide.n.b$a */
    /* loaded from: classes.dex */
    class C3958a extends ByteArrayOutputStream {
        C3958a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, C3957b.this.f14947b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public C3957b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C3959c.f14952a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f14946a = inputStream;
        this.f14947b = charset;
        this.f14948c = new byte[i];
    }

    public C3957b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* renamed from: d */
    private void m14116d() {
        InputStream inputStream = this.f14946a;
        byte[] bArr = this.f14948c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f14949d = 0;
            this.f14950e = read;
            return;
        }
        throw new EOFException();
    }

    /* renamed from: D */
    public String m14118D() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f14946a) {
            if (this.f14948c != null) {
                if (this.f14949d >= this.f14950e) {
                    m14116d();
                }
                for (int i3 = this.f14949d; i3 != this.f14950e; i3++) {
                    byte[] bArr2 = this.f14948c;
                    if (bArr2[i3] == 10) {
                        if (i3 != this.f14949d) {
                            i2 = i3 - 1;
                            if (bArr2[i2] == 13) {
                                byte[] bArr3 = this.f14948c;
                                int i4 = this.f14949d;
                                String str = new String(bArr3, i4, i2 - i4, this.f14947b.name());
                                this.f14949d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        byte[] bArr32 = this.f14948c;
                        int i42 = this.f14949d;
                        String str2 = new String(bArr32, i42, i2 - i42, this.f14947b.name());
                        this.f14949d = i3 + 1;
                        return str2;
                    }
                }
                C3958a c3958a = new C3958a((this.f14950e - this.f14949d) + 80);
                loop1: while (true) {
                    byte[] bArr4 = this.f14948c;
                    int i5 = this.f14949d;
                    c3958a.write(bArr4, i5, this.f14950e - i5);
                    this.f14950e = -1;
                    m14116d();
                    i = this.f14949d;
                    while (i != this.f14950e) {
                        bArr = this.f14948c;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f14949d;
                if (i != i6) {
                    c3958a.write(bArr, i6, i - i6);
                }
                this.f14949d = i + 1;
                return c3958a.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f14946a) {
            if (this.f14948c != null) {
                this.f14948c = null;
                this.f14946a.close();
            }
        }
    }

    /* renamed from: n */
    public boolean m14115n() {
        return this.f14950e == -1;
    }
}
