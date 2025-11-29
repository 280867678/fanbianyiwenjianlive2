package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.exoplayer2.util.r */
/* loaded from: classes4.dex */
public final class C6836r {

    /* renamed from: a */
    public byte[] f22633a;

    /* renamed from: b */
    private int f22634b;

    /* renamed from: c */
    private int f22635c;

    public C6836r() {
    }

    public C6836r(int i) {
        this.f22633a = new byte[i];
        this.f22635c = i;
    }

    public C6836r(byte[] bArr) {
        this.f22633a = bArr;
        this.f22635c = bArr.length;
    }

    public C6836r(byte[] bArr, int i) {
        this.f22633a = bArr;
        this.f22635c = i;
    }

    /* renamed from: a */
    public void m47605a(int i) {
        m47601a(m47593e() < i ? new byte[i] : this.f22633a, i);
    }

    /* renamed from: a */
    public void m47601a(byte[] bArr, int i) {
        this.f22633a = bArr;
        this.f22635c = i;
        this.f22634b = 0;
    }

    /* renamed from: a */
    public void m47606a() {
        this.f22634b = 0;
        this.f22635c = 0;
    }

    /* renamed from: b */
    public int m47599b() {
        return this.f22635c - this.f22634b;
    }

    /* renamed from: c */
    public int m47597c() {
        return this.f22635c;
    }

    /* renamed from: b */
    public void m47598b(int i) {
        C6808a.m47824a(i >= 0 && i <= this.f22633a.length);
        this.f22635c = i;
    }

    /* renamed from: d */
    public int m47595d() {
        return this.f22634b;
    }

