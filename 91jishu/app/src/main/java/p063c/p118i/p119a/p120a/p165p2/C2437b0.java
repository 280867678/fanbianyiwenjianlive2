package p063c.p118i.p119a.p120a.p165p2;

import java.nio.charset.Charset;
import java.util.Arrays;
import p063c.p118i.p182b.p183a.C2641c;

/* renamed from: c.i.a.a.p2.b0 */
/* loaded from: classes.dex */
public final class C2437b0 {

    /* renamed from: a */
    private byte[] f10402a;

    /* renamed from: b */
    private int f10403b;

    /* renamed from: c */
    private int f10404c;

    public C2437b0() {
        this.f10402a = C2476p0.f10477f;
    }

    public C2437b0(int i) {
        this.f10402a = new byte[i];
        this.f10404c = i;
    }

    public C2437b0(byte[] bArr) {
        this.f10402a = bArr;
        this.f10404c = bArr.length;
    }

    public C2437b0(byte[] bArr, int i) {
        this.f10402a = bArr;
        this.f10404c = i;
    }

    /* renamed from: A */
    public String m17624A(int i) {
        return m17623B(i, C2641c.f11988c);
    }

    /* renamed from: B */
    public String m17623B(int i, Charset charset) {
        String str = new String(this.f10402a, this.f10403b, i, charset);
        this.f10403b += i;
        return str;
    }

    /* renamed from: C */
    public int m17622C() {
        return (m17621D() << 21) | (m17621D() << 14) | (m17621D() << 7) | m17621D();
    }

