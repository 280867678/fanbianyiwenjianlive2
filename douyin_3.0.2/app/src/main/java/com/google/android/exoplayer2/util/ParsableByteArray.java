package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.exoplayer2.util.q */
/* loaded from: classes.dex */
public final class ParsableByteArray {

    /* renamed from: a */
    public byte[] f18482a;

    /* renamed from: b */
    private int f18483b;

    /* renamed from: c */
    private int f18484c;

    public ParsableByteArray() {
    }

    public ParsableByteArray(int i) {
        this.f18482a = new byte[i];
        this.f18484c = i;
    }

    public ParsableByteArray(byte[] bArr) {
        this.f18482a = bArr;
        this.f18484c = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i) {
        this.f18482a = bArr;
        this.f18484c = i;
    }

    /* renamed from: a */
    public void m20199a(int i) {
        m20195a(m20187e() < i ? new byte[i] : this.f18482a, i);
    }

    /* renamed from: a */
    public void m20195a(byte[] bArr, int i) {
        this.f18482a = bArr;
        this.f18484c = i;
        this.f18483b = 0;
    }

    /* renamed from: a */
    public void m20200a() {
        this.f18483b = 0;
        this.f18484c = 0;
    }

    /* renamed from: b */
    public int m20193b() {
        return this.f18484c - this.f18483b;
    }

    /* renamed from: c */
    public int m20191c() {
        return this.f18484c;
    }

    /* renamed from: b */
    public void m20192b(int i) {
        Assertions.m20402a(i >= 0 && i <= this.f18482a.length);
        this.f18484c = i;
    }

    /* renamed from: d */
    public int m20189d() {
        return this.f18483b;
    }

