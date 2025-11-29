package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.google.common.base.Charsets;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ParsableByteArray {

    /* renamed from: a */
    public byte[] f19524a;

    /* renamed from: b */
    public int f19525b;

    /* renamed from: c */
    public int f19526c;

    public ParsableByteArray() {
        this.f19524a = Util.f19582f;
    }

    /* renamed from: A */
    public int m25520A() {
        int j = m25494j();
        if (j >= 0) {
            return j;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(j);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: B */
    public long m25519B() {
        long s = m25485s();
        if (s >= 0) {
            return s;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Top bit not zero: ");
        sb.append(s);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: C */
    public int m25518C() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: D */
    public long m25517D() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f19524a[this.f19525b];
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
                if ((this.f19524a[this.f19525b + i] & 192) == 128) {
                    j = (j << 6) | (b & 63);
                } else {
                    StringBuilder sb = new StringBuilder(62);
                    sb.append("Invalid UTF-8 sequence continuation byte: ");
                    sb.append(j);
                    throw new NumberFormatException(sb.toString());
                }
            }
            this.f19525b += i2;
            return j;
        }
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("Invalid UTF-8 sequence first byte: ");
        sb2.append(j);
        throw new NumberFormatException(sb2.toString());
    }

    /* renamed from: a */
    public void m25511a(byte[] bArr) {
        m25510a(bArr, bArr.length);
    }

    /* renamed from: b */
    public int m25508b() {
        return this.f19524a.length;
    }

    /* renamed from: c */
    public byte[] m25506c() {
        return this.f19524a;
    }

    /* renamed from: d */
    public void m25503d(int i) {
        m25510a(m25508b() < i ? new byte[i] : this.f19524a, i);
    }

    /* renamed from: e */
    public int m25502e() {
        return this.f19526c;
    }

    /* renamed from: f */
    public void m25499f(int i) {
        Assertions.m25714a(i >= 0 && i <= this.f19526c);
        this.f19525b = i;
    }

    /* renamed from: g */
    public void m25497g(int i) {
        m25499f(this.f19525b + i);
    }

    /* renamed from: h */
    public double m25496h() {
        return Double.longBitsToDouble(m25485s());
    }

    /* renamed from: i */
    public float m25495i() {
        return Float.intBitsToFloat(m25494j());
    }

    /* renamed from: j */
    public int m25494j() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 8);
        int i6 = this.f19525b;
        this.f19525b = i6 + 1;
        return (bArr[i6] & 255) | i5;
    }

    /* renamed from: k */
    public int m25493k() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        int i3 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    @Nullable
    /* renamed from: l */
    public String m25492l() {
        if (m25516a() == 0) {
            return null;
        }
        int i = this.f19525b;
        while (i < this.f19526c && !Util.m25269f(this.f19524a[i])) {
            i++;
        }
        int i2 = this.f19525b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f19524a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f19525b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f19524a;
        int i3 = this.f19525b;
        String a = Util.m25319a(bArr2, i3, i - i3);
        this.f19525b = i;
        int i4 = this.f19525b;
        int i5 = this.f19526c;
        if (i4 == i5) {
            return a;
        }
        if (this.f19524a[i4] == 13) {
            this.f19525b = i4 + 1;
            if (this.f19525b == i5) {
                return a;
            }
        }
        byte[] bArr3 = this.f19524a;
        int i6 = this.f19525b;
        if (bArr3[i6] == 10) {
            this.f19525b = i6 + 1;
        }
        return a;
    }

    /* renamed from: m */
    public int m25491m() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & 255) << 16);
        int i6 = this.f19525b;
        this.f19525b = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i5;
    }

    /* renamed from: n */
    public long m25490n() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f19525b;
        this.f19525b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 24);
        int i5 = this.f19525b;
        this.f19525b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 32);
        int i6 = this.f19525b;
        this.f19525b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 40);
        int i7 = this.f19525b;
        this.f19525b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 48);
        int i8 = this.f19525b;
        this.f19525b = i8 + 1;
        return j6 | ((255 & bArr[i8]) << 56);
    }

    /* renamed from: o */
    public short m25489o() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: p */
    public long m25488p() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f19525b;
        this.f19525b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        return j2 | ((255 & bArr[i4]) << 24);
    }

    /* renamed from: q */
    public int m25487q() {
        int m = m25491m();
        if (m >= 0) {
            return m;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(m);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: r */
    public int m25486r() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: s */
    public long m25485s() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48);
        int i3 = this.f19525b;
        this.f19525b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 40);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 32);
        int i5 = this.f19525b;
        this.f19525b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 24);
        int i6 = this.f19525b;
        this.f19525b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 16);
        int i7 = this.f19525b;
        this.f19525b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 8);
        int i8 = this.f19525b;
        this.f19525b = i8 + 1;
        return j6 | (255 & bArr[i8]);
    }

    @Nullable
    /* renamed from: t */
    public String m25484t() {
        return m25515a((char) 0);
    }

    /* renamed from: u */
    public short m25483u() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: v */
    public int m25482v() {
        return (m25481w() << 21) | (m25481w() << 14) | (m25481w() << 7) | m25481w();
    }

    /* renamed from: w */
    public int m25481w() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: x */
    public int m25480x() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        int i3 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f19525b += 2;
        return i3;
    }

    /* renamed from: y */
    public long m25479y() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        long j = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i3 = this.f19525b;
        this.f19525b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 8);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        return j2 | (255 & bArr[i4]);
    }

    /* renamed from: z */
    public int m25478z() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        this.f19525b = i + 1;
        int i2 = this.f19525b;
        this.f19525b = i2 + 1;
        int i3 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        int i4 = this.f19525b;
        this.f19525b = i4 + 1;
        return (bArr[i4] & 255) | i3;
    }

    /* renamed from: a */
    public void m25510a(byte[] bArr, int i) {
        this.f19524a = bArr;
        this.f19526c = i;
        this.f19525b = 0;
    }

    /* renamed from: b */
    public String m25507b(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = (this.f19525b + i) - 1;
        String a = Util.m25319a(this.f19524a, this.f19525b, (i2 >= this.f19526c || this.f19524a[i2] != 0) ? i : i - 1);
        this.f19525b += i;
        return a;
    }

    /* renamed from: c */
    public String m25505c(int i) {
        return m25513a(i, Charsets.f24390c);
    }

    /* renamed from: d */
    public int m25504d() {
        return this.f19525b;
    }

    /* renamed from: e */
    public void m25501e(int i) {
        Assertions.m25714a(i >= 0 && i <= this.f19524a.length);
        this.f19526c = i;
    }

    /* renamed from: g */
    public int m25498g() {
        return this.f19524a[this.f19525b] & 255;
    }

    public ParsableByteArray(int i) {
        this.f19524a = new byte[i];
        this.f19526c = i;
    }

    /* renamed from: f */
    public char m25500f() {
        byte[] bArr = this.f19524a;
        int i = this.f19525b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: a */
    public void m25514a(int i) {
        if (i > m25508b()) {
            this.f19524a = Arrays.copyOf(this.f19524a, i);
        }
    }

    public ParsableByteArray(byte[] bArr) {
        this.f19524a = bArr;
        this.f19526c = bArr.length;
    }

    /* renamed from: a */
    public int m25516a() {
        return this.f19526c - this.f19525b;
    }

    /* renamed from: a */
    public void m25512a(ParsableBitArray parsableBitArray, int i) {
        m25509a(parsableBitArray.f19520a, 0, i);
        parsableBitArray.m25527c(0);
    }

    public ParsableByteArray(byte[] bArr, int i) {
        this.f19524a = bArr;
        this.f19526c = i;
    }

    /* renamed from: a */
    public void m25509a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f19524a, this.f19525b, bArr, i, i2);
        this.f19525b += i2;
    }

    /* renamed from: a */
    public String m25513a(int i, Charset charset) {
        String str = new String(this.f19524a, this.f19525b, i, charset);
        this.f19525b += i;
        return str;
    }

    @Nullable
    /* renamed from: a */
    public String m25515a(char c) {
        if (m25516a() == 0) {
            return null;
        }
        int i = this.f19525b;
        while (i < this.f19526c && this.f19524a[i] != c) {
            i++;
        }
        byte[] bArr = this.f19524a;
        int i2 = this.f19525b;
        String a = Util.m25319a(bArr, i2, i - i2);
        this.f19525b = i;
        int i3 = this.f19525b;
        if (i3 < this.f19526c) {
            this.f19525b = i3 + 1;
        }
        return a;
    }
}
