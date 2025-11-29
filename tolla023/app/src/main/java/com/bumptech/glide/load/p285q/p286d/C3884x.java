package com.bumptech.glide.load.p285q.p286d;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.x */
/* loaded from: classes.dex */
public class C3884x extends FilterInputStream {

    /* renamed from: a */
    private volatile byte[] f14795a;

    /* renamed from: b */
    private int f14796b;

    /* renamed from: c */
    private int f14797c;

    /* renamed from: d */
    private int f14798d;

    /* renamed from: e */
    private int f14799e;

    /* renamed from: f */
    private final AbstractC3627b f14800f;

    /* renamed from: com.bumptech.glide.load.q.d.x$a */
    /* loaded from: classes.dex */
    static class C3885a extends IOException {
        C3885a(String str) {
            super(str);
        }
    }

    public C3884x(InputStream inputStream, AbstractC3627b abstractC3627b) {
        this(inputStream, abstractC3627b, BufferedRandomAccessFile.BuffSz_);
    }

    C3884x(InputStream inputStream, AbstractC3627b abstractC3627b, int i) {
        super(inputStream);
        this.f14798d = -1;
        this.f14800f = abstractC3627b;
        this.f14795a = (byte[]) abstractC3627b.mo14797e(i, byte[].class);
    }

    /* renamed from: D */
    private static IOException m14343D() {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: b */
    private int m14342b(InputStream inputStream, byte[] bArr) {
        int i = this.f14798d;
        if (i != -1) {
            int i2 = this.f14799e - i;
            int i3 = this.f14797c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f14796b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f14800f.mo14797e(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f14795a = bArr2;
                    this.f14800f.put(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f14799e - this.f14798d;
                this.f14799e = i4;
                this.f14798d = 0;
                this.f14796b = 0;
                int read = inputStream.read(bArr, i4, bArr.length - i4);
                int i5 = this.f14799e;
                if (read > 0) {
                    i5 += read;
                }
                this.f14796b = i5;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f14798d = -1;
            this.f14799e = 0;
            this.f14796b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f14795a == null || inputStream == null) {
            throw m14343D();
        }
        return (this.f14796b - this.f14799e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f14795a != null) {
            this.f14800f.put(this.f14795a);
            this.f14795a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: d */
    public synchronized void m14341d() {
        this.f14797c = this.f14795a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f14797c = Math.max(this.f14797c, i);
        this.f14798d = this.f14799e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    /* renamed from: n */
    public synchronized void m14340n() {
        if (this.f14795a != null) {
            this.f14800f.put(this.f14795a);
            this.f14795a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f14795a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m14343D();
        }
        if (this.f14799e >= this.f14796b && m14342b(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f14795a && (bArr = this.f14795a) == null) {
            throw m14343D();
        }
        int i = this.f14796b;
        int i2 = this.f14799e;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f14799e = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.f14795a;
        if (bArr2 != null) {
            if (i2 == 0) {
                return 0;
            }
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream == null) {
                throw m14343D();
            }
            int i5 = this.f14799e;
            int i6 = this.f14796b;
            if (i5 < i6) {
                int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.f14799e += i7;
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
                if (this.f14798d == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        if (i3 != i2) {
                            i8 = i2 - i3;
                        }
                        return i8;
                    }
                } else if (m14342b(inputStream, bArr2) == -1) {
                    if (i3 != i2) {
                        i8 = i2 - i3;
                    }
                    return i8;
                } else {
                    if (bArr2 != this.f14795a && (bArr2 = this.f14795a) == null) {
                        throw m14343D();
                    }
                    int i9 = this.f14796b;
                    int i10 = this.f14799e;
                    i4 = i9 - i10 >= i3 ? i3 : i9 - i10;
                    System.arraycopy(bArr2, i10, bArr, i, i4);
                    this.f14799e += i4;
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
            throw m14343D();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f14795a == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f14798d;
        if (-1 == i) {
            throw new C3885a("Mark has been invalidated, pos: " + this.f14799e + " markLimit: " + this.f14797c);
        }
        this.f14799e = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f14795a;
        if (bArr == null) {
            throw m14343D();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m14343D();
        }
        int i = this.f14796b;
        int i2 = this.f14799e;
        if (i - i2 >= j) {
            this.f14799e = (int) (i2 + j);
            return j;
        }
        long j2 = i - i2;
        this.f14799e = i;
        if (this.f14798d == -1 || j > this.f14797c) {
            long skip = inputStream.skip(j - j2);
            if (skip > 0) {
                this.f14798d = -1;
            }
            return j2 + skip;
        } else if (m14342b(inputStream, bArr) == -1) {
            return j2;
        } else {
            int i3 = this.f14796b;
            int i4 = this.f14799e;
            if (i3 - i4 >= j - j2) {
                this.f14799e = (int) ((i4 + j) - j2);
                return j;
            }
            long j3 = (j2 + i3) - i4;
            this.f14799e = i3;
            return j3;
        }
    }
}
