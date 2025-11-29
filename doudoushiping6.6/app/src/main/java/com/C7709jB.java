package com;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ۖۢۖۢۢۢۖۖۖۖۖۢۢۖۖۖۖۢۢۢۖۖۢۢۢۖۖۢۢۖ */
/* renamed from: com.jB */
/* loaded from: classes6.dex */
public class C7709jB extends FilterInputStream {

    /* renamed from: a */
    public volatile byte[] f25649a;

    /* renamed from: b */
    public int f25650b;

    /* renamed from: c */
    public int f25651c;

    /* renamed from: d */
    public int f25652d = -1;

    /* renamed from: e */
    public int f25653e;

    /* renamed from: f */
    public final AbstractC7969js f25654f;

    public C7709jB(InputStream inputStream, AbstractC7969js jsVar) {
        super(inputStream);
        this.f25654f = jsVar;
        this.f25649a = (byte[]) jsVar.mo42131a(65536, byte[].class);
    }

    /* renamed from: l */
    public static IOException m44023l() {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public final int m44026a(InputStream inputStream, byte[] bArr) {
        int i = this.f25652d;
        if (i != -1) {
            int i2 = this.f25653e - i;
            int i3 = this.f25651c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f25650b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f25654f.mo42131a(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f25649a = bArr2;
                    this.f25654f.mo42128a((AbstractC7969js) bArr);
                    bArr = bArr2;
                } else {
                    int i4 = this.f25652d;
                    if (i4 > 0) {
                        System.arraycopy(bArr, i4, bArr, 0, bArr.length - i4);
                    }
                }
                int i5 = this.f25653e - this.f25652d;
                this.f25653e = i5;
                this.f25652d = 0;
                this.f25650b = 0;
                int read = inputStream.read(bArr, i5, bArr.length - i5);
                int i6 = this.f25653e;
                if (read > 0) {
                    i6 += read;
                }
                this.f25650b = i6;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f25652d = -1;
            this.f25653e = 0;
            this.f25650b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f25649a == null || inputStream == null) {
            m44023l();
            throw null;
        }
        return (this.f25650b - this.f25653e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f25649a != null) {
            this.f25654f.mo42128a((AbstractC7969js) this.f25649a);
            this.f25649a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: j */
    public synchronized void m44025j() {
        this.f25651c = this.f25649a.length;
    }

    /* renamed from: k */
    public synchronized void m44024k() {
        if (this.f25649a != null) {
            this.f25654f.mo42128a((AbstractC7969js) this.f25649a);
            this.f25649a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f25651c = Math.max(this.f25651c, i);
        this.f25652d = this.f25653e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f25649a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            m44023l();
            throw null;
        } else if (this.f25653e >= this.f25650b && m44026a(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.f25649a && (bArr = this.f25649a) == null) {
                m44023l();
                throw null;
            }
            if (this.f25650b - this.f25653e <= 0) {
                return -1;
            }
            int i = this.f25653e;
            this.f25653e = i + 1;
            return bArr[i] & 255;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.f25649a;
        if (bArr2 == null) {
            m44023l();
            throw null;
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                if (this.f25653e < this.f25650b) {
                    int i5 = this.f25650b - this.f25653e >= i2 ? i2 : this.f25650b - this.f25653e;
                    System.arraycopy(bArr2, this.f25653e, bArr, i, i5);
                    this.f25653e += i5;
                    if (i5 == i2 || inputStream.available() == 0) {
                        return i5;
                    }
                    i += i5;
                    i3 = i2 - i5;
                } else {
                    i3 = i2;
                }
                while (true) {
                    int i6 = -1;
                    if (this.f25652d == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 != i2) {
                                i6 = i2 - i3;
                            }
                            return i6;
                        }
                    } else if (m44026a(inputStream, bArr2) == -1) {
                        if (i3 != i2) {
                            i6 = i2 - i3;
                        }
                        return i6;
                    } else {
                        if (bArr2 != this.f25649a && (bArr2 = this.f25649a) == null) {
                            m44023l();
                            throw null;
                        }
                        i4 = this.f25650b - this.f25653e >= i3 ? i3 : this.f25650b - this.f25653e;
                        System.arraycopy(bArr2, this.f25653e, bArr, i, i4);
                        this.f25653e += i4;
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
                m44023l();
                throw null;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f25649a == null) {
            throw new IOException("Stream is closed");
        } else if (-1 != this.f25652d) {
            this.f25653e = this.f25652d;
        } else {
            throw new C7708jA("Mark has been invalidated, pos: " + this.f25653e + " markLimit: " + this.f25651c);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f25649a;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream == null) {
                m44023l();
                throw null;
            } else if (this.f25650b - this.f25653e >= j) {
                this.f25653e = (int) (this.f25653e + j);
                return j;
            } else {
                long j2 = this.f25650b - this.f25653e;
                this.f25653e = this.f25650b;
                if (this.f25652d == -1 || j > this.f25651c) {
                    return j2 + inputStream.skip(j - j2);
                } else if (m44026a(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    if (this.f25650b - this.f25653e >= j - j2) {
                        this.f25653e = (int) ((this.f25653e + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + this.f25650b) - this.f25653e;
                    this.f25653e = this.f25650b;
                    return j3;
                }
            }
        } else {
            m44023l();
            throw null;
        }
    }
}