    /* renamed from: e */
    public int m47593e() {
        byte[] bArr = this.f22633a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    /* renamed from: c */
    public void m47596c(int i) {
        C6808a.m47824a(i >= 0 && i <= this.f22635c);
        this.f22634b = i;
    }

    /* renamed from: d */
    public void m47594d(int i) {
        m47596c(this.f22634b + i);
    }

    /* renamed from: a */
    public void m47603a(C6835q qVar, int i) {
        m47600a(qVar.f22629a, 0, i);
        qVar.m47628a(0);
    }

    /* renamed from: a */
    public void m47600a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f22633a, this.f22634b, bArr, i, i2);
        this.f22634b += i2;
    }

    /* renamed from: a */
    public void m47602a(ByteBuffer byteBuffer, int i) {
        byteBuffer.put(this.f22633a, this.f22634b, i);
        this.f22634b += i;
    }

    /* renamed from: f */
    public int m47591f() {
        return this.f22633a[this.f22634b] & 255;
    }

    /* renamed from: g */
    public char m47589g() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: h */
    public int m47588h() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: i */
    public int m47587i() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: j */
    public int m47586j() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: k */
    public short m47585k() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: l */
    public short m47584l() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: m */
    public int m47583m() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    /* renamed from: n */
    public int m47582n() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        int i3 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    /* renamed from: o */
    public int m47581o() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    /* renamed from: p */
    public int m47580p() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        return ((bArr[i4] & 255) << 16) | i3;
    }

    /* renamed from: q */
    public long m47579q() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        long j = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i3 = this.f22634b;
        this.f22634b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 8);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        return j2 | (255 & bArr[i4]);
    }

    /* renamed from: r */
    public long m47578r() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f22634b;
        this.f22634b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        return j2 | ((255 & bArr[i4]) << 24);
    }

    /* renamed from: s */
    public int m47577s() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 8);
        int i6 = this.f22634b;
        this.f22634b = i6 + 1;
        return (bArr[i6] & 255) | i5;
    }

    /* renamed from: t */
    public int m47576t() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 16);
        int i6 = this.f22634b;
        this.f22634b = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i5;
    }

    /* renamed from: u */
    public long m47575u() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48);
        int i3 = this.f22634b;
        this.f22634b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 40);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 32);
        int i5 = this.f22634b;
        this.f22634b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 24);
        int i6 = this.f22634b;
        this.f22634b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 16);
        int i7 = this.f22634b;
        this.f22634b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 8);
        int i8 = this.f22634b;
        this.f22634b = i8 + 1;
        return j6 | (255 & bArr[i8]);
    }

    /* renamed from: v */
    public long m47574v() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f22634b;
        this.f22634b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f22634b;
        this.f22634b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 24);
        int i5 = this.f22634b;
        this.f22634b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 32);
        int i6 = this.f22634b;
        this.f22634b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 40);
        int i7 = this.f22634b;
        this.f22634b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 48);
        int i8 = this.f22634b;
        this.f22634b = i8 + 1;
        return j6 | ((255 & bArr[i8]) << 56);
    }

    /* renamed from: w */
    public int m47573w() {
        byte[] bArr = this.f22633a;
        int i = this.f22634b;
        this.f22634b = i + 1;
        int i2 = this.f22634b;
        this.f22634b = i2 + 1;
        int i3 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f22634b += 2;
        return i3;
    }

    /* renamed from: x */
    public int m47572x() {
        return (m47588h() << 21) | (m47588h() << 14) | (m47588h() << 7) | m47588h();
    }

    /* renamed from: y */
    public int m47571y() {
        int s = m47577s();
        if (s >= 0) {
            return s;
        }
        throw new IllegalStateException("Top bit not zero: " + s);
    }

    /* renamed from: z */
    public int m47570z() {
        int t = m47576t();
        if (t >= 0) {
            return t;
        }
        throw new IllegalStateException("Top bit not zero: " + t);
    }

    /* renamed from: A */
    public long m47612A() {
        long u = m47575u();
        if (u >= 0) {
            return u;
        }
        throw new IllegalStateException("Top bit not zero: " + u);
    }

    /* renamed from: B */
    public float m47611B() {
        return Float.intBitsToFloat(m47577s());
    }

    /* renamed from: C */
    public double m47610C() {
        return Double.longBitsToDouble(m47575u());
    }

    /* renamed from: e */
    public String m47592e(int i) {
        return m47604a(i, Charset.forName("UTF-8"));
    }

    /* renamed from: a */
    public String m47604a(int i, Charset charset) {
        String str = new String(this.f22633a, this.f22634b, i, charset);
        this.f22634b += i;
        return str;
    }

    /* renamed from: f */
    public String m47590f(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = (this.f22634b + i) - 1;
        String a = C6812ad.m47766a(this.f22633a, this.f22634b, (i2 >= this.f22635c || this.f22633a[i2] != 0) ? i : i - 1);
        this.f22634b += i;
        return a;
    }

    /* renamed from: D */
    public String m47609D() {
        if (m47599b() == 0) {
            return null;
        }
        int i = this.f22634b;
        while (i < this.f22635c && this.f22633a[i] != 0) {
            i++;
        }
        byte[] bArr = this.f22633a;
        int i2 = this.f22634b;
        String a = C6812ad.m47766a(bArr, i2, i - i2);
        this.f22634b = i;
        int i3 = this.f22634b;
        if (i3 < this.f22635c) {
            this.f22634b = i3 + 1;
        }
        return a;
    }

    /* renamed from: E */
    public String m47608E() {
        if (m47599b() == 0) {
            return null;
        }
        int i = this.f22634b;
        while (i < this.f22635c && !C6812ad.m47799a(this.f22633a[i])) {
            i++;
        }
        int i2 = this.f22634b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f22633a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f22634b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f22633a;
        int i3 = this.f22634b;
        String a = C6812ad.m47766a(bArr2, i3, i - i3);
        this.f22634b = i;
        int i4 = this.f22634b;
        int i5 = this.f22635c;
        if (i4 == i5) {
            return a;
        }
        if (this.f22633a[i4] == 13) {
            this.f22634b = i4 + 1;
            if (this.f22634b == i5) {
                return a;
            }
        }
        byte[] bArr3 = this.f22633a;
        int i6 = this.f22634b;
        if (bArr3[i6] == 10) {
            this.f22634b = i6 + 1;
        }
        return a;
    }

    /* renamed from: F */
    public long m47607F() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f22633a[this.f22634b];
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
                if ((this.f22633a[this.f22634b + i] & 192) == 128) {
                    j = (j << 6) | (b & 63);
                } else {
                    throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
                }
            }
            this.f22634b += i2;
            return j;
        }
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
    }
}
