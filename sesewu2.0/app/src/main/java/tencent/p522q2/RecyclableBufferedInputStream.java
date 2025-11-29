package tencent.p522q2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import tencent.p336k2.ArrayPool;

/* renamed from: tencent.q2.x */
/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: a */
    public volatile byte[] f17641a;

    /* renamed from: b */
    public int f17642b;

    /* renamed from: c */
    public int f17643c;

    /* renamed from: d */
    public int f17644d = -1;

    /* renamed from: e */
    public int f17645e;

    /* renamed from: f */
    public final ArrayPool f17646f;

    /* compiled from: RecyclableBufferedInputStream.java */
    /* renamed from: tencent.q2.x$a */
    /* loaded from: classes.dex */
    public static class C4453a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public C4453a(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(InputStream inputStream, ArrayPool bVar) {
        super(inputStream);
        this.f17646f = bVar;
        this.f17641a = (byte[]) bVar.mo7537e(65536, byte[].class);
    }

    /* renamed from: s */
    public static IOException m4737s() {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f17641a == null || inputStream == null) {
            m4737s();
            throw null;
        }
        return (this.f17642b - this.f17645e) + inputStream.available();
    }

    /* renamed from: b */
    public final int m4739b(InputStream inputStream, byte[] bArr) {
        int i = this.f17644d;
        if (i != -1) {
            int i2 = this.f17645e - i;
            int i3 = this.f17643c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f17642b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f17646f.mo7537e(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f17641a = bArr2;
                    this.f17646f.mo7538d(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f17645e - this.f17644d;
                this.f17645e = i4;
                this.f17644d = 0;
                this.f17642b = 0;
                int read = inputStream.read(bArr, i4, bArr.length - i4);
                int i5 = this.f17645e;
                if (read > 0) {
                    i5 += read;
                }
                this.f17642b = i5;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f17644d = -1;
            this.f17645e = 0;
            this.f17642b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f17641a != null) {
            this.f17646f.mo7538d(this.f17641a);
            this.f17641a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f17643c = Math.max(this.f17643c, i);
        this.f17644d = this.f17645e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    /* renamed from: q */
    public synchronized void m4738q() {
        if (this.f17641a != null) {
            this.f17646f.mo7538d(this.f17641a);
            this.f17641a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f17641a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            m4737s();
            throw null;
        } else if (this.f17645e >= this.f17642b && m4739b(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.f17641a && (bArr = this.f17641a) == null) {
                m4737s();
                throw null;
            }
            int i = this.f17642b;
            int i2 = this.f17645e;
            if (i - i2 <= 0) {
                return -1;
            }
            this.f17645e = i2 + 1;
            return bArr[i2] & 255;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f17641a != null) {
            int i = this.f17644d;
            if (-1 != i) {
                this.f17645e = i;
            } else {
                throw new C4453a("Mark has been invalidated, pos: " + this.f17645e + " markLimit: " + this.f17643c);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f17641a;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                int i = this.f17642b;
                int i2 = this.f17645e;
                if (i - i2 >= j) {
                    this.f17645e = (int) (i2 + j);
                    return j;
                }
                long j2 = i - i2;
                this.f17645e = i;
                if (this.f17644d == -1 || j > this.f17643c) {
                    long skip = inputStream.skip(j - j2);
                    if (skip > 0) {
                        this.f17644d = -1;
                    }
                    return j2 + skip;
                } else if (m4739b(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    int i3 = this.f17642b;
                    int i4 = this.f17645e;
                    if (i3 - i4 >= j - j2) {
                        this.f17645e = (int) ((i4 + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + i3) - i4;
                    this.f17645e = i3;
                    return j3;
                }
            } else {
                m4737s();
                throw null;
            }
        } else {
            m4737s();
            throw null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.f17641a;
        if (bArr2 == null) {
            m4737s();
            throw null;
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                int i5 = this.f17645e;
                int i6 = this.f17642b;
                if (i5 < i6) {
                    int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                    System.arraycopy(bArr2, i5, bArr, i, i7);
                    this.f17645e += i7;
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
                    if (this.f17644d == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 != i2) {
                                i8 = i2 - i3;
                            }
                            return i8;
                        }
                    } else if (m4739b(inputStream, bArr2) == -1) {
                        if (i3 != i2) {
                            i8 = i2 - i3;
                        }
                        return i8;
                    } else {
                        if (bArr2 != this.f17641a && (bArr2 = this.f17641a) == null) {
                            m4737s();
                            throw null;
                        }
                        int i9 = this.f17642b;
                        int i10 = this.f17645e;
                        i4 = i9 - i10 >= i3 ? i3 : i9 - i10;
                        System.arraycopy(bArr2, i10, bArr, i, i4);
                        this.f17645e += i4;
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
                m4737s();
                throw null;
            }
        }
    }
}
