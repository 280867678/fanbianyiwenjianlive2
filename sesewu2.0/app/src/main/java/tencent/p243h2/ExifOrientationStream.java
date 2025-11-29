package tencent.p243h2;

import java.io.FilterInputStream;
import java.io.InputStream;
import tencent.p583s1.outline;

/* renamed from: tencent.h2.g */
/* loaded from: classes.dex */
public final class ExifOrientationStream extends FilterInputStream {

    /* renamed from: c */
    public static final byte[] f10060c;

    /* renamed from: d */
    public static final int f10061d;

    /* renamed from: e */
    public static final int f10062e;

    /* renamed from: a */
    public final byte f10063a;

    /* renamed from: b */
    public int f10064b;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f10060c = bArr;
        int length = bArr.length;
        f10061d = length;
        f10062e = length + 2;
    }

    public ExifOrientationStream(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            throw new IllegalArgumentException(outline.m3595w("Cannot add invalid orientation: ", i));
        }
        this.f10063a = (byte) i;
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
        int i2;
        int i3 = this.f10064b;
        if (i3 < 2 || i3 > (i2 = f10062e)) {
            i = super.read();
        } else if (i3 == i2) {
            i = this.f10063a;
        } else {
            i = f10060c[i3 - 2] & 255;
        }
        if (i != -1) {
            this.f10064b++;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long skip = super.skip(j);
        if (skip > 0) {
            this.f10064b = (int) (this.f10064b + skip);
        }
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = this.f10064b;
        int i5 = f10062e;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f10063a;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int min = Math.min(i5 - i4, i2);
            System.arraycopy(f10060c, this.f10064b - 2, bArr, i, min);
            i3 = min;
        }
        if (i3 > 0) {
            this.f10064b += i3;
        }
        return i3;
    }
}
