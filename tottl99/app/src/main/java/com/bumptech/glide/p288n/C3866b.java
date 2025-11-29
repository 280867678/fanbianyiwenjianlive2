package com.bumptech.glide.p288n;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.n.b */
/* loaded from: classes.dex */
class C3866b implements Closeable {

    /* renamed from: a */
    private final InputStream f14767a;

    /* renamed from: b */
    private final Charset f14768b;

    /* renamed from: c */
    private byte[] f14769c;

    /* renamed from: d */
    private int f14770d;

    /* renamed from: e */
    private int f14771e;

    /* renamed from: com.bumptech.glide.n.b$a */
    /* loaded from: classes.dex */
    class C3867a extends ByteArrayOutputStream {
        C3867a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, C3866b.this.f14768b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public C3866b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C3868c.f14773a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f14767a = inputStream;
        this.f14768b = charset;
        this.f14769c = new byte[i];
    }

    public C3866b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* renamed from: d */
    private void m17097d() {
        InputStream inputStream = this.f14767a;
        byte[] bArr = this.f14769c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f14770d = 0;
            this.f14771e = read;
            return;
        }
        throw new EOFException();
    }

    /* renamed from: B */
    public String mo13565B() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f14767a) {
            if (this.f14769c != null) {
                if (this.f14770d >= this.f14771e) {
                    m17097d();
                }
                for (int i3 = this.f14770d; i3 != this.f14771e; i3++) {
                    byte[] bArr2 = this.f14769c;
                    if (bArr2[i3] == 10) {
                        if (i3 != this.f14770d) {
                            i2 = i3 - 1;
                            if (bArr2[i2] == 13) {
                                byte[] bArr3 = this.f14769c;
                                int i4 = this.f14770d;
                                String str = new String(bArr3, i4, i2 - i4, this.f14768b.name());
                                this.f14770d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        byte[] bArr32 = this.f14769c;
                        int i42 = this.f14770d;
                        String str2 = new String(bArr32, i42, i2 - i42, this.f14768b.name());
                        this.f14770d = i3 + 1;
                        return str2;
                    }
                }
                C3867a c3867a = new C3867a((this.f14771e - this.f14770d) + 80);
                loop1: while (true) {
                    byte[] bArr4 = this.f14769c;
                    int i5 = this.f14770d;
                    c3867a.write(bArr4, i5, this.f14771e - i5);
                    this.f14771e = -1;
                    m17097d();
                    i = this.f14770d;
                    while (i != this.f14771e) {
                        bArr = this.f14769c;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f14770d;
                if (i != i6) {
                    c3867a.write(bArr, i6, i - i6);
                }
                this.f14770d = i + 1;
                return c3867a.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f14767a) {
            if (this.f14769c != null) {
                this.f14769c = null;
                this.f14767a.close();
            }
        }
    }

    /* renamed from: l */
    public boolean mo13567l() {
        return this.f14771e == -1;
    }
}
