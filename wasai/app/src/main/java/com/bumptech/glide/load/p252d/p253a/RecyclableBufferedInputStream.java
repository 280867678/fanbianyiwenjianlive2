package com.bumptech.glide.load.p252d.p253a;

import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.bumptech.glide.load.d.a.s */
/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: a */
    private volatile byte[] f14245a;

    /* renamed from: b */
    private int f14246b;

    /* renamed from: c */
    private int f14247c;

    /* renamed from: d */
    private int f14248d;

    /* renamed from: e */
    private int f14249e;

    /* renamed from: f */
    private final ArrayPool f14250f;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public RecyclableBufferedInputStream(InputStream inputStream, ArrayPool bVar) {
        this(inputStream, bVar, 65536);
    }

    RecyclableBufferedInputStream(InputStream inputStream, ArrayPool bVar, int i) {
        super(inputStream);
        this.f14248d = -1;
        this.f14250f = bVar;
        this.f14245a = (byte[]) bVar.mo11038a(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = this.in;
        if (this.f14245a == null || inputStream == null) {
            throw m10626c();
        }
        return (this.f14246b - this.f14249e) + inputStream.available();
    }

    /* renamed from: c */
    private static IOException m10626c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public synchronized void m10629a() {
        this.f14247c = this.f14245a.length;
    }

    /* renamed from: b */
    public synchronized void m10627b() {
        if (this.f14245a != null) {
            this.f14250f.mo11033a((ArrayPool) this.f14245a);
            this.f14245a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f14245a != null) {
            this.f14250f.mo11033a((ArrayPool) this.f14245a);
            this.f14245a = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: a */
    private int m10628a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.f14248d;
        if (i != -1) {
            int i2 = this.f14249e - i;
            int i3 = this.f14247c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f14246b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length > i3) {
                        length = i3;
                    }
                    byte[] bArr2 = (byte[]) this.f14250f.mo11038a(length, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f14245a = bArr2;
                    this.f14250f.mo11033a((ArrayPool) bArr);
                    bArr = bArr2;
                } else {
                    int i4 = this.f14248d;
                    if (i4 > 0) {
                        System.arraycopy(bArr, i4, bArr, 0, bArr.length - i4);
                    }
                }
                this.f14249e -= this.f14248d;
                this.f14248d = 0;
                this.f14246b = 0;
                int i5 = this.f14249e;
                int read = inputStream.read(bArr, i5, bArr.length - i5);
                this.f14246b = read <= 0 ? this.f14249e : this.f14249e + read;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f14248d = -1;
            this.f14249e = 0;
            this.f14246b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f14247c = Math.max(this.f14247c, i);
        this.f14248d = this.f14249e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f14245a;
        InputStream inputStream = this.in;
        if (bArr == null || inputStream == null) {
            throw m10626c();
        } else if (this.f14249e >= this.f14246b && m10628a(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.f14245a && (bArr = this.f14245a) == null) {
                throw m10626c();
            }
            if (this.f14246b - this.f14249e <= 0) {
                return -1;
            }
            int i = this.f14249e;
            this.f14249e = i + 1;
            return bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.f14245a;
        if (bArr2 == null) {
            throw m10626c();
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = this.in;
            if (inputStream != null) {
                if (this.f14249e < this.f14246b) {
                    int i5 = this.f14246b - this.f14249e >= i2 ? i2 : this.f14246b - this.f14249e;
                    System.arraycopy(bArr2, this.f14249e, bArr, i, i5);
                    this.f14249e += i5;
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
                    if (this.f14248d == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 != i2) {
                                i6 = i2 - i3;
                            }
                            return i6;
                        }
                    } else if (m10628a(inputStream, bArr2) == -1) {
                        if (i3 != i2) {
                            i6 = i2 - i3;
                        }
                        return i6;
                    } else {
                        if (bArr2 != this.f14245a && (bArr2 = this.f14245a) == null) {
                            throw m10626c();
                        }
                        i4 = this.f14246b - this.f14249e >= i3 ? i3 : this.f14246b - this.f14249e;
                        System.arraycopy(bArr2, this.f14249e, bArr, i, i4);
                        this.f14249e += i4;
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
                throw m10626c();
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f14245a == null) {
            throw new IOException("Stream is closed");
        } else if (-1 != this.f14248d) {
            this.f14249e = this.f14248d;
        } else {
            throw new C2881a("Mark has been invalidated, pos: " + this.f14249e + " markLimit: " + this.f14247c);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f14245a;
        if (bArr != null) {
            InputStream inputStream = this.in;
            if (inputStream == null) {
                throw m10626c();
            } else if (this.f14246b - this.f14249e >= j) {
                this.f14249e = (int) (this.f14249e + j);
                return j;
            } else {
                long j2 = this.f14246b - this.f14249e;
                this.f14249e = this.f14246b;
                if (this.f14248d == -1 || j > this.f14247c) {
                    return j2 + inputStream.skip(j - j2);
                } else if (m10628a(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    if (this.f14246b - this.f14249e >= j - j2) {
                        this.f14249e = (int) ((this.f14249e + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + this.f14246b) - this.f14249e;
                    this.f14249e = this.f14246b;
                    return j3;
                }
            }
        } else {
            throw m10626c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecyclableBufferedInputStream.java */
    /* renamed from: com.bumptech.glide.load.d.a.s$a */
    /* loaded from: classes.dex */
    public static class C2881a extends IOException {
        C2881a(String str) {
            super(str);
        }
    }
}
