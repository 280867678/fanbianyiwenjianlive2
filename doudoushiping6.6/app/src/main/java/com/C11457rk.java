package com;

import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: ۢۖۢۢۖۢۢۖۖۖۢۖۖۢۖۢۢۢۢۖۖۖۖۖۖۖۖۢۢۢ */
/* renamed from: com.rk */
/* loaded from: classes6.dex */
public final class C11457rk extends FilterInputStream {

    /* renamed from: c */
    public static final byte[] f39200c;

    /* renamed from: d */
    public static final int f39201d;

    /* renamed from: e */
    public static final int f39202e;

    /* renamed from: a */
    public final byte f39203a;

    /* renamed from: b */
    public int f39204b;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f39200c = bArr;
        int length = bArr.length;
        f39201d = length;
        f39202e = length + 2;
    }

    public C11457rk(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            throw new IllegalArgumentException("Cannot add invalid orientation: " + i);
        }
        this.f39203a = (byte) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i;
        int i2 = this.f39204b;
        int read = (i2 < 2 || i2 > (i = f39202e)) ? super.read() : i2 == i ? this.f39203a : f39200c[i2 - 2] & 255;
        if (read != -1) {
            this.f39204b++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = this.f39204b;
        int i5 = f39202e;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f39203a;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int min = Math.min(i5 - i4, i2);
            System.arraycopy(f39200c, this.f39204b - 2, bArr, i, min);
            i3 = min;
        }
        if (i3 > 0) {
            this.f39204b += i3;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long skip = super.skip(j);
        if (skip > 0) {
            this.f39204b = (int) (this.f39204b + skip);
        }
        return skip;
    }
}
