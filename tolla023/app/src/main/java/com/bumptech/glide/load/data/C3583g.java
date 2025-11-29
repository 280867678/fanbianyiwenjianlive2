package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.g */
/* loaded from: classes.dex */
public final class C3583g extends FilterInputStream {

    /* renamed from: a */
    private static final byte[] f14220a;

    /* renamed from: b */
    private static final int f14221b;

    /* renamed from: c */
    private static final int f14222c;

    /* renamed from: d */
    private final byte f14223d;

    /* renamed from: e */
    private int f14224e;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f14220a = bArr;
        int length = bArr.length;
        f14221b = length;
        f14222c = length + 2;
    }

    public C3583g(InputStream inputStream, int i) {
        super(inputStream);
        if (i >= -1 && i <= 8) {
            this.f14223d = (byte) i;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i);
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
        int i2 = this.f14224e;
        int read = (i2 < 2 || i2 > (i = f14222c)) ? super.read() : i2 == i ? this.f14223d : f14220a[i2 - 2] & 255;
        if (read != -1) {
            this.f14224e++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = this.f14224e;
        int i5 = f14222c;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f14223d;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int min = Math.min(i5 - i4, i2);
            System.arraycopy(f14220a, this.f14224e - 2, bArr, i, min);
            i3 = min;
        }
        if (i3 > 0) {
            this.f14224e += i3;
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
            this.f14224e = (int) (this.f14224e + skip);
        }
        return skip;
    }
}
