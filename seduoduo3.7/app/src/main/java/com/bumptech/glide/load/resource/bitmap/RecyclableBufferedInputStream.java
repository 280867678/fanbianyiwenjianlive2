package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: a */
    public volatile byte[] f12015a;

    /* renamed from: b */
    public int f12016b;

    /* renamed from: c */
    public int f12017c;

    /* renamed from: d */
    public int f12018d;

    /* renamed from: e */
    public int f12019e;

    /* renamed from: f */
    public final ArrayPool f12020f;

    /* loaded from: classes.dex */
    static class InvalidMarkException extends IOException {
        public InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull ArrayPool arrayPool) {
        this(inputStream, arrayPool, 65536);
    }

    /* renamed from: c */
    public static IOException m32499c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public synchronized void m32502a() {
        this.f12017c = this.f12015a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f12015a == null || inputStream == null) {
            m32499c();
            throw null;
        }
        return (this.f12016b - this.f12019e) + inputStream.available();
    }

    /* renamed from: b */
    public synchronized void m32500b() {
        if (this.f12015a != null) {
            this.f12020f.put(this.f12015a);
            this.f12015a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f12015a != null) {
            this.f12020f.put(this.f12015a);
            this.f12015a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f12017c = Math.max(this.f12017c, i);
        this.f12018d = this.f12019e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f12015a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            m32499c();
            throw null;
        } else if (this.f12019e >= this.f12016b && m32501a(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.f12015a && (bArr = this.f12015a) == null) {
                m32499c();
                throw null;
            }
            if (this.f12016b - this.f12019e <= 0) {
                return -1;
            }
            int i = this.f12019e;
            this.f12019e = i + 1;
            return bArr[i] & 255;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f12015a == null) {
            throw new IOException("Stream is closed");
        } else if (-1 != this.f12018d) {
            this.f12019e = this.f12018d;
        } else {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f12019e + " markLimit: " + this.f12017c);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f12015a;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream == null) {
                m32499c();
                throw null;
            } else if (this.f12016b - this.f12019e >= j) {
                this.f12019e = (int) (this.f12019e + j);
                return j;
            } else {
                long j2 = this.f12016b - this.f12019e;
                this.f12019e = this.f12016b;
                if (this.f12018d == -1 || j > this.f12017c) {
                    long skip = inputStream.skip(j - j2);
                    if (skip > 0) {
                        this.f12018d = -1;
                    }
                    return j2 + skip;
                } else if (m32501a(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    if (this.f12016b - this.f12019e >= j - j2) {
                        this.f12019e = (int) ((this.f12019e + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + this.f12016b) - this.f12019e;
                    this.f12019e = this.f12016b;
                    return j3;
                }
            }
        } else {
            m32499c();
            throw null;
        }
    }

    @VisibleForTesting
    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull ArrayPool arrayPool, int i) {
        super(inputStream);
        this.f12018d = -1;
        this.f12020f = arrayPool;
        this.f12015a = (byte[]) arrayPool.mo32795a(i, byte[].class);
    }

    /* renamed from: a */
    public final int m32501a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f12018d;
        if (i != -1) {
            int i2 = this.f12019e - i;
            int i3 = this.f12017c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f12016b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length > i3) {
                        length = i3;
                    }
                    byte[] bArr2 = (byte[]) this.f12020f.mo32795a(length, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f12015a = bArr2;
                    this.f12020f.put(bArr);
                    bArr = bArr2;
                } else {
                    int i4 = this.f12018d;
                    if (i4 > 0) {
                        System.arraycopy(bArr, i4, bArr, 0, bArr.length - i4);
                    }
                }
                this.f12019e -= this.f12018d;
                this.f12018d = 0;
                this.f12016b = 0;
                int i5 = this.f12019e;
                int read = inputStream.read(bArr, i5, bArr.length - i5);
                this.f12016b = read <= 0 ? this.f12019e : this.f12019e + read;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f12018d = -1;
            this.f12019e = 0;
            this.f12016b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.f12015a;
        if (bArr2 == null) {
            m32499c();
            throw null;
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                if (this.f12019e < this.f12016b) {
                    int i5 = this.f12016b - this.f12019e >= i2 ? i2 : this.f12016b - this.f12019e;
                    System.arraycopy(bArr2, this.f12019e, bArr, i, i5);
                    this.f12019e += i5;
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
                    if (this.f12018d == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 != i2) {
                                i6 = i2 - i3;
                            }
                            return i6;
                        }
                    } else if (m32501a(inputStream, bArr2) == -1) {
                        if (i3 != i2) {
                            i6 = i2 - i3;
                        }
                        return i6;
                    } else {
                        if (bArr2 != this.f12015a && (bArr2 = this.f12015a) == null) {
                            m32499c();
                            throw null;
                        }
                        i4 = this.f12016b - this.f12019e >= i3 ? i3 : this.f12016b - this.f12019e;
                        System.arraycopy(bArr2, this.f12019e, bArr, i, i4);
                        this.f12019e += i4;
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
                m32499c();
                throw null;
            }
        }
    }
}
