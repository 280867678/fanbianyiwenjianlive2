package tencent.p774y6;

import java.nio.charset.Charset;
import java.util.Arrays;
import tencent.p060b9.C1048c;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.y6.b0 */
/* loaded from: classes.dex */
public final class ParsableByteArray {

    /* renamed from: a */
    public byte[] f26283a;

    /* renamed from: b */
    public int f26284b;

    /* renamed from: c */
    public int f26285c;

    public ParsableByteArray() {
        this.f26283a = C6958m0.f26350f;
    }

    /* renamed from: A */
    public void m736A(int i) {
        byte[] bArr = this.f26283a;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        m734C(bArr, i);
    }

    /* renamed from: B */
    public void m735B(byte[] bArr) {
        int length = bArr.length;
        this.f26283a = bArr;
        this.f26285c = length;
        this.f26284b = 0;
    }

    /* renamed from: C */
    public void m734C(byte[] bArr, int i) {
        this.f26283a = bArr;
        this.f26285c = i;
        this.f26284b = 0;
    }

    /* renamed from: D */
    public void m733D(int i) {
        C5817h0.m2460f(i >= 0 && i <= this.f26283a.length);
        this.f26285c = i;
    }

    /* renamed from: E */
    public void m732E(int i) {
        C5817h0.m2460f(i >= 0 && i <= this.f26285c);
        this.f26284b = i;
    }

    /* renamed from: F */
    public void m731F(int i) {
        m732E(this.f26284b + i);
    }

    /* renamed from: a */
    public int m730a() {
        return this.f26285c - this.f26284b;
    }

    /* renamed from: b */
    public void m729b(int i) {
        byte[] bArr = this.f26283a;
        if (i > bArr.length) {
            this.f26283a = Arrays.copyOf(bArr, i);
        }
    }

    /* renamed from: c */
    public int m728c() {
        return this.f26283a[this.f26284b] & 255;
    }

    /* renamed from: d */
    public void m727d(ParsableBitArray a0Var, int i) {
        m726e(a0Var.f26278a, 0, i);
        a0Var.m740l(0);
    }

