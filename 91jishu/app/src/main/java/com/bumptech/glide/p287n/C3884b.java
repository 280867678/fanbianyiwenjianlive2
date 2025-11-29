package com.bumptech.glide.p287n;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.n.b */
/* loaded from: classes.dex */
class C3884b implements Closeable {

    /* renamed from: a */
    private final InputStream f14773a;

    /* renamed from: b */
    private final Charset f14774b;

    /* renamed from: c */
    private byte[] f14775c;

    /* renamed from: d */
    private int f14776d;

    /* renamed from: e */
    private int f14777e;

    /* renamed from: com.bumptech.glide.n.b$a */
    /* loaded from: classes.dex */
    class C3885a extends ByteArrayOutputStream {
        C3885a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, C3884b.this.f14774b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public C3884b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C3886c.f14779a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f14773a = inputStream;
        this.f14774b = charset;
        this.f14775c = new byte[i];
    }

    public C3884b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* renamed from: d */
    private void m13205d() {
        InputStream inputStream = this.f14773a;
        byte[] bArr = this.f14775c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f14776d = 0;
            this.f14777e = read;
            return;
        }
        throw new EOFException();
    }

    /* renamed from: B */
    public String m13207B() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f14773a) {
            if (this.f14775c != null) {
                if (this.f14776d >= this.f14777e) {
                    m13205d();
                }
                for (int i3 = this.f14776d; i3 != this.f14777e; i3++) {
                    byte[] bArr2 = this.f14775c;
                    if (bArr2[i3] == 10) {
                        if (i3 != this.f14776d) {
                            i2 = i3 - 1;
                            if (bArr2[i2] == 13) {
                                byte[] bArr3 = this.f14775c;
                                int i4 = this.f14776d;
                                String str = new String(bArr3, i4, i2 - i4, this.f14774b.name());
                                this.f14776d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        byte[] bArr32 = this.f14775c;
                        int i42 = this.f14776d;
                        String str2 = new String(bArr32, i42, i2 - i42, this.f14774b.name());
                        this.f14776d = i3 + 1;
                        return str2;
                    }
                }
                C3885a c3885a = new C3885a((this.f14777e - this.f14776d) + 80);
                loop1: while (true) {
                    byte[] bArr4 = this.f14775c;
                    int i5 = this.f14776d;
                    c3885a.write(bArr4, i5, this.f14777e - i5);
                    this.f14777e = -1;
                    m13205d();
                    i = this.f14776d;
                    while (i != this.f14777e) {
                        bArr = this.f14775c;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f14776d;
                if (i != i6) {
                    c3885a.write(bArr, i6, i - i6);
                }
                this.f14776d = i + 1;
                return c3885a.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f14773a) {
            if (this.f14775c != null) {
                this.f14775c = null;
                this.f14773a.close();
            }
        }
    }

    /* renamed from: l */
    public boolean m13204l() {
        return this.f14777e == -1;
    }
}
