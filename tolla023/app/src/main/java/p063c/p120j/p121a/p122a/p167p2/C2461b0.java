package p063c.p120j.p121a.p122a.p167p2;

import java.nio.charset.Charset;
import java.util.Arrays;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: c.j.a.a.p2.b0 */
/* loaded from: classes.dex */
public final class C2461b0 {

    /* renamed from: a */
    private byte[] f10430a;

    /* renamed from: b */
    private int f10431b;

    /* renamed from: c */
    private int f10432c;

    public C2461b0() {
        this.f10430a = C2500p0.f10505f;
    }

    public C2461b0(int i) {
        this.f10430a = new byte[i];
        this.f10432c = i;
    }

    public C2461b0(byte[] bArr) {
        this.f10430a = bArr;
        this.f10432c = bArr.length;
    }

    public C2461b0(byte[] bArr, int i) {
        this.f10430a = bArr;
        this.f10432c = i;
    }

    /* renamed from: A */
    public String m18631A(int i) {
        return m18630B(i, C2665c.f12016c);
    }

    /* renamed from: B */
    public String m18630B(int i, Charset charset) {
        String str = new String(this.f10430a, this.f10431b, i, charset);
        this.f10431b += i;
        return str;
    }

    /* renamed from: C */
    public int m18629C() {
        return (m18628D() << 21) | (m18628D() << 14) | (m18628D() << 7) | m18628D();
    }

