package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ShortBuffer;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.c2.h0 */
/* loaded from: classes.dex */
final class C1723h0 {

    /* renamed from: a */
    private final int f7467a;

    /* renamed from: b */
    private final int f7468b;

    /* renamed from: c */
    private final float f7469c;

    /* renamed from: d */
    private final float f7470d;

    /* renamed from: e */
    private final float f7471e;

    /* renamed from: f */
    private final int f7472f;

    /* renamed from: g */
    private final int f7473g;

    /* renamed from: h */
    private final int f7474h;

    /* renamed from: i */
    private final short[] f7475i;

    /* renamed from: j */
    private short[] f7476j;

    /* renamed from: k */
    private int f7477k;

    /* renamed from: l */
    private short[] f7478l;

    /* renamed from: m */
    private int f7479m;

    /* renamed from: n */
    private short[] f7480n;

    /* renamed from: o */
    private int f7481o;

    /* renamed from: p */
    private int f7482p;

    /* renamed from: q */
    private int f7483q;

    /* renamed from: r */
    private int f7484r;

    /* renamed from: s */
    private int f7485s;

    /* renamed from: t */
    private int f7486t;

    /* renamed from: u */
    private int f7487u;

    /* renamed from: v */
    private int f7488v;

    public C1723h0(int i, int i2, float f, float f2, int i3) {
        this.f7467a = i;
        this.f7468b = i2;
        this.f7469c = f;
        this.f7470d = f2;
        this.f7471e = i / i3;
        this.f7472f = i / 400;
        int i4 = i / 65;
        this.f7473g = i4;
        int i5 = i4 * 2;
        this.f7474h = i5;
        this.f7475i = new short[i5];
        this.f7476j = new short[i5 * i2];
        this.f7478l = new short[i5 * i2];
        this.f7480n = new short[i5 * i2];
    }

    /* renamed from: a */
    private void m21148a(float f, int i) {
        int i2;
        int i3;
        if (this.f7479m == i) {
            return;
        }
        int i4 = this.f7467a;
        int i5 = (int) (i4 / f);
        while (true) {
            if (i5 <= 16384 && i4 <= 16384) {
                break;
            }
            i5 /= 2;
            i4 /= 2;
        }
        m21134o(i);
        int i6 = 0;
        while (true) {
            int i7 = this.f7481o;
            boolean z = true;
            if (i6 >= i7 - 1) {
                m21128u(i7 - 1);
                return;
            }
            while (true) {
                i2 = this.f7482p;
                int i8 = (i2 + 1) * i5;
                i3 = this.f7483q;
                if (i8 <= i3 * i4) {
                    break;
                }
                this.f7478l = m21143f(this.f7478l, this.f7479m, 1);
                int i9 = 0;
                while (true) {
                    int i10 = this.f7468b;
                    if (i9 < i10) {
                        this.f7478l[(this.f7479m * i10) + i9] = m21135n(this.f7480n, (i10 * i6) + i9, i4, i5);
                        i9++;
                    }
                }
                this.f7483q++;
                this.f7479m++;
            }
            int i11 = i2 + 1;
            this.f7482p = i11;
            if (i11 == i4) {
                this.f7482p = 0;
                if (i3 != i5) {
                    z = false;
                }
                C2469f.m18566f(z);
                this.f7483q = 0;
            }
            i6++;
        }
    }

    /* renamed from: b */
    private void m21147b(float f) {
        int m21126w;
        int i = this.f7477k;
        if (i < this.f7474h) {
            return;
        }
        int i2 = 0;
        do {
            if (this.f7484r > 0) {
                m21126w = m21146c(i2);
            } else {
                int m21142g = m21142g(this.f7476j, i2);
                int i3 = (f > 1.0d ? 1 : (f == 1.0d ? 0 : -1));
                short[] sArr = this.f7476j;
                m21126w = i3 > 0 ? m21142g + m21126w(sArr, i2, f, m21142g) : m21136m(sArr, i2, f, m21142g);
            }
            i2 += m21126w;
        } while (this.f7474h + i2 <= i);
        m21127v(i2);
    }

    /* renamed from: c */
    private int m21146c(int i) {
        int min = Math.min(this.f7474h, this.f7484r);
        m21145d(this.f7476j, i, min);
        this.f7484r -= min;
        return min;
    }

    /* renamed from: d */
    private void m21145d(short[] sArr, int i, int i2) {
        short[] m21143f = m21143f(this.f7478l, this.f7479m, i2);
        this.f7478l = m21143f;
        int i3 = this.f7468b;
        System.arraycopy(sArr, i * i3, m21143f, this.f7479m * i3, i3 * i2);
        this.f7479m += i2;
    }

