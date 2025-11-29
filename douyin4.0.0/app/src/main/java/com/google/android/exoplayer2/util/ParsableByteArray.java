package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.exoplayer2.util.q */
/* loaded from: classes.dex */
public final class ParsableByteArray {

    /* renamed from: a */
    public byte[] f20508a;

    /* renamed from: b */
    private int f20509b;

    /* renamed from: c */
    private int f20510c;

    public ParsableByteArray() {
    }

    public ParsableByteArray(int i) {
        this.f20508a = new byte[i];
        this.f20510c = i;
    }

    public ParsableByteArray(byte[] bArr) {
        this.f20508a = bArr;
        this.f20510c = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i) {
        this.f20508a = bArr;
        this.f20510c = i;
    }

    /* renamed from: a */
    public void m22784a(int i) {
        m22780a(m22772e() < i ? new byte[i] : this.f20508a, i);
    }

    /* renamed from: a */
    public void m22780a(byte[] bArr, int i) {
        this.f20508a = bArr;
        this.f20510c = i;
        this.f20509b = 0;
    }

    /* renamed from: a */
    public void m22785a() {
        this.f20509b = 0;
        this.f20510c = 0;
    }

    /* renamed from: b */
    public int m22778b() {
        return this.f20510c - this.f20509b;
    }

    /* renamed from: c */
    public int m22776c() {
        return this.f20510c;
    }

    /* renamed from: b */
    public void m22777b(int i) {
        Assertions.m22987a(i >= 0 && i <= this.f20508a.length);
        this.f20510c = i;
    }

    /* renamed from: d */
    public int m22774d() {
        return this.f20509b;
    }