    /* renamed from: D */
    public int m17621D() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        this.f10403b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: E */
    public int m17620E() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f10403b = i3 + 2;
        return i4;
    }

    /* renamed from: F */
    public long m17619F() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = i3 + 1;
        this.f10403b = i4;
        this.f10403b = i4 + 1;
        return ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8) | (bArr[i4] & 255);
    }

    /* renamed from: G */
    public int m17618G() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        this.f10403b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: H */
    public int m17617H() {
        int m17594n = m17594n();
        if (m17594n >= 0) {
            return m17594n;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(m17594n);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: I */
    public long m17616I() {
        long m17585w = m17585w();
        if (m17585w >= 0) {
            return m17585w;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Top bit not zero: ");
        sb.append(m17585w);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: J */
    public int m17615J() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        this.f10403b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: K */
    public long m17614K() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f10402a[this.f10403b];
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
        if (i2 == 0) {
            StringBuilder sb = new StringBuilder(55);
            sb.append("Invalid UTF-8 sequence first byte: ");
            sb.append(j);
            throw new NumberFormatException(sb.toString());
        }
        for (i = 1; i < i2; i++) {
            if ((this.f10402a[this.f10403b + i] & 192) != 128) {
                StringBuilder sb2 = new StringBuilder(62);
                sb2.append("Invalid UTF-8 sequence continuation byte: ");
                sb2.append(j);
                throw new NumberFormatException(sb2.toString());
            }
            j = (j << 6) | (b & 63);
        }
        this.f10403b += i2;
        return j;
    }

    /* renamed from: L */
    public void m17613L(int i) {
        m17611N(m17606b() < i ? new byte[i] : this.f10402a, i);
    }

    /* renamed from: M */
    public void m17612M(byte[] bArr) {
        m17611N(bArr, bArr.length);
    }

    /* renamed from: N */
    public void m17611N(byte[] bArr, int i) {
        this.f10402a = bArr;
        this.f10404c = i;
        this.f10403b = 0;
    }

    /* renamed from: O */
    public void m17610O(int i) {
        C2445f.m17564a(i >= 0 && i <= this.f10402a.length);
        this.f10404c = i;
    }

    /* renamed from: P */
    public void m17609P(int i) {
        C2445f.m17564a(i >= 0 && i <= this.f10404c);
        this.f10403b = i;
    }

    /* renamed from: Q */
    public void m17608Q(int i) {
        m17609P(this.f10403b + i);
    }

    /* renamed from: a */
    public int m17607a() {
        return this.f10404c - this.f10403b;
    }

    /* renamed from: b */
    public int m17606b() {
        return this.f10402a.length;
    }

    /* renamed from: c */
    public void m17605c(int i) {
        if (i > m17606b()) {
            this.f10402a = Arrays.copyOf(this.f10402a, i);
        }
    }

    /* renamed from: d */
    public byte[] m17604d() {
        return this.f10402a;
    }

    /* renamed from: e */
    public int m17603e() {
        return this.f10403b;
    }

    /* renamed from: f */
    public int m17602f() {
        return this.f10404c;
    }

    /* renamed from: g */
    public char m17601g() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: h */
    public int m17600h() {
        return this.f10402a[this.f10403b] & 255;
    }

    /* renamed from: i */
    public void m17599i(C2435a0 c2435a0, int i) {
        m17598j(c2435a0.f10397a, 0, i);
        c2435a0.m17628p(0);
    }

    /* renamed from: j */
    public void m17598j(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f10402a, this.f10403b, bArr, i, i2);
        this.f10403b += i2;
    }

    /* renamed from: k */
    public String m17597k(char c) {
        if (m17607a() == 0) {
            return null;
        }
        int i = this.f10403b;
        while (i < this.f10404c && this.f10402a[i] != c) {
            i++;
        }
        byte[] bArr = this.f10402a;
        int i2 = this.f10403b;
        String m17447E = C2476p0.m17447E(bArr, i2, i - i2);
        this.f10403b = i;
        if (i < this.f10404c) {
            this.f10403b = i + 1;
        }
        return m17447E;
    }

    /* renamed from: l */
    public double m17596l() {
        return Double.longBitsToDouble(m17585w());
    }

    /* renamed from: m */
    public float m17595m() {
        return Float.intBitsToFloat(m17594n());
    }

    /* renamed from: n */
    public int m17594n() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        this.f10403b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        this.f10403b = i5 + 1;
        return (bArr[i5] & 255) | i6;
    }

    /* renamed from: o */
    public int m17593o() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        this.f10403b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: p */
    public String m17592p() {
        if (m17607a() == 0) {
            return null;
        }
        int i = this.f10403b;
        while (i < this.f10404c && !C2476p0.m17370q0(this.f10402a[i])) {
            i++;
        }
        int i2 = this.f10403b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f10402a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f10403b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f10402a;
        int i3 = this.f10403b;
        String m17447E = C2476p0.m17447E(bArr2, i3, i - i3);
        this.f10403b = i;
        int i4 = this.f10404c;
        if (i == i4) {
            return m17447E;
        }
        byte[] bArr3 = this.f10402a;
        if (bArr3[i] == 13) {
            int i5 = i + 1;
            this.f10403b = i5;
            if (i5 == i4) {
                return m17447E;
            }
        }
        int i6 = this.f10403b;
        if (bArr3[i6] == 10) {
            this.f10403b = i6 + 1;
        }
        return m17447E;
    }

    /* renamed from: q */
    public int m17591q() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i5 = i3 + 1;
        this.f10403b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        this.f10403b = i5 + 1;
        return ((bArr[i5] & 255) << 24) | i6;
    }

    /* renamed from: r */
    public long m17590r() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = i3 + 1;
        this.f10403b = i4;
        int i5 = i4 + 1;
        this.f10403b = i5;
        int i6 = i5 + 1;
        this.f10403b = i6;
        int i7 = i6 + 1;
        this.f10403b = i7;
        int i8 = i7 + 1;
        this.f10403b = i8;
        this.f10403b = i8 + 1;
        return (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24) | ((bArr[i5] & 255) << 32) | ((bArr[i6] & 255) << 40) | ((bArr[i7] & 255) << 48) | ((bArr[i8] & 255) << 56);
    }

    /* renamed from: s */
    public short m17589s() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        this.f10403b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: t */
    public long m17588t() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = i3 + 1;
        this.f10403b = i4;
        this.f10403b = i4 + 1;
        return (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24);
    }

    /* renamed from: u */
    public int m17587u() {
        int m17591q = m17591q();
        if (m17591q >= 0) {
            return m17591q;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(m17591q);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: v */
    public int m17586v() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        this.f10403b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: w */
    public long m17585w() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        int i3 = i2 + 1;
        this.f10403b = i3;
        int i4 = i3 + 1;
        this.f10403b = i4;
        int i5 = i4 + 1;
        this.f10403b = i5;
        int i6 = i5 + 1;
        this.f10403b = i6;
        int i7 = i6 + 1;
        this.f10403b = i7;
        int i8 = i7 + 1;
        this.f10403b = i8;
        this.f10403b = i8 + 1;
        return ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48) | ((bArr[i3] & 255) << 40) | ((bArr[i4] & 255) << 32) | ((bArr[i5] & 255) << 24) | ((bArr[i6] & 255) << 16) | ((bArr[i7] & 255) << 8) | (bArr[i8] & 255);
    }

    /* renamed from: x */
    public String m17584x() {
        return m17597k((char) 0);
    }

    /* renamed from: y */
    public String m17583y(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f10403b;
        int i3 = (i2 + i) - 1;
        String m17447E = C2476p0.m17447E(this.f10402a, i2, (i3 >= this.f10404c || this.f10402a[i3] != 0) ? i : i - 1);
        this.f10403b += i;
        return m17447E;
    }

    /* renamed from: z */
    public short m17582z() {
        byte[] bArr = this.f10402a;
        int i = this.f10403b;
        int i2 = i + 1;
        this.f10403b = i2;
        this.f10403b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }
}
