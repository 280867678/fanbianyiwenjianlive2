package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.resource.bitmap.z */
/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: a */
    private volatile byte[] f13995a;

    /* renamed from: b */
    private int f13996b;

    /* renamed from: c */
    private int f13997c;

    /* renamed from: d */
    private int f13998d;

    /* renamed from: e */
    private int f13999e;

    /* renamed from: f */
    private final ArrayPool f14000f;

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
        this.f13998d = -1;
        this.f14000f = bVar;
        this.f13995a = (byte[]) bVar.mo28226a(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = this.in;
        if (this.f13995a == null || inputStream == null) {
            throw m27744c();
        }
        return (this.f13996b - this.f13999e) + inputStream.available();
    }

    /* renamed from: c */
    private static IOException m27744c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public synchronized void m27747a() {
        this.f13997c = this.f13995a.length;
    }

    /* renamed from: b */
    public synchronized void m27745b() {
        if (this.f13995a != null) {
            this.f14000f.mo28221a((ArrayPool) this.f13995a);
            this.f13995a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f13995a != null) {
            this.f14000f.mo28221a((ArrayPool) this.f13995a);
            this.f13995a = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: a */
    private int m27746a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f13998d;
        if (i != -1) {
            int i2 = this.f13999e - i;
            int i3 = this.f13997c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f13996b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length > i3) {
                        length = i3;
                    }
                    byte[] bArr2 = (byte[]) this.f14000f.mo28226a(length, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f13995a = bArr2;
                    this.f14000f.mo28221a((ArrayPool) bArr);
                    bArr = bArr2;
                } else {
                    int i4 = this.f13998d;
                    if (i4 > 0) {
                        System.arraycopy(bArr, i4, bArr, 0, bArr.length - i4);
                    }
                }
                this.f13999e -= this.f13998d;
                this.f13998d = 0;
                this.f13996b = 0;
                int i5 = this.f13999e;
                int read = inputStream.read(bArr, i5, bArr.length - i5);
                this.f13996b = read <= 0 ? this.f13999e : this.f13999e + read;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f13998d = -1;
            this.f13999e = 0;
            this.f13996b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f13997c = Math.max(this.f13997c, i);
        this.f13998d = this.f13999e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f13995a;
        InputStream inputStream = this.in;
        if (bArr == null || inputStream == null) {
            throw m27744c();
        } else if (this.f13999e >= this.f13996b && m27746a(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.f13995a && (bArr = this.f13995a) == null) {
                throw m27744c();
            }
            if (this.f13996b - this.f13999e <= 0) {
                return -1;
            }
            int i = this.f13999e;
            this.f13999e = i + 1;
            return bArr[i] & 255;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.f13995a;
        if (bArr2 == null) {
            throw m27744c();
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = this.in;
            if (inputStream != null) {
                if (this.f13999e < this.f13996b) {
                    int i5 = this.f13996b - this.f13999e >= i2 ? i2 : this.f13996b - this.f13999e;
                    System.arraycopy(bArr2, this.f13999e, bArr, i, i5);
                    this.f13999e += i5;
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
                    if (this.f13998d == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 != i2) {
                                i6 = i2 - i3;
                            }
                            return i6;
                        }
                    } else if (m27746a(inputStream, bArr2) == -1) {
                        if (i3 != i2) {
                            i6 = i2 - i3;
                        }
                        return i6;
                    } else {
                        if (bArr2 != this.f13995a && (bArr2 = this.f13995a) == null) {
                            throw m27744c();
                        }
                        i4 = this.f13996b - this.f13999e >= i3 ? i3 : this.f13996b - this.f13999e;
                        System.arraycopy(bArr2, this.f13999e, bArr, i, i4);
                        this.f13999e += i4;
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
                throw m27744c();
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f13995a == null) {
            throw new IOException("Stream is closed");
        } else if (-1 != this.f13998d) {
            this.f13999e = this.f13998d;
        } else {
            throw new C2232a("Mark has been invalidated, pos: " + this.f13999e + " markLimit: " + this.f13997c);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f13995a;
        if (bArr != null) {
            InputStream inputStream = this.in;
            if (inputStream == null) {
                throw m27744c();
            } else if (this.f13996b - this.f13999e >= j) {
                this.f13999e = (int) (this.f13999e + j);
                return j;
            } else {
                long j2 = this.f13996b - this.f13999e;
                this.f13999e = this.f13996b;
                if (this.f13998d == -1 || j > this.f13997c) {
                    return j2 + inputStream.skip(j - j2);
                } else if (m27746a(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    if (this.f13996b - this.f13999e >= j - j2) {
                        this.f13999e = (int) ((this.f13999e + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + this.f13996b) - this.f13999e;
                    this.f13999e = this.f13996b;
                    return j3;
                }
            }
        } else {
            throw m27744c();
        }
    }

    /* compiled from: RecyclableBufferedInputStream.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.z$a */
    /* loaded from: classes.dex */
    static class C2232a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        C2232a(String str) {
            super(str);
        }
    }
}
