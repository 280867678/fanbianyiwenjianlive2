package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: ParsableByteArray.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f5683a;

    /* renamed from: b  reason: collision with root package name */
    private int f5684b;

    /* renamed from: c  reason: collision with root package name */
    private int f5685c;

    public q() {
    }

    public int A() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    public int B() {
        int i = i();
        if (i >= 0) {
            return i;
        }
        throw new IllegalStateException("Top bit not zero: " + i);
    }

    public long C() {
        long t = t();
        if (t >= 0) {
            return t;
        }
        throw new IllegalStateException("Top bit not zero: " + t);
    }

    public int D() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    public long E() {
        int i;
        int i2;
        byte b2;
        int i3;
        long j = this.f5683a[this.f5684b];
        int i4 = 7;
        while (true) {
            if (i4 < 0) {
                break;
            }
            if (((1 << i4) & j) != 0) {
                i4--;
            } else if (i4 < 6) {
                j &= i3 - 1;
                i2 = 7 - i4;
            } else if (i4 == 7) {
                i2 = 1;
            }
        }
        i2 = 0;
        if (i2 != 0) {
            for (i = 1; i < i2; i++) {
                if ((this.f5683a[this.f5684b + i] & 192) == 128) {
                    j = (j << 6) | (b2 & 63);
                } else {
                    throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
                }
            }
            this.f5684b += i2;
            return j;
        }
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
    }

    public void F() {
        this.f5684b = 0;
        this.f5685c = 0;
    }

    public void a(byte[] bArr, int i) {
        this.f5683a = bArr;
        this.f5685c = i;
        this.f5684b = 0;
    }

    public int b() {
        byte[] bArr = this.f5683a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public void c(int i) {
        a(b() < i ? new byte[i] : this.f5683a, i);
    }

    public int d() {
        return this.f5685c;
    }

    public void e(int i) {
        a.a(i >= 0 && i <= this.f5685c);
        this.f5684b = i;
    }

    public void f(int i) {
        e(this.f5684b + i);
    }

    public double g() {
        return Double.longBitsToDouble(t());
    }

    public float h() {
        return Float.intBitsToFloat(i());
    }

    public int i() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 8);
        int i6 = this.f5684b;
        this.f5684b = i6 + 1;
        return (bArr[i6] & 255) | i5;
    }

    public int j() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        int i3 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    public String k() {
        if (a() == 0) {
            return null;
        }
        int i = this.f5684b;
        while (i < this.f5685c && !b0.h(this.f5683a[i])) {
            i++;
        }
        int i2 = this.f5684b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f5683a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f5684b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f5683a;
        int i3 = this.f5684b;
        String a2 = b0.a(bArr2, i3, i - i3);
        this.f5684b = i;
        int i4 = this.f5684b;
        int i5 = this.f5685c;
        if (i4 == i5) {
            return a2;
        }
        if (this.f5683a[i4] == 13) {
            this.f5684b = i4 + 1;
            if (this.f5684b == i5) {
                return a2;
            }
        }
        byte[] bArr3 = this.f5683a;
        int i6 = this.f5684b;
        if (bArr3[i6] == 10) {
            this.f5684b = i6 + 1;
        }
        return a2;
    }

    public int l() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 16);
        int i6 = this.f5684b;
        this.f5684b = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i5;
    }

    public int m() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    public long n() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f5684b;
        this.f5684b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 24);
        int i5 = this.f5684b;
        this.f5684b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 32);
        int i6 = this.f5684b;
        this.f5684b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 40);
        int i7 = this.f5684b;
        this.f5684b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 48);
        int i8 = this.f5684b;
        this.f5684b = i8 + 1;
        return j6 | ((255 & bArr[i8]) << 56);
    }

    public short o() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    public long p() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f5684b;
        this.f5684b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        return j2 | ((255 & bArr[i4]) << 24);
    }

    public int q() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    public int r() {
        int l = l();
        if (l >= 0) {
            return l;
        }
        throw new IllegalStateException("Top bit not zero: " + l);
    }

    public int s() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    public long t() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48);
        int i3 = this.f5684b;
        this.f5684b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 40);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 32);
        int i5 = this.f5684b;
        this.f5684b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 24);
        int i6 = this.f5684b;
        this.f5684b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 16);
        int i7 = this.f5684b;
        this.f5684b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 8);
        int i8 = this.f5684b;
        this.f5684b = i8 + 1;
        return j6 | (255 & bArr[i8]);
    }

    public String u() {
        if (a() == 0) {
            return null;
        }
        int i = this.f5684b;
        while (i < this.f5685c && this.f5683a[i] != 0) {
            i++;
        }
        byte[] bArr = this.f5683a;
        int i2 = this.f5684b;
        String a2 = b0.a(bArr, i2, i - i2);
        this.f5684b = i;
        int i3 = this.f5684b;
        if (i3 < this.f5685c) {
            this.f5684b = i3 + 1;
        }
        return a2;
    }

    public short v() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    public int w() {
        return (x() << 21) | (x() << 14) | (x() << 7) | x();
    }

    public int x() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        return bArr[i] & 255;
    }

    public int y() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        int i3 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f5684b += 2;
        return i3;
    }

    public long z() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        this.f5684b = i + 1;
        int i2 = this.f5684b;
        this.f5684b = i2 + 1;
        long j = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i3 = this.f5684b;
        this.f5684b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 8);
        int i4 = this.f5684b;
        this.f5684b = i4 + 1;
        return j2 | (255 & bArr[i4]);
    }

    public q(int i) {
        this.f5683a = new byte[i];
        this.f5685c = i;
    }

    public String b(int i) {
        return a(i, Charset.forName("UTF-8"));
    }

    public int c() {
        return this.f5684b;
    }

    public void d(int i) {
        a.a(i >= 0 && i <= this.f5683a.length);
        this.f5685c = i;
    }

    public int f() {
        return this.f5683a[this.f5684b] & 255;
    }

    public char e() {
        byte[] bArr = this.f5683a;
        int i = this.f5684b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    public int a() {
        return this.f5685c - this.f5684b;
    }

    public q(byte[] bArr) {
        this.f5683a = bArr;
        this.f5685c = bArr.length;
    }

    public void a(p pVar, int i) {
        a(pVar.f5679a, 0, i);
        pVar.b(0);
    }

    public void a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f5683a, this.f5684b, bArr, i, i2);
        this.f5684b += i2;
    }

    public q(byte[] bArr, int i) {
        this.f5683a = bArr;
        this.f5685c = i;
    }

    public void a(ByteBuffer byteBuffer, int i) {
        byteBuffer.put(this.f5683a, this.f5684b, i);
        this.f5684b += i;
    }

    public String a(int i, Charset charset) {
        String str = new String(this.f5683a, this.f5684b, i, charset);
        this.f5684b += i;
        return str;
    }

    public String a(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = (this.f5684b + i) - 1;
        String a2 = b0.a(this.f5683a, this.f5684b, (i2 >= this.f5685c || this.f5683a[i2] != 0) ? i : i - 1);
        this.f5684b += i;
        return a2;
    }
}