    /* renamed from: e */
    private void m21144e(short[] sArr, int i, int i2) {
        int i3 = this.f7474h / i2;
        int i4 = this.f7468b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f7475i[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: f */
    private short[] m21143f(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f7468b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: g */
    private int m21142g(short[] sArr, int i) {
        int i2;
        int i3 = this.f7467a;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f7468b == 1 && i4 == 1) {
            i2 = m21141h(sArr, i, this.f7472f, this.f7473g);
        } else {
            m21144e(sArr, i, i4);
            int m21141h = m21141h(this.f7475i, 0, this.f7472f / i4, this.f7473g / i4);
            if (i4 != 1) {
                int i5 = m21141h * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f7472f;
                if (i7 < i9) {
                    i7 = i9;
                }
                int i10 = this.f7473g;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f7468b == 1) {
                    i2 = m21141h(sArr, i, i7, i8);
                } else {
                    m21144e(sArr, i, 1);
                    i2 = m21141h(this.f7475i, 0, i7, i8);
                }
            } else {
                i2 = m21141h;
            }
        }
        int i11 = m21132q(this.f7487u, this.f7488v) ? this.f7485s : i2;
        this.f7486t = this.f7487u;
        this.f7485s = i2;
        return i11;
    }

    /* renamed from: h */
    private int m21141h(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f7468b;
        int i5 = 1;
        int i6 = 255;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                i9 += Math.abs(sArr[i4 + i10] - sArr[(i4 + i2) + i10]);
            }
            if (i9 * i7 < i5 * i2) {
                i7 = i2;
                i5 = i9;
            }
            if (i9 * i6 > i8 * i2) {
                i6 = i2;
                i8 = i9;
            }
            i2++;
        }
        this.f7487u = i5 / i7;
        this.f7488v = i8 / i6;
        return i7;
    }

    /* renamed from: m */
    private int m21136m(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f7484r = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] m21143f = m21143f(this.f7478l, this.f7479m, i4);
        this.f7478l = m21143f;
        int i5 = this.f7468b;
        System.arraycopy(sArr, i * i5, m21143f, this.f7479m * i5, i5 * i2);
        m21133p(i3, this.f7468b, this.f7478l, this.f7479m + i2, sArr, i + i2, sArr, i);
        this.f7479m += i4;
        return i3;
    }

    /* renamed from: n */
    private short m21135n(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f7468b];
        int i4 = this.f7483q * i2;
        int i5 = this.f7482p;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: o */
    private void m21134o(int i) {
        int i2 = this.f7479m - i;
        short[] m21143f = m21143f(this.f7480n, this.f7481o, i2);
        this.f7480n = m21143f;
        short[] sArr = this.f7478l;
        int i3 = this.f7468b;
        System.arraycopy(sArr, i * i3, m21143f, this.f7481o * i3, i3 * i2);
        this.f7479m = i;
        this.f7481o += i2;
    }

    /* renamed from: p */
    private static void m21133p(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    /* renamed from: q */
    private boolean m21132q(int i, int i2) {
        return i != 0 && this.f7485s != 0 && i2 <= i * 3 && i * 2 > this.f7486t * 3;
    }

    /* renamed from: r */
    private void m21131r() {
        int i = this.f7479m;
        float f = this.f7469c;
        float f2 = this.f7470d;
        float f3 = f / f2;
        float f4 = this.f7471e * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m21147b(f3);
        } else {
            m21145d(this.f7476j, 0, this.f7477k);
            this.f7477k = 0;
        }
        if (f4 != 1.0f) {
            m21148a(f4, i);
        }
    }

    /* renamed from: u */
    private void m21128u(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.f7480n;
        int i2 = this.f7468b;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.f7481o - i) * i2);
        this.f7481o -= i;
    }

    /* renamed from: v */
    private void m21127v(int i) {
        int i2 = this.f7477k - i;
        short[] sArr = this.f7476j;
        int i3 = this.f7468b;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f7477k = i2;
    }

    /* renamed from: w */
    private int m21126w(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f7484r = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] m21143f = m21143f(this.f7478l, this.f7479m, i3);
        this.f7478l = m21143f;
        m21133p(i3, this.f7468b, m21143f, this.f7479m, sArr, i, sArr, i + i2);
        this.f7479m += i3;
        return i3;
    }

    /* renamed from: i */
    public void m21140i() {
        this.f7477k = 0;
        this.f7479m = 0;
        this.f7481o = 0;
        this.f7482p = 0;
        this.f7483q = 0;
        this.f7484r = 0;
        this.f7485s = 0;
        this.f7486t = 0;
        this.f7487u = 0;
        this.f7488v = 0;
    }

    /* renamed from: j */
    public void m21139j(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f7468b, this.f7479m);
        shortBuffer.put(this.f7478l, 0, this.f7468b * min);
        int i = this.f7479m - min;
        this.f7479m = i;
        short[] sArr = this.f7478l;
        int i2 = this.f7468b;
        System.arraycopy(sArr, min * i2, sArr, 0, i * i2);
    }

    /* renamed from: k */
    public int m21138k() {
        return this.f7479m * this.f7468b * 2;
    }

    /* renamed from: l */
    public int m21137l() {
        return this.f7477k * this.f7468b * 2;
    }

    /* renamed from: s */
    public void m21130s() {
        int i;
        int i2 = this.f7477k;
        float f = this.f7469c;
        float f2 = this.f7470d;
        int i3 = this.f7479m + ((int) ((((i2 / (f / f2)) + this.f7481o) / (this.f7471e * f2)) + 0.5f));
        this.f7476j = m21143f(this.f7476j, i2, (this.f7474h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f7474h;
            int i5 = this.f7468b;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f7476j[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f7477k += i * 2;
        m21131r();
        if (this.f7479m > i3) {
            this.f7479m = i3;
        }
        this.f7477k = 0;
        this.f7484r = 0;
        this.f7481o = 0;
    }

    /* renamed from: t */
    public void m21129t(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f7468b;
        int i2 = remaining / i;
        short[] m21143f = m21143f(this.f7476j, this.f7477k, i2);
        this.f7476j = m21143f;
        shortBuffer.get(m21143f, this.f7477k * this.f7468b, ((i * i2) * 2) / 2);
        this.f7477k += i2;
        m21131r();
    }
}
