package p063c.p118i.p119a.p120a.p165p2;

import java.nio.charset.Charset;
import java.util.Arrays;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: c.i.a.a.p2.b0 */
/* loaded from: classes.dex */
public final class C2419b0 {

    /* renamed from: a */
    private byte[] f10396a;

    /* renamed from: b */
    private int f10397b;

    /* renamed from: c */
    private int f10398c;

    public C2419b0() {
        this.f10396a = C2458p0.f10471f;
    }

    public C2419b0(int i) {
        this.f10396a = new byte[i];
        this.f10398c = i;
    }

    public C2419b0(byte[] bArr) {
        this.f10396a = bArr;
        this.f10398c = bArr.length;
    }

    public C2419b0(byte[] bArr, int i) {
        this.f10396a = bArr;
        this.f10398c = i;
    }

    /* renamed from: A */
    public String mo8850A(int i) {
        return mo8851B(i, C2623c.f11982c);
    }

    /* renamed from: B */
    public String mo8851B(int i, Charset charset) {
        String str = new String(this.f10396a, this.f10397b, i, charset);
        this.f10397b += i;
        return str;
    }

    /* renamed from: C */
    public int mo8852C() {
        return (mo8853D() << 21) | (mo8853D() << 14) | (mo8853D() << 7) | mo8853D();
    }

