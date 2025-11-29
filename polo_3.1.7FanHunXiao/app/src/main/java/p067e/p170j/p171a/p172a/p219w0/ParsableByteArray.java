package p067e.p170j.p171a.p172a.p219w0;

import android.support.annotation.Nullable;
import com.flurry.android.Constants;
import java.nio.charset.Charset;

/* renamed from: e.j.a.a.w0.v */
/* loaded from: classes.dex */
public final class ParsableByteArray {

    /* renamed from: a */
    public byte[] f16474a;

    /* renamed from: b */
    public int f16475b;

    /* renamed from: c */
    public int f16476c;

    public ParsableByteArray() {
        this.f16474a = C4643i0.f16428f;
    }

    /* renamed from: A */
    public int m6132A() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        return (bArr[i2] & Constants.UNKNOWN) | ((bArr[i] & Constants.UNKNOWN) << 8);
    }

    /* renamed from: B */
    public long m6131B() {
        int i;
        int i2;
        byte b;
        int i3;
        long j = this.f16474a[this.f16475b];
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
                if ((this.f16474a[this.f16475b + i] & 192) == 128) {
                    j = (j << 6) | (b & 63);
                } else {
                    throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
                }
            }
            this.f16475b += i2;
            return j;
        }
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
    }

    /* renamed from: C */
    public void m6130C() {
        this.f16475b = 0;
        this.f16476c = 0;
    }

    /* renamed from: a */
    public void m6125a(byte[] bArr) {
        m6124a(bArr, bArr.length);
    }

    /* renamed from: b */
    public int m6122b() {
        return this.f16474a.length;
    }

    /* renamed from: c */
    public void m6119c(int i) {
        m6124a(m6122b() < i ? new byte[i] : this.f16474a, i);
    }

    /* renamed from: d */
    public int m6118d() {
        return this.f16476c;
    }

    /* renamed from: e */
    public void m6115e(int i) {
        Assertions.m6343a(i >= 0 && i <= this.f16476c);
        this.f16475b = i;
    }

    /* renamed from: f */
    public void m6113f(int i) {
        m6115e(this.f16475b + i);
    }

    /* renamed from: g */
    public double m6112g() {
        return Double.longBitsToDouble(m6102q());
    }

    /* renamed from: h */
    public float m6111h() {
        return Float.intBitsToFloat(m6110i());
    }

    /* renamed from: i */
    public int m6110i() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        int i3 = ((bArr[i] & Constants.UNKNOWN) << 24) | ((bArr[i2] & Constants.UNKNOWN) << 16);
        int i4 = this.f16475b;
        this.f16475b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & Constants.UNKNOWN) << 8);
        int i6 = this.f16475b;
        this.f16475b = i6 + 1;
        return (bArr[i6] & Constants.UNKNOWN) | i5;
    }

    /* renamed from: j */
    public int m6109j() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        int i3 = (((bArr[i] & Constants.UNKNOWN) << 24) >> 8) | ((bArr[i2] & Constants.UNKNOWN) << 8);
        int i4 = this.f16475b;
        this.f16475b = i4 + 1;
        return (bArr[i4] & Constants.UNKNOWN) | i3;
    }

    @Nullable
    /* renamed from: k */
    public String m6108k() {
        if (m6129a() == 0) {
            return null;
        }
        int i = this.f16475b;
        while (i < this.f16476c && !C4643i0.m6223g(this.f16474a[i])) {
            i++;
        }
        int i2 = this.f16475b;
        if (i - i2 >= 3) {
            byte[] bArr = this.f16474a;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f16475b = i2 + 3;
            }
        }
        byte[] bArr2 = this.f16474a;
        int i3 = this.f16475b;
        String a = C4643i0.m6251a(bArr2, i3, i - i3);
        this.f16475b = i;
        int i4 = this.f16475b;
        int i5 = this.f16476c;
        if (i4 == i5) {
            return a;
        }
        if (this.f16474a[i4] == 13) {
            this.f16475b = i4 + 1;
            if (this.f16475b == i5) {
                return a;
            }
        }
        byte[] bArr3 = this.f16474a;
        int i6 = this.f16475b;
        if (bArr3[i6] == 10) {
            this.f16475b = i6 + 1;
        }
        return a;
    }

    /* renamed from: l */
    public int m6107l() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = bArr[i] & Constants.UNKNOWN;
        int i3 = this.f16475b;
        this.f16475b = i3 + 1;
        int i4 = i2 | ((bArr[i3] & Constants.UNKNOWN) << 8);
        int i5 = this.f16475b;
        this.f16475b = i5 + 1;
        int i6 = i4 | ((bArr[i5] & Constants.UNKNOWN) << 16);
        int i7 = this.f16475b;
        this.f16475b = i7 + 1;
        return ((bArr[i7] & Constants.UNKNOWN) << 24) | i6;
    }

    /* renamed from: m */
    public long m6106m() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f16475b;
        this.f16475b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f16475b;
        this.f16475b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 24);
        int i5 = this.f16475b;
        this.f16475b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 32);
        int i6 = this.f16475b;
        this.f16475b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 40);
        int i7 = this.f16475b;
        this.f16475b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 48);
        int i8 = this.f16475b;
        this.f16475b = i8 + 1;
        return j6 | ((255 & bArr[i8]) << 56);
    }

    /* renamed from: n */
    public long m6105n() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        long j = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i3 = this.f16475b;
        this.f16475b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 16);
        int i4 = this.f16475b;
        this.f16475b = i4 + 1;
        return j2 | ((255 & bArr[i4]) << 24);
    }

    /* renamed from: o */
    public int m6104o() {
        int l = m6107l();
        if (l >= 0) {
            return l;
        }
        throw new IllegalStateException("Top bit not zero: " + l);
    }

    /* renamed from: p */
    public int m6103p() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = bArr[i] & Constants.UNKNOWN;
        int i3 = this.f16475b;
        this.f16475b = i3 + 1;
        return ((bArr[i3] & Constants.UNKNOWN) << 8) | i2;
    }

    /* renamed from: q */
    public long m6102q() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i2] & 255) << 48);
        int i3 = this.f16475b;
        this.f16475b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 40);
        int i4 = this.f16475b;
        this.f16475b = i4 + 1;
        long j3 = j2 | ((bArr[i4] & 255) << 32);
        int i5 = this.f16475b;
        this.f16475b = i5 + 1;
        long j4 = j3 | ((bArr[i5] & 255) << 24);
        int i6 = this.f16475b;
        this.f16475b = i6 + 1;
        long j5 = j4 | ((bArr[i6] & 255) << 16);
        int i7 = this.f16475b;
        this.f16475b = i7 + 1;
        long j6 = j5 | ((bArr[i7] & 255) << 8);
        int i8 = this.f16475b;
        this.f16475b = i8 + 1;
        return j6 | (255 & bArr[i8]);
    }

    @Nullable
    /* renamed from: r */
    public String m6101r() {
        if (m6129a() == 0) {
            return null;
        }
        int i = this.f16475b;
        while (i < this.f16476c && this.f16474a[i] != 0) {
            i++;
        }
        byte[] bArr = this.f16474a;
        int i2 = this.f16475b;
        String a = C4643i0.m6251a(bArr, i2, i - i2);
        this.f16475b = i;
        int i3 = this.f16475b;
        if (i3 < this.f16476c) {
            this.f16475b = i3 + 1;
        }
        return a;
    }

    /* renamed from: s */
    public short m6100s() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        return (short) ((bArr[i2] & Constants.UNKNOWN) | ((bArr[i] & Constants.UNKNOWN) << 8));
    }

    /* renamed from: t */
    public int m6099t() {
        return (m6098u() << 21) | (m6098u() << 14) | (m6098u() << 7) | m6098u();
    }

    /* renamed from: u */
    public int m6098u() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        return bArr[i] & Constants.UNKNOWN;
    }

    /* renamed from: v */
    public int m6097v() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        int i3 = (bArr[i2] & Constants.UNKNOWN) | ((bArr[i] & Constants.UNKNOWN) << 8);
        this.f16475b += 2;
        return i3;
    }

    /* renamed from: w */
    public long m6096w() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        long j = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i3 = this.f16475b;
        this.f16475b = i3 + 1;
        long j2 = j | ((bArr[i3] & 255) << 8);
        int i4 = this.f16475b;
        this.f16475b = i4 + 1;
        return j2 | (255 & bArr[i4]);
    }

    /* renamed from: x */
    public int m6095x() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        this.f16475b = i + 1;
        int i2 = this.f16475b;
        this.f16475b = i2 + 1;
        int i3 = ((bArr[i] & Constants.UNKNOWN) << 16) | ((bArr[i2] & Constants.UNKNOWN) << 8);
        int i4 = this.f16475b;
        this.f16475b = i4 + 1;
        return (bArr[i4] & Constants.UNKNOWN) | i3;
    }

    /* renamed from: y */
    public int m6094y() {
        int i = m6110i();
        if (i >= 0) {
            return i;
        }
        throw new IllegalStateException("Top bit not zero: " + i);
    }

    /* renamed from: z */
    public long m6093z() {
        long q = m6102q();
        if (q >= 0) {
            return q;
        }
        throw new IllegalStateException("Top bit not zero: " + q);
    }

    /* renamed from: a */
    public void m6124a(byte[] bArr, int i) {
        this.f16474a = bArr;
        this.f16476c = i;
        this.f16475b = 0;
    }

    /* renamed from: b */
    public String m6121b(int i) {
        return m6127a(i, Charset.forName("UTF-8"));
    }

    /* renamed from: c */
    public int m6120c() {
        return this.f16475b;
    }

    /* renamed from: d */
    public void m6117d(int i) {
        Assertions.m6343a(i >= 0 && i <= this.f16474a.length);
        this.f16476c = i;
    }

    /* renamed from: f */
    public int m6114f() {
        return this.f16474a[this.f16475b] & Constants.UNKNOWN;
    }

    public ParsableByteArray(int i) {
        this.f16474a = new byte[i];
        this.f16476c = i;
    }

    /* renamed from: e */
    public char m6116e() {
        byte[] bArr = this.f16474a;
        int i = this.f16475b;
        return (char) ((bArr[i + 1] & Constants.UNKNOWN) | ((bArr[i] & Constants.UNKNOWN) << 8));
    }

    /* renamed from: a */
    public int m6129a() {
        return this.f16476c - this.f16475b;
    }

    public ParsableByteArray(byte[] bArr) {
        this.f16474a = bArr;
        this.f16476c = bArr.length;
    }

    /* renamed from: a */
    public void m6126a(ParsableBitArray uVar, int i) {
        m6123a(uVar.f16470a, 0, i);
        uVar.m6141b(0);
    }

    /* renamed from: a */
    public void m6123a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f16474a, this.f16475b, bArr, i, i2);
        this.f16475b += i2;
    }

    public ParsableByteArray(byte[] bArr, int i) {
        this.f16474a = bArr;
        this.f16476c = i;
    }

    /* renamed from: a */
    public String m6127a(int i, Charset charset) {
        String str = new String(this.f16474a, this.f16475b, i, charset);
        this.f16475b += i;
        return str;
    }

    /* renamed from: a */
    public String m6128a(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = (this.f16475b + i) - 1;
        String a = C4643i0.m6251a(this.f16474a, this.f16475b, (i2 >= this.f16476c || this.f16474a[i2] != 0) ? i : i - 1);
        this.f16475b += i;
        return a;
    }
}