    /* renamed from: e */
    public int m20187e() {
        byte[] bArr = this.f18482a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    /* renamed from: c */
    public void m20190c(int i) {
        Assertions.m20402a(i >= 0 && i <= this.f18484c);
        this.f18483b = i;
    }

    /* renamed from: d */
    public void m20188d(int i) {
        m20190c(this.f18483b + i);
    }

    /* renamed from: a */
    public void m20197a(ParsableBitArray pVar, int i) {
        m20194a(pVar.f18478a, 0, i);
        pVar.m20222a(0);
    }

    /* renamed from: a */
    public void m20194a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f18482a, this.f18483b, bArr, i, i2);
        this.f18483b += i2;
    }

    /* renamed from: a */
    public void m20196a(ByteBuffer byteBuffer, int i) {
        byteBuffer.put(this.f18482a, this.f18483b, i);
        this.f18483b += i;
    }

    /* renamed from: f */
    public int m20185f() {
        return this.f18482a[this.f18483b] & 255;
    }

    /* renamed from: g */
    public char m20183g() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: h */
    public int m20182h() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: i */
    public int m20181i() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: j */
    public int m20180j() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: k */
    public short m20179k() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: l */
    public short m20178l() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: m */
    public int m20177m() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    /* renamed from: n */
    public int m20176n() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        int i3 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    /* renamed from: o */
    public int m20175o() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    /* renamed from: p */
    public int m20174p() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    /* renamed from: q */
    public long m20173q() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        long j = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i3 = this.f18483b;
        this.f18483b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 8);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        return j2 | (255 & bArr[i4]);
    }

    /* renamed from: r */
    public long m20172r() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f18483b;
        this.f18483b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        return j2 | ((255 & bArr[i4]) << 24);
    }

    /* renamed from: s */
    public int m20171s() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 8);
        int i6 = this.f18483b;
        this.f18483b = i6 + 1;
        return (bArr[i6] & 255) | i5;
    }

    /* renamed from: t */
    public int m20170t() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 16);
        int i6 = this.f18483b;
        this.f18483b = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i5;
    }

    /* renamed from: u */
    public long m20169u() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48);
        int i3 = this.f18483b;
        this.f18483b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 40);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 32);
        int i5 = this.f18483b;
        this.f18483b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 24);
        int i6 = this.f18483b;
        this.f18483b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 16);
        int i7 = this.f18483b;
        this.f18483b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 8);
        int i8 = this.f18483b;
        this.f18483b = i8 + 1;
        return j6 | (255 & bArr[i8]);
    }

    /* renamed from: v */
    public long m20168v() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f18483b;
        this.f18483b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f18483b;
        this.f18483b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 24);
        int i5 = this.f18483b;
        this.f18483b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 32);
        int i6 = this.f18483b;
        this.f18483b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 40);
        int i7 = this.f18483b;
        this.f18483b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 48);
        int i8 = this.f18483b;
        this.f18483b = i8 + 1;
        return j6 | ((255 & bArr[i8]) << 56);
    }

    /* renamed from: w */
    public int m20167w() {
        byte[] bArr = this.f18482a;
        int i = this.f18483b;
        this.f18483b = i + 1;
        int i2 = this.f18483b;
        this.f18483b = i2 + 1;
        int i3 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f18483b += 2;
        return i3;
    }

    /* renamed from: x */
    public int m20166x() {
        return (m20182h() << 21) | (m20182h() << 14) | (m20182h() << 7) | m20182h();
    }

    /* renamed from: y */
    public int m20165y() {
        int s = m20171s();
        if (s >= 0) {
            return s;
        }
        throw new IllegalStateException("Top bit not zero: " + s);
    }

    /* renamed from: z */
    public int m20164z() {
        int t = m20170t();
        if (t >= 0) {
            return t;
        }
        throw new IllegalStateException("Top bit not zero: " + t);
    }

    /* renamed from: A */
    public long m20206A() {
        long u = m20169u();
        if (u >= 0) {
            return u;
        }
        throw new IllegalStateException("Top bit not zero: " + u);
    }

    /* renamed from: B */
    public float m20205B() {
        return Float.intBitsToFloat(m20171s());
    }

    /* renamed from: C */
    public double m20204C() {
        return Double.longBitsToDouble(m20169u());
    }

    /* renamed from: e */
    public String m20186e(int i) {
        return m20198a(i, Charset.forName("UTF-8"));
    }

    /* renamed from: a */
    public String m20198a(int i, Charset charset) {
        String str = new String(this.f18482a, this.f18483b, i, charset);
        this.f18483b += i;
        return str;
    }

    /* renamed from: f */
    public String m20184f(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = (this.f18483b + i) - 1;
        String a = C2493ab.m20358a(this.f18482a, this.f18483b, (i2 >= this.f18484c || this.f18482a[i2] != 0) ? i : i - 1);
        this.f18483b += i;
        return a;
    }

    /* renamed from: D */
    public String m20203D() {
        if (m20193b() == 0) {
            return null;
        }
        int i = this.f18483b;
        while (i < this.f18484c && this.f18482a[i] != 0) {
            i++;
        }
        byte[] bArr = this.f18482a;
        int i2 = this.f18483b;
        String a = C2493ab.m20358a(bArr, i2, i - i2);
        this.f18483b = i;
        int i3 = this.f18483b;
        if (i3 < this.f18484c) {
            this.f18483b = i3 + 1;
        }
        return a;
    }

    /* renamed from: E */
    public String m20202E() {
        if (m20193b() == 0) {
            return null;
        }
        int i = this.f18483b;
        while (i < this.f18484c && !C2493ab.m20391a(this.f18482a[i])) {
            i++;
        }
        int i2 = this.f18483b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f18482a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f18483b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f18482a;
        int i3 = this.f18483b;
        String a = C2493ab.m20358a(bArr2, i3, i - i3);
        this.f18483b = i;
        int i4 = this.f18483b;
        int i5 = this.f18484c;
        if (i4 == i5) {
            return a;
        }
        if (this.f18482a[i4] == 13) {
            this.f18483b = i4 + 1;
            if (this.f18483b == i5) {
                return a;
            }
        }
        byte[] bArr3 = this.f18482a;
        int i6 = this.f18483b;
        if (bArr3[i6] == 10) {
            this.f18483b = i6 + 1;
        }
        return a;
    }

    /* renamed from: F */
    public long m20201F() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f18482a[this.f18483b];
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
                if ((this.f18482a[this.f18483b + i] & 192) == 128) {
                    j = (j << 6) | (b & 63);
                } else {
                    throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
                }
            }
            this.f18483b += i2;
            return j;
        }
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
    }
}
