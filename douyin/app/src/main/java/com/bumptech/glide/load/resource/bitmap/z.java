package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.z.b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: RecyclableBufferedInputStream.java */
/* loaded from: classes.dex */
public class z extends FilterInputStream {
    private volatile byte[] o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    private final b t0;

    /* compiled from: RecyclableBufferedInputStream.java */
    /* loaded from: classes.dex */
    static class a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        a(String str) {
            super(str);
        }
    }

    public z(@NonNull InputStream inputStream, @NonNull b bVar) {
        this(inputStream, bVar, 65536);
    }

    private static IOException S() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.r0;
        if (i != -1) {
            int i2 = this.s0 - i;
            int i3 = this.q0;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.p0 == bArr.length) {
                    int length = bArr.length * 2;
                    if (length > i3) {
                        length = i3;
                    }
                    byte[] bArr2 = (byte[]) this.t0.b(length, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.o0 = bArr2;
                    this.t0.put(bArr);
                    bArr = bArr2;
                } else {
                    int i4 = this.r0;
                    if (i4 > 0) {
                        System.arraycopy(bArr, i4, bArr, 0, bArr.length - i4);
                    }
                }
                this.s0 -= this.r0;
                this.r0 = 0;
                this.p0 = 0;
                int i5 = this.s0;
                int read = inputStream.read(bArr, i5, bArr.length - i5);
                int i6 = this.s0;
                if (read > 0) {
                    i6 += read;
                }
                this.p0 = i6;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.r0 = -1;
            this.s0 = 0;
            this.p0 = read2;
        }
        return read2;
    }

    public synchronized void Q() {
        this.q0 = this.o0.length;
    }

    public synchronized void R() {
        if (this.o0 != null) {
            this.t0.put(this.o0);
            this.o0 = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.o0 == null || inputStream == null) {
            throw S();
        }
        return (this.p0 - this.s0) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.o0 != null) {
            this.t0.put(this.o0);
            this.o0 = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.q0 = Math.max(this.q0, i);
        this.r0 = this.s0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.o0;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw S();
        } else if (this.s0 >= this.p0 && a(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.o0 && (bArr = this.o0) == null) {
                throw S();
            }
            if (this.p0 - this.s0 <= 0) {
                return -1;
            }
            int i = this.s0;
            this.s0 = i + 1;
            return bArr[i] & 255;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.o0 == null) {
            throw new IOException("Stream is closed");
        } else if (-1 != this.r0) {
            this.s0 = this.r0;
        } else {
            throw new a("Mark has been invalidated, pos: " + this.s0 + " markLimit: " + this.q0);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.o0;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream == null) {
                throw S();
            } else if (this.p0 - this.s0 >= j) {
                this.s0 = (int) (this.s0 + j);
                return j;
            } else {
                long j2 = this.p0 - this.s0;
                this.s0 = this.p0;
                if (this.r0 == -1 || j > this.q0) {
                    return j2 + inputStream.skip(j - j2);
                } else if (a(inputStream, bArr) == -1) {
                    return j2;
                } else {
                    if (this.p0 - this.s0 >= j - j2) {
                        this.s0 = (int) ((this.s0 + j) - j2);
                        return j;
                    }
                    long j3 = (j2 + this.p0) - this.s0;
                    this.s0 = this.p0;
                    return j3;
                }
            }
        } else {
            throw S();
        }
    }

    @VisibleForTesting
    z(@NonNull InputStream inputStream, @NonNull b bVar, int i) {
        super(inputStream);
        this.r0 = -1;
        this.t0 = bVar;
        this.o0 = (byte[]) bVar.b(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.o0;
        if (bArr2 == null) {
            throw S();
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                if (this.s0 < this.p0) {
                    int i5 = this.p0 - this.s0 >= i2 ? i2 : this.p0 - this.s0;
                    System.arraycopy(bArr2, this.s0, bArr, i, i5);
                    this.s0 += i5;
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
                    if (this.r0 == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 != i2) {
                                i6 = i2 - i3;
                            }
                            return i6;
                        }
                    } else if (a(inputStream, bArr2) == -1) {
                        if (i3 != i2) {
                            i6 = i2 - i3;
                        }
                        return i6;
                    } else {
                        if (bArr2 != this.o0 && (bArr2 = this.o0) == null) {
                            throw S();
                        }
                        i4 = this.p0 - this.s0 >= i3 ? i3 : this.p0 - this.s0;
                        System.arraycopy(bArr2, this.s0, bArr, i, i4);
                        this.s0 += i4;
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
                throw S();
            }
        }
    }
}