    /* renamed from: D */
    public int m18628D() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        this.f10431b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: E */
    public int m18627E() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f10431b = i3 + 2;
        return i4;
    }

    /* renamed from: F */
    public long m18626F() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = i3 + 1;
        this.f10431b = i4;
        this.f10431b = i4 + 1;
        return ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8) | (bArr[i4] & 255);
    }

    /* renamed from: G */
    public int m18625G() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        this.f10431b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: H */
    public int m18624H() {
        int m18601n = m18601n();
        if (m18601n >= 0) {
            return m18601n;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(m18601n);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: I */
    public long m18623I() {
        long m18592w = m18592w();
        if (m18592w >= 0) {
            return m18592w;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Top bit not zero: ");
        sb.append(m18592w);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: J */
    public int m18622J() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        this.f10431b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: K */
    public long m18621K() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f10430a[this.f10431b];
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
            if ((this.f10430a[this.f10431b + i] & 192) != 128) {
                StringBuilder sb2 = new StringBuilder(62);
                sb2.append("Invalid UTF-8 sequence continuation byte: ");
                sb2.append(j);
                throw new NumberFormatException(sb2.toString());
            }
            j = (j << 6) | (b & 63);
        }
        this.f10431b += i2;
        return j;
    }

    /* renamed from: L */
    public void m18620L(int i) {
        m18618N(m18613b() < i ? new byte[i] : this.f10430a, i);
    }

    /* renamed from: M */
    public void m18619M(byte[] bArr) {
        m18618N(bArr, bArr.length);
    }

    /* renamed from: N */
    public void m18618N(byte[] bArr, int i) {
        this.f10430a = bArr;
        this.f10432c = i;
        this.f10431b = 0;
    }

    /* renamed from: O */
    public void m18617O(int i) {
        C2469f.m18571a(i >= 0 && i <= this.f10430a.length);
        this.f10432c = i;
    }

    /* renamed from: P */
    public void m18616P(int i) {
        C2469f.m18571a(i >= 0 && i <= this.f10432c);
        this.f10431b = i;
    }

    /* renamed from: Q */
    public void m18615Q(int i) {
        m18616P(this.f10431b + i);
    }

    /* renamed from: a */
    public int m18614a() {
        return this.f10432c - this.f10431b;
    }

    /* renamed from: b */
    public int m18613b() {
        return this.f10430a.length;
    }

    /* renamed from: c */
    public void m18612c(int i) {
        if (i > m18613b()) {
            this.f10430a = Arrays.copyOf(this.f10430a, i);
        }
    }

    /* renamed from: d */
    public byte[] m18611d() {
        return this.f10430a;
    }

    /* renamed from: e */
    public int m18610e() {
        return this.f10431b;
    }

    /* renamed from: f */
    public int m18609f() {
        return this.f10432c;
    }

    /* renamed from: g */
    public char m18608g() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: h */
    public int m18607h() {
        return this.f10430a[this.f10431b] & 255;
    }

    /* renamed from: i */
    public void m18606i(C2459a0 c2459a0, int i) {
        m18605j(c2459a0.f10425a, 0, i);
        c2459a0.m18635p(0);
    }

    /* renamed from: j */
    public void m18605j(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f10430a, this.f10431b, bArr, i, i2);
        this.f10431b += i2;
    }

    /* renamed from: k */
    public String m18604k(char c) {
        if (m18614a() == 0) {
            return null;
        }
        int i = this.f10431b;
        while (i < this.f10432c && this.f10430a[i] != c) {
            i++;
        }
        byte[] bArr = this.f10430a;
        int i2 = this.f10431b;
        String m18454E = C2500p0.m18454E(bArr, i2, i - i2);
        this.f10431b = i;
        if (i < this.f10432c) {
            this.f10431b = i + 1;
        }
        return m18454E;
    }

    /* renamed from: l */
    public double m18603l() {
        return Double.longBitsToDouble(m18592w());
    }

    /* renamed from: m */
    public float m18602m() {
        return Float.intBitsToFloat(m18601n());
    }

    /* renamed from: n */
    public int m18601n() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        this.f10431b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        this.f10431b = i5 + 1;
        return (bArr[i5] & 255) | i6;
    }

    /* renamed from: o */
    public int m18600o() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        this.f10431b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: p */
    public String m18599p() {
        if (m18614a() == 0) {
            return null;
        }
        int i = this.f10431b;
        while (i < this.f10432c && !C2500p0.m18377q0(this.f10430a[i])) {
            i++;
        }
        int i2 = this.f10431b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f10430a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f10431b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f10430a;
        int i3 = this.f10431b;
        String m18454E = C2500p0.m18454E(bArr2, i3, i - i3);
        this.f10431b = i;
        int i4 = this.f10432c;
        if (i == i4) {
            return m18454E;
        }
        byte[] bArr3 = this.f10430a;
        if (bArr3[i] == 13) {
            int i5 = i + 1;
            this.f10431b = i5;
            if (i5 == i4) {
                return m18454E;
            }
        }
        int i6 = this.f10431b;
        if (bArr3[i6] == 10) {
            this.f10431b = i6 + 1;
        }
        return m18454E;
    }

    /* renamed from: q */
    public int m18598q() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i5 = i3 + 1;
        this.f10431b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        this.f10431b = i5 + 1;
        return ((bArr[i5] & 255) << 24) | i6;
    }

    /* renamed from: r */
    public long m18597r() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = i3 + 1;
        this.f10431b = i4;
        int i5 = i4 + 1;
        this.f10431b = i5;
        int i6 = i5 + 1;
        this.f10431b = i6;
        int i7 = i6 + 1;
        this.f10431b = i7;
        int i8 = i7 + 1;
        this.f10431b = i8;
        this.f10431b = i8 + 1;
        return (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24) | ((bArr[i5] & 255) << 32) | ((bArr[i6] & 255) << 40) | ((bArr[i7] & 255) << 48) | ((bArr[i8] & 255) << 56);
    }

    /* renamed from: s */
    public short m18596s() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        this.f10431b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: t */
    public long m18595t() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = i3 + 1;
        this.f10431b = i4;
        this.f10431b = i4 + 1;
        return (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24);
    }

    /* renamed from: u */
    public int m18594u() {
        int m18598q = m18598q();
        if (m18598q >= 0) {
            return m18598q;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(m18598q);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: v */
    public int m18593v() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        this.f10431b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: w */
    public long m18592w() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        int i3 = i2 + 1;
        this.f10431b = i3;
        int i4 = i3 + 1;
        this.f10431b = i4;
        int i5 = i4 + 1;
        this.f10431b = i5;
        int i6 = i5 + 1;
        this.f10431b = i6;
        int i7 = i6 + 1;
        this.f10431b = i7;
        int i8 = i7 + 1;
        this.f10431b = i8;
        this.f10431b = i8 + 1;
        return ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48) | ((bArr[i3] & 255) << 40) | ((bArr[i4] & 255) << 32) | ((bArr[i5] & 255) << 24) | ((bArr[i6] & 255) << 16) | ((bArr[i7] & 255) << 8) | (bArr[i8] & 255);
    }

    /* renamed from: x */
    public String m18591x() {
        return m18604k((char) 0);
    }

    /* renamed from: y */
    public String m18590y(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f10431b;
        int i3 = (i2 + i) - 1;
        String m18454E = C2500p0.m18454E(this.f10430a, i2, (i3 >= this.f10432c || this.f10430a[i3] != 0) ? i : i - 1);
        this.f10431b += i;
        return m18454E;
    }

    /* renamed from: z */
    public short m18589z() {
        byte[] bArr = this.f10430a;
        int i = this.f10431b;
        int i2 = i + 1;
        this.f10431b = i2;
        this.f10431b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }
}