    /* renamed from: e */
    public void m726e(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f26283a, this.f26284b, bArr, i, i2);
        this.f26284b += i2;
    }

    /* renamed from: f */
    public int m725f() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        int i3 = i2 + 1;
        this.f26284b = i3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        this.f26284b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        this.f26284b = i5 + 1;
        return (bArr[i5] & 255) | i6;
    }

    /* renamed from: g */
    public String m724g() {
        if (m730a() == 0) {
            return null;
        }
        int i = this.f26284b;
        while (i < this.f26285c && !C6958m0.m644I(this.f26283a[i])) {
            i++;
        }
        int i2 = this.f26284b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f26283a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f26284b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f26283a;
        int i3 = this.f26284b;
        String p = C6958m0.m613p(bArr2, i3, i - i3);
        this.f26284b = i;
        int i4 = this.f26285c;
        if (i == i4) {
            return p;
        }
        byte[] bArr3 = this.f26283a;
        if (bArr3[i] == 13) {
            int i5 = i + 1;
            this.f26284b = i5;
            if (i5 == i4) {
                return p;
            }
        }
        int i6 = this.f26284b;
        if (bArr3[i6] == 10) {
            this.f26284b = i6 + 1;
        }
        return p;
    }

    /* renamed from: h */
    public int m723h() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        int i3 = i2 + 1;
        this.f26284b = i3;
        int i4 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i5 = i3 + 1;
        this.f26284b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        this.f26284b = i5 + 1;
        return ((bArr[i5] & 255) << 24) | i6;
    }

    /* renamed from: i */
    public short m722i() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        this.f26284b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: j */
    public long m721j() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        int i3 = i2 + 1;
        this.f26284b = i3;
        int i4 = i3 + 1;
        this.f26284b = i4;
        this.f26284b = i4 + 1;
        return (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24);
    }

    /* renamed from: k */
    public int m720k() {
        int h = m723h();
        if (h >= 0) {
            return h;
        }
        throw new IllegalStateException(outline.m3609p(29, "Top bit not zero: ", h));
    }

    /* renamed from: l */
    public int m719l() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        this.f26284b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: m */
    public long m718m() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        int i3 = i2 + 1;
        this.f26284b = i3;
        int i4 = i3 + 1;
        this.f26284b = i4;
        int i5 = i4 + 1;
        this.f26284b = i5;
        int i6 = i5 + 1;
        this.f26284b = i6;
        int i7 = i6 + 1;
        this.f26284b = i7;
        int i8 = i7 + 1;
        this.f26284b = i8;
        this.f26284b = i8 + 1;
        return ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48) | ((bArr[i3] & 255) << 40) | ((bArr[i4] & 255) << 32) | ((bArr[i5] & 255) << 24) | ((bArr[i6] & 255) << 16) | ((bArr[i7] & 255) << 8) | (bArr[i8] & 255);
    }

    /* renamed from: n */
    public String m717n() {
        if (m730a() == 0) {
            return null;
        }
        int i = this.f26284b;
        while (i < this.f26285c && this.f26283a[i] != 0) {
            i++;
        }
        byte[] bArr = this.f26283a;
        int i2 = this.f26284b;
        String p = C6958m0.m613p(bArr, i2, i - i2);
        this.f26284b = i;
        if (i < this.f26285c) {
            this.f26284b = i + 1;
        }
        return p;
    }

    /* renamed from: o */
    public String m716o(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f26284b;
        int i3 = (i2 + i) - 1;
        String p = C6958m0.m613p(this.f26283a, i2, (i3 >= this.f26285c || this.f26283a[i3] != 0) ? i : i - 1);
        this.f26284b += i;
        return p;
    }

    /* renamed from: p */
    public short m715p() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        this.f26284b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: q */
    public String m714q(int i) {
        return m713r(i, C1048c.f5976c);
    }

    /* renamed from: r */
    public String m713r(int i, Charset charset) {
        String str = new String(this.f26283a, this.f26284b, i, charset);
        this.f26284b += i;
        return str;
    }

    /* renamed from: s */
    public int m712s() {
        return (m711t() << 21) | (m711t() << 14) | (m711t() << 7) | m711t();
    }

    /* renamed from: t */
    public int m711t() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        this.f26284b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: u */
    public long m710u() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        int i3 = i2 + 1;
        this.f26284b = i3;
        int i4 = i3 + 1;
        this.f26284b = i4;
        this.f26284b = i4 + 1;
        return ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8) | (bArr[i4] & 255);
    }

    /* renamed from: v */
    public int m709v() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        int i3 = i2 + 1;
        this.f26284b = i3;
        int i4 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        this.f26284b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: w */
    public int m708w() {
        int f = m725f();
        if (f >= 0) {
            return f;
        }
        throw new IllegalStateException(outline.m3609p(29, "Top bit not zero: ", f));
    }

    /* renamed from: x */
    public long m707x() {
        long m = m718m();
        if (m >= 0) {
            return m;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Top bit not zero: ");
        sb.append(m);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: y */
    public int m706y() {
        byte[] bArr = this.f26283a;
        int i = this.f26284b;
        int i2 = i + 1;
        this.f26284b = i2;
        this.f26284b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: z */
    public long m705z() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f26283a[this.f26284b];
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
                if ((this.f26283a[this.f26284b + i] & 192) == 128) {
                    j = (j << 6) | (b & 63);
                } else {
                    StringBuilder sb = new StringBuilder(62);
                    sb.append("Invalid UTF-8 sequence continuation byte: ");
                    sb.append(j);
                    throw new NumberFormatException(sb.toString());
                }
            }
            this.f26284b += i2;
            return j;
        }
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("Invalid UTF-8 sequence first byte: ");
        sb2.append(j);
        throw new NumberFormatException(sb2.toString());
    }

    public ParsableByteArray(int i) {
        this.f26283a = new byte[i];
        this.f26285c = i;
    }

    public ParsableByteArray(byte[] bArr) {
        this.f26283a = bArr;
        this.f26285c = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i) {
        this.f26283a = bArr;
        this.f26285c = i;
    }
}
