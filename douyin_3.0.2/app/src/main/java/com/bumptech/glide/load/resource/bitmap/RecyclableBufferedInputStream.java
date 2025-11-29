package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.resource.bitmap.z */
/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: a */
    private volatile byte[] f12251a;

    /* renamed from: b */
    private int f12252b;

    /* renamed from: c */
    private int f12253c;

    /* renamed from: d */
    private int f12254d;

    /* renamed from: e */
    private int f12255e;

    /* renamed from: f */
    private final ArrayPool f12256f;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull ArrayPool bVar) {
        this(inputStream, bVar, 65536);
    }

    @VisibleForTesting
    RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull ArrayPool bVar, int i) {
        super(inputStream);
        this.f12254d = -1;
        this.f12256f = bVar;
        this.f12251a = (byte[]) bVar.mo25093a(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = this.in;
        if (this.f12251a == null || inputStream == null) {
            throw m24611c();
        }
        return (this.f12252b - this.f12255e) + inputStream.available();
    }

    /* renamed from: c */
    private static IOException m24611c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public synchronized void m24614a() {
        this.f12253c = this.f12251a.length;
    }

    /* renamed from: b */
    public synchronized void m24612b() {
        if (this.f12251a != null) {
            this.f12256f.mo25088a((ArrayPool) this.f12251a);
            this.f12251a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f12251a != null) {
            this.f12256f.mo25088a((ArrayPool) this.f12251a);
            this.f12251a = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: a */
    private int m24613a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f12254d;
        if (i != -1) {
            int i2 = this.f12255e - i;
            int i3 = this.f12253c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f12252b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length > i3) {
                        length = i3;
                    }
                    byte[] bArr2 = (byte[]) this.f12256f.mo25093a(length, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f12251a = bArr2;
                    this.f12256f.mo25088a((ArrayPool) bArr);
                    bArr = bArr2;
                } else {
                    int i4 = this.f12254d;
                    if (i4 > 0) {
                        System.arraycopy(bArr, i4, bArr, 0, bArr.length - i4);
                    }
                }
                this.f12255e -= this.f12254d;
                this.f12254d = 0;
                this.f12252b = 0;
                int i5 = this.f12255e;
                int read = inputStream.read(bArr, i5, bArr.length - i5);
                this.f12252b = read <= 0 ? this.f12255e : this.f12255e + read;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f12254d = -1;
            this.f12255e = 0;
            this.f12252b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f12253c = Math.max(this.f12253c, i);
        this.f12254d = this.f12255e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f12251a;
        InputStream inputStream = this.in;
        if (bArr == null || inputStream == null) {
            throw m24611c();
        } else if (this.f12255e >= this.f12252b && m24613a(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.f12251a && (bArr = this.f12251a) == null) {
                throw m24611c();
            }
            if (this.f12252b - this.f12255e <= 0) {
                return -1;
            }
            int i = this.f12255e;
            this.f12255e = i + 1;
            return bArr[i] & 255;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.f12251a;
        if (bArr2 == null) {
            throw m24611c();
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = this.in;
            if (inputStream != null) {
                if (this.f12255e < this.f12252b) {
                    int i5 = this.f12252b - this.f12255e >= i2 ? i2 : this.f12252b - this.f12255e;
                    System.arraycopy(bArr2, this.f12255e, bArr, i, i5);
                    this.f12255e += i5;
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
                    if (this.f12254d == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 != i2) {
                                i6 = i2 - i3;
                            }
                            return i6;
                        }
                    } else if (m24613a(inputStream, bArr2) == -1) {
                        if (i3 != i2) {
                            i6 = i2 - i3;
                        }
                        return i6;
                    } else {
                        if (bArr2 != this.f12251a && (bArr2 = this.f12251a) == null) {
                            throw m24611c();
                        }
                        i4 = this.f12252b - this.f12255e >= i3 ? i3 : this.f12252b - this.f12255e;
                        System.arraycopy(bArr2, this.f12255e, bArr, i, i4);
                        this.f12255e += i4;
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
                throw m24611c();
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f12251a == null) {
            throw new IOException("Stream is closed");
        } else if (-1 != this.f12254d) {
            this.f12255e = this.f12254d;
        } else {
            throw new C1947a("Mark has been invalidated, pos: " + this.f12255e + " markLimit: " + this.f12253c);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f12251a;
        if (bArr != null) {
            InputStream inputStream = this.in;
            if (inputStream == null) {
                throw m24611c();
            } else if (this.f12252b - this.f12255e >= j) {
                this.f12255e = (int) (this.f12255e + j);
                return j;
            } else {
                long j2 = this.f12252b - this.f12255e;
                this.f12255e = this.f12252b;
                if (this.f12254d == -1 || j > this.f12253c) {
                    return j2 + inputStream.skip(j - j2);
                } else if (m24613a(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    if (this.f12252b - this.f12255e >= j - j2) {
                        this.f12255e = (int) ((this.f12255e + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + this.f12252b) - this.f12255e;
                    this.f12255e = this.f12252b;
                    return j3;
                }
            }
        } else {
            throw m24611c();
        }
    }

    /* compiled from: RecyclableBufferedInputStream.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.z$a */
    /* loaded from: classes.dex */
    static class C1947a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        C1947a(String str) {
            super(str);
        }
    }
}
