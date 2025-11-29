package com.bumptech.glide.load.p280q.p281d;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.x */
/* loaded from: classes.dex */
public class C3811x extends FilterInputStream {

    /* renamed from: a */
    private volatile byte[] f14622a;

    /* renamed from: b */
    private int f14623b;

    /* renamed from: c */
    private int f14624c;

    /* renamed from: d */
    private int f14625d;

    /* renamed from: e */
    private int f14626e;

    /* renamed from: f */
    private final AbstractC3554b f14627f;

    /* renamed from: com.bumptech.glide.load.q.d.x$a */
    /* loaded from: classes.dex */
    static class C3812a extends IOException {
        C3812a(String str) {
            super(str);
        }
    }

    public C3811x(InputStream inputStream, AbstractC3554b abstractC3554b) {
        this(inputStream, abstractC3554b, BufferedRandomAccessFile.BuffSz_);
    }

    C3811x(InputStream inputStream, AbstractC3554b abstractC3554b, int i) {
        super(inputStream);
        this.f14625d = -1;
        this.f14627f = abstractC3554b;
        this.f14622a = (byte[]) abstractC3554b.mo13886e(i, byte[].class);
    }

    /* renamed from: B */
    private static IOException m13432B() {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: b */
    private int m13431b(InputStream inputStream, byte[] bArr) {
        int i = this.f14625d;
        if (i != -1) {
            int i2 = this.f14626e - i;
            int i3 = this.f14624c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f14623b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f14627f.mo13886e(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f14622a = bArr2;
                    this.f14627f.put(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f14626e - this.f14625d;
                this.f14626e = i4;
                this.f14625d = 0;
                this.f14623b = 0;
                int read = inputStream.read(bArr, i4, bArr.length - i4);
                int i5 = this.f14626e;
                if (read > 0) {
                    i5 += read;
                }
                this.f14623b = i5;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f14625d = -1;
            this.f14626e = 0;
            this.f14623b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f14622a == null || inputStream == null) {
            throw m13432B();
        }
        return (this.f14623b - this.f14626e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f14622a != null) {
            this.f14627f.put(this.f14622a);
            this.f14622a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: d */
    public synchronized void m13430d() {
        this.f14624c = this.f14622a.length;
    }

    /* renamed from: l */
    public synchronized void m13429l() {
        if (this.f14622a != null) {
            this.f14627f.put(this.f14622a);
            this.f14622a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f14624c = Math.max(this.f14624c, i);
        this.f14625d = this.f14626e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f14622a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m13432B();
        }
        if (this.f14626e >= this.f14623b && m13431b(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f14622a && (bArr = this.f14622a) == null) {
            throw m13432B();
        }
        int i = this.f14623b;
        int i2 = this.f14626e;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f14626e = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.f14622a;
        if (bArr2 != null) {
            if (i2 == 0) {
                return 0;
            }
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream == null) {
                throw m13432B();
            }
            int i5 = this.f14626e;
            int i6 = this.f14623b;
            if (i5 < i6) {
                int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.f14626e += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                int i8 = -1;
                if (this.f14625d == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        if (i3 != i2) {
                            i8 = i2 - i3;
                        }
                        return i8;
                    }
                } else if (m13431b(inputStream, bArr2) == -1) {
                    if (i3 != i2) {
                        i8 = i2 - i3;
                    }
                    return i8;
                } else {
                    if (bArr2 != this.f14622a && (bArr2 = this.f14622a) == null) {
                        throw m13432B();
                    }
                    int i9 = this.f14623b;
                    int i10 = this.f14626e;
                    i4 = i9 - i10 >= i3 ? i3 : i9 - i10;
                    System.arraycopy(bArr2, i10, bArr, i, i4);
                    this.f14626e += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        } else {
            throw m13432B();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f14622a == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f14625d;
        if (-1 == i) {
            throw new C3812a("Mark has been invalidated, pos: " + this.f14626e + " markLimit: " + this.f14624c);
        }
        this.f14626e = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f14622a;
        if (bArr == null) {
            throw m13432B();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m13432B();
        }
        int i = this.f14623b;
        int i2 = this.f14626e;
        if (i - i2 >= j) {
            this.f14626e = (int) (i2 + j);
            return j;
        }
        long j2 = i - i2;
        this.f14626e = i;
        if (this.f14625d == -1 || j > this.f14624c) {
            long skip = inputStream.skip(j - j2);
            if (skip > 0) {
                this.f14625d = -1;
            }
            return j2 + skip;
        } else if (m13431b(inputStream, bArr) == -1) {
            return j2;
        } else {
            int i3 = this.f14623b;
            int i4 = this.f14626e;
            if (i3 - i4 >= j - j2) {
                this.f14626e = (int) ((i4 + j) - j2);
                return j;
            }
            long j3 = (j2 + i3) - i4;
            this.f14626e = i3;
            return j3;
        }
    }
}