    /* renamed from: e */
    public int m22772e() {
        byte[] bArr = this.f20508a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    /* renamed from: c */
    public void m22775c(int i) {
        Assertions.m22987a(i >= 0 && i <= this.f20510c);
        this.f20509b = i;
    }

    /* renamed from: d */
    public void m22773d(int i) {
        m22775c(this.f20509b + i);
    }

    /* renamed from: a */
    public void m22782a(ParsableBitArray pVar, int i) {
        m22779a(pVar.f20504a, 0, i);
        pVar.m22807a(0);
    }

    /* renamed from: a */
    public void m22779a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f20508a, this.f20509b, bArr, i, i2);
        this.f20509b += i2;
    }

    /* renamed from: a */
    public void m22781a(ByteBuffer byteBuffer, int i) {
        byteBuffer.put(this.f20508a, this.f20509b, i);
        this.f20509b += i;
    }

    /* renamed from: f */
    public int m22770f() {
        return this.f20508a[this.f20509b] & 255;
    }

    /* renamed from: g */
    public char m22768g() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: h */
    public int m22767h() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: i */
    public int m22766i() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: j */
    public int m22765j() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: k */
    public short m22764k() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: l */
    public short m22763l() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: m */
    public int m22762m() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    /* renamed from: n */
    public int m22761n() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        int i3 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    /* renamed from: o */
    public int m22760o() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    /* renamed from: p */
    public int m22759p() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    /* renamed from: q */
    public long m22758q() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        long j = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i3 = this.f20509b;
        this.f20509b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 8);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        return j2 | (255 & bArr[i4]);
    }

    /* renamed from: r */
    public long m22757r() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f20509b;
        this.f20509b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        return j2 | ((255 & bArr[i4]) << 24);
    }

    /* renamed from: s */
    public int m22756s() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 8);
        int i6 = this.f20509b;
        this.f20509b = i6 + 1;
        return (bArr[i6] & 255) | i5;
    }

    /* renamed from: t */
    public int m22755t() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 16);
        int i6 = this.f20509b;
        this.f20509b = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i5;
    }

    /* renamed from: u */
    public long m22754u() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48);
        int i3 = this.f20509b;
        this.f20509b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 40);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 32);
        int i5 = this.f20509b;
        this.f20509b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 24);
        int i6 = this.f20509b;
        this.f20509b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 16);
        int i7 = this.f20509b;
        this.f20509b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 8);
        int i8 = this.f20509b;
        this.f20509b = i8 + 1;
        return j6 | (255 & bArr[i8]);
    }

    /* renamed from: v */
    public long m22753v() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f20509b;
        this.f20509b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f20509b;
        this.f20509b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 24);
        int i5 = this.f20509b;
        this.f20509b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 32);
        int i6 = this.f20509b;
        this.f20509b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 40);
        int i7 = this.f20509b;
        this.f20509b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 48);
        int i8 = this.f20509b;
        this.f20509b = i8 + 1;
        return j6 | ((255 & bArr[i8]) << 56);
    }

    /* renamed from: w */
    public int m22752w() {
        byte[] bArr = this.f20508a;
        int i = this.f20509b;
        this.f20509b = i + 1;
        int i2 = this.f20509b;
        this.f20509b = i2 + 1;
        int i3 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f20509b += 2;
        return i3;
    }

    /* renamed from: x */
    public int m22751x() {
        return (m22767h() << 21) | (m22767h() << 14) | (m22767h() << 7) | m22767h();
    }

    /* renamed from: y */
    public int m22750y() {
        int s = m22756s();
        if (s >= 0) {
            return s;
        }
        throw new IllegalStateException("Top bit not zero: " + s);
    }

    /* renamed from: z */
    public int m22749z() {
        int t = m22755t();
        if (t >= 0) {
            return t;
        }
        throw new IllegalStateException("Top bit not zero: " + t);
    }

    /* renamed from: A */
    public long m22791A() {
        long u = m22754u();
        if (u >= 0) {
            return u;
        }
        throw new IllegalStateException("Top bit not zero: " + u);
    }

    /* renamed from: B */
    public float m22790B() {
        return Float.intBitsToFloat(m22756s());
    }

    /* renamed from: C */
    public double m22789C() {
        return Double.longBitsToDouble(m22754u());
    }

    /* renamed from: e */
    public String m22771e(int i) {
        return m22783a(i, Charset.forName("UTF-8"));
    }

    /* renamed from: a */
    public String m22783a(int i, Charset charset) {
        String str = new String(this.f20508a, this.f20509b, i, charset);
        this.f20509b += i;
        return str;
    }

    /* renamed from: f */
    public String m22769f(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = (this.f20509b + i) - 1;
        String a = C2855ab.m22943a(this.f20508a, this.f20509b, (i2 >= this.f20510c || this.f20508a[i2] != 0) ? i : i - 1);
        this.f20509b += i;
        return a;
    }

    /* renamed from: D */
    public String m22788D() {
        if (m22778b() == 0) {
            return null;
        }
        int i = this.f20509b;
        while (i < this.f20510c && this.f20508a[i] != 0) {
            i++;
        }
        byte[] bArr = this.f20508a;
        int i2 = this.f20509b;
        String a = C2855ab.m22943a(bArr, i2, i - i2);
        this.f20509b = i;
        int i3 = this.f20509b;
        if (i3 < this.f20510c) {
            this.f20509b = i3 + 1;
        }
        return a;
    }

    /* renamed from: E */
    public String m22787E() {
        if (m22778b() == 0) {
            return null;
        }
        int i = this.f20509b;
        while (i < this.f20510c && !C2855ab.m22976a(this.f20508a[i])) {
            i++;
        }
        int i2 = this.f20509b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f20508a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f20509b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f20508a;
        int i3 = this.f20509b;
        String a = C2855ab.m22943a(bArr2, i3, i - i3);
        this.f20509b = i;
        int i4 = this.f20509b;
        int i5 = this.f20510c;
        if (i4 == i5) {
            return a;
        }
        if (this.f20508a[i4] == 13) {
            this.f20509b = i4 + 1;
            if (this.f20509b == i5) {
                return a;
            }
        }
        byte[] bArr3 = this.f20508a;
        int i6 = this.f20509b;
        if (bArr3[i6] == 10) {
            this.f20509b = i6 + 1;
        }
        return a;
    }

    /* renamed from: F */
    public long m22786F() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f20508a[this.f20509b];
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
                if ((this.f20508a[this.f20509b + i] & 192) == 128) {
                    j = (j << 6) | (b & 63);
                } else {
                    throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
                }
            }
            this.f20509b += i2;
            return j;
        }
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
    }
}