    /* renamed from: D */
    public int mo8853D() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        this.f10397b = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: E */
    public int mo8854E() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f10397b = i3 + 2;
        return i4;
    }

    /* renamed from: F */
    public long mo8855F() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = i3 + 1;
        this.f10397b = i4;
        this.f10397b = i4 + 1;
        return ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8) | (bArr[i4] & 255);
    }

    /* renamed from: G */
    public int mo8856G() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        this.f10397b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: H */
    public int mo8857H() {
        int mo8880n = mo8880n();
        if (mo8880n >= 0) {
            return mo8880n;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(mo8880n);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: I */
    public long mo8858I() {
        long mo8889w = mo8889w();
        if (mo8889w >= 0) {
            return mo8889w;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Top bit not zero: ");
        sb.append(mo8889w);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: J */
    public int mo8859J() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        this.f10397b = i2 + 1;
        return (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
    }

    /* renamed from: K */
    public long mo8860K() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f10396a[this.f10397b];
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
            if ((this.f10396a[this.f10397b + i] & 192) != 128) {
                StringBuilder sb2 = new StringBuilder(62);
                sb2.append("Invalid UTF-8 sequence continuation byte: ");
                sb2.append(j);
                throw new NumberFormatException(sb2.toString());
            }
            j = (j << 6) | (b & 63);
        }
        this.f10397b += i2;
        return j;
    }

    /* renamed from: L */
    public void mo8861L(int i) {
        mo8863N(mo8868b() < i ? new byte[i] : this.f10396a, i);
    }

    /* renamed from: M */
    public void mo8862M(byte[] bArr) {
        mo8863N(bArr, bArr.length);
    }

    /* renamed from: N */
    public void mo8863N(byte[] bArr, int i) {
        this.f10396a = bArr;
        this.f10398c = i;
        this.f10397b = 0;
    }

    /* renamed from: O */
    public void mo8864O(int i) {
        C2427f.m11762a(i >= 0 && i <= this.f10396a.length);
        this.f10398c = i;
    }

    /* renamed from: P */
    public void mo8865P(int i) {
        C2427f.m11762a(i >= 0 && i <= this.f10398c);
        this.f10397b = i;
    }

    /* renamed from: Q */
    public void mo8866Q(int i) {
        mo8865P(this.f10397b + i);
    }

    /* renamed from: a */
    public int mo8867a() {
        return this.f10398c - this.f10397b;
    }

    /* renamed from: b */
    public int mo8868b() {
        return this.f10396a.length;
    }

    /* renamed from: c */
    public void mo8869c(int i) {
        if (i > mo8868b()) {
            this.f10396a = Arrays.copyOf(this.f10396a, i);
        }
    }

    /* renamed from: d */
    public byte[] mo8870d() {
        return this.f10396a;
    }

    /* renamed from: e */
    public int mo8871e() {
        return this.f10397b;
    }

    /* renamed from: f */
    public int mo8872f() {
        return this.f10398c;
    }

    /* renamed from: g */
    public char mo8873g() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        return (char) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    /* renamed from: h */
    public int mo8874h() {
        return this.f10396a[this.f10397b] & 255;
    }

    /* renamed from: i */
    public void mo8875i(C2417a0 c2417a0, int i) {
        mo8876j(c2417a0.f10391a, 0, i);
        c2417a0.mo8845p(0);
    }

    /* renamed from: j */
    public void mo8876j(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f10396a, this.f10397b, bArr, i, i2);
        this.f10397b += i2;
    }

    /* renamed from: k */
    public String mo8877k(char c) {
        if (mo8867a() == 0) {
            return null;
        }
        int i = this.f10397b;
        while (i < this.f10398c && this.f10396a[i] != c) {
            i++;
        }
        byte[] bArr = this.f10396a;
        int i2 = this.f10397b;
        String m11902E = C2458p0.m11902E(bArr, i2, i - i2);
        this.f10397b = i;
        if (i < this.f10398c) {
            this.f10397b = i + 1;
        }
        return m11902E;
    }

    /* renamed from: l */
    public double mo8878l() {
        return Double.longBitsToDouble(mo8889w());
    }

    /* renamed from: m */
    public float mo8879m() {
        return Float.intBitsToFloat(mo8880n());
    }

    /* renamed from: n */
    public int mo8880n() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        this.f10397b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        this.f10397b = i5 + 1;
        return (bArr[i5] & 255) | i6;
    }

    /* renamed from: o */
    public int mo8881o() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        this.f10397b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: p */
    public String mo8882p() {
        if (mo8867a() == 0) {
            return null;
        }
        int i = this.f10397b;
        while (i < this.f10398c && !C2458p0.m11979q0(this.f10396a[i])) {
            i++;
        }
        int i2 = this.f10397b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f10396a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f10397b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f10396a;
        int i3 = this.f10397b;
        String m11902E = C2458p0.m11902E(bArr2, i3, i - i3);
        this.f10397b = i;
        int i4 = this.f10398c;
        if (i == i4) {
            return m11902E;
        }
        byte[] bArr3 = this.f10396a;
        if (bArr3[i] == 13) {
            int i5 = i + 1;
            this.f10397b = i5;
            if (i5 == i4) {
                return m11902E;
            }
        }
        int i6 = this.f10397b;
        if (bArr3[i6] == 10) {
            this.f10397b = i6 + 1;
        }
        return m11902E;
    }

    /* renamed from: q */
    public int mo8883q() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i5 = i3 + 1;
        this.f10397b = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        this.f10397b = i5 + 1;
        return ((bArr[i5] & 255) << 24) | i6;
    }

    /* renamed from: r */
    public long mo8884r() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = i3 + 1;
        this.f10397b = i4;
        int i5 = i4 + 1;
        this.f10397b = i5;
        int i6 = i5 + 1;
        this.f10397b = i6;
        int i7 = i6 + 1;
        this.f10397b = i7;
        int i8 = i7 + 1;
        this.f10397b = i8;
        this.f10397b = i8 + 1;
        return (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24) | ((bArr[i5] & 255) << 32) | ((bArr[i6] & 255) << 40) | ((bArr[i7] & 255) << 48) | ((bArr[i8] & 255) << 56);
    }

    /* renamed from: s */
    public short mo8885s() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        this.f10397b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | (bArr[i] & 255));
    }

    /* renamed from: t */
    public long mo8886t() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = i3 + 1;
        this.f10397b = i4;
        this.f10397b = i4 + 1;
        return (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24);
    }

    /* renamed from: u */
    public int mo8887u() {
        int mo8883q = mo8883q();
        if (mo8883q >= 0) {
            return mo8883q;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Top bit not zero: ");
        sb.append(mo8883q);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: v */
    public int mo8888v() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        this.f10397b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    /* renamed from: w */
    public long mo8889w() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        int i3 = i2 + 1;
        this.f10397b = i3;
        int i4 = i3 + 1;
        this.f10397b = i4;
        int i5 = i4 + 1;
        this.f10397b = i5;
        int i6 = i5 + 1;
        this.f10397b = i6;
        int i7 = i6 + 1;
        this.f10397b = i7;
        int i8 = i7 + 1;
        this.f10397b = i8;
        this.f10397b = i8 + 1;
        return ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48) | ((bArr[i3] & 255) << 40) | ((bArr[i4] & 255) << 32) | ((bArr[i5] & 255) << 24) | ((bArr[i6] & 255) << 16) | ((bArr[i7] & 255) << 8) | (bArr[i8] & 255);
    }

    /* renamed from: x */
    public String mo8890x() {
        return mo8877k((char) 0);
    }

    /* renamed from: y */
    public String mo8891y(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f10397b;
        int i3 = (i2 + i) - 1;
        String m11902E = C2458p0.m11902E(this.f10396a, i2, (i3 >= this.f10398c || this.f10396a[i3] != 0) ? i : i - 1);
        this.f10397b += i;
        return m11902E;
    }

    /* renamed from: z */
    public short mo8892z() {
        byte[] bArr = this.f10396a;
        int i = this.f10397b;
        int i2 = i + 1;
        this.f10397b = i2;
        this.f10397b = i2 + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }
}
