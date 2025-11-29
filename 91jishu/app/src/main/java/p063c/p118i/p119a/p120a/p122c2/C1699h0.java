package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ShortBuffer;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.c2.h0 */
/* loaded from: classes.dex */
final class C1699h0 {

    /* renamed from: a */
    private final int f7439a;

    /* renamed from: b */
    private final int f7440b;

    /* renamed from: c */
    private final float f7441c;

    /* renamed from: d */
    private final float f7442d;

    /* renamed from: e */
    private final float f7443e;

    /* renamed from: f */
    private final int f7444f;

    /* renamed from: g */
    private final int f7445g;

    /* renamed from: h */
    private final int f7446h;

    /* renamed from: i */
    private final short[] f7447i;

    /* renamed from: j */
    private short[] f7448j;

    /* renamed from: k */
    private int f7449k;

    /* renamed from: l */
    private short[] f7450l;

    /* renamed from: m */
    private int f7451m;

    /* renamed from: n */
    private short[] f7452n;

    /* renamed from: o */
    private int f7453o;

    /* renamed from: p */
    private int f7454p;

    /* renamed from: q */
    private int f7455q;

    /* renamed from: r */
    private int f7456r;

    /* renamed from: s */
    private int f7457s;

    /* renamed from: t */
    private int f7458t;

    /* renamed from: u */
    private int f7459u;

    /* renamed from: v */
    private int f7460v;

    public C1699h0(int i, int i2, float f, float f2, int i3) {
        this.f7439a = i;
        this.f7440b = i2;
        this.f7441c = f;
        this.f7442d = f2;
        this.f7443e = i / i3;
        this.f7444f = i / 400;
        int i4 = i / 65;
        this.f7445g = i4;
        int i5 = i4 * 2;
        this.f7446h = i5;
        this.f7447i = new short[i5];
        this.f7448j = new short[i5 * i2];
        this.f7450l = new short[i5 * i2];
        this.f7452n = new short[i5 * i2];
    }

    /* renamed from: a */
    private void m20141a(float f, int i) {
        int i2;
        int i3;
        if (this.f7451m == i) {
            return;
        }
        int i4 = this.f7439a;
        int i5 = (int) (i4 / f);
        while (true) {
            if (i5 <= 16384 && i4 <= 16384) {
                break;
            }
            i5 /= 2;
            i4 /= 2;
        }
        m20127o(i);
        int i6 = 0;
        while (true) {
            int i7 = this.f7453o;
            boolean z = true;
            if (i6 >= i7 - 1) {
                m20121u(i7 - 1);
                return;
            }
            while (true) {
                i2 = this.f7454p;
                int i8 = (i2 + 1) * i5;
                i3 = this.f7455q;
                if (i8 <= i3 * i4) {
                    break;
                }
                this.f7450l = m20136f(this.f7450l, this.f7451m, 1);
                int i9 = 0;
                while (true) {
                    int i10 = this.f7440b;
                    if (i9 < i10) {
                        this.f7450l[(this.f7451m * i10) + i9] = m20128n(this.f7452n, (i10 * i6) + i9, i4, i5);
                        i9++;
                    }
                }
                this.f7455q++;
                this.f7451m++;
            }
            int i11 = i2 + 1;
            this.f7454p = i11;
            if (i11 == i4) {
                this.f7454p = 0;
                if (i3 != i5) {
                    z = false;
                }
                C2445f.m17559f(z);
                this.f7455q = 0;
            }
            i6++;
        }
    }

    /* renamed from: b */
    private void m20140b(float f) {
        int m20119w;
        int i = this.f7449k;
        if (i < this.f7446h) {
            return;
        }
        int i2 = 0;
        do {
            if (this.f7456r > 0) {
                m20119w = m20139c(i2);
            } else {
                int m20135g = m20135g(this.f7448j, i2);
                int i3 = (f > 1.0d ? 1 : (f == 1.0d ? 0 : -1));
                short[] sArr = this.f7448j;
                m20119w = i3 > 0 ? m20135g + m20119w(sArr, i2, f, m20135g) : m20129m(sArr, i2, f, m20135g);
            }
            i2 += m20119w;
        } while (this.f7446h + i2 <= i);
        m20120v(i2);
    }

    /* renamed from: c */
    private int m20139c(int i) {
        int min = Math.min(this.f7446h, this.f7456r);
        m20138d(this.f7448j, i, min);
        this.f7456r -= min;
        return min;
    }

    /* renamed from: d */
    private void m20138d(short[] sArr, int i, int i2) {
        short[] m20136f = m20136f(this.f7450l, this.f7451m, i2);
        this.f7450l = m20136f;
        int i3 = this.f7440b;
        System.arraycopy(sArr, i * i3, m20136f, this.f7451m * i3, i3 * i2);
        this.f7451m += i2;
    }

    /* renamed from: e */
    private void m20137e(short[] sArr, int i, int i2) {
        int i3 = this.f7446h / i2;
        int i4 = this.f7440b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f7447i[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: f */
    private short[] m20136f(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f7440b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: g */
    private int m20135g(short[] sArr, int i) {
        int i2;
        int i3 = this.f7439a;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f7440b == 1 && i4 == 1) {
            i2 = m20134h(sArr, i, this.f7444f, this.f7445g);
        } else {
            m20137e(sArr, i, i4);
            int m20134h = m20134h(this.f7447i, 0, this.f7444f / i4, this.f7445g / i4);
            if (i4 != 1) {
                int i5 = m20134h * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f7444f;
                if (i7 < i9) {
                    i7 = i9;
                }
                int i10 = this.f7445g;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f7440b == 1) {
                    i2 = m20134h(sArr, i, i7, i8);
                } else {
                    m20137e(sArr, i, 1);
                    i2 = m20134h(this.f7447i, 0, i7, i8);
                }
            } else {
                i2 = m20134h;
            }
        }
        int i11 = m20125q(this.f7459u, this.f7460v) ? this.f7457s : i2;
        this.f7458t = this.f7459u;
        this.f7457s = i2;
        return i11;
    }

    /* renamed from: h */
    private int m20134h(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f7440b;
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
        this.f7459u = i5 / i7;
        this.f7460v = i8 / i6;
        return i7;
    }

    /* renamed from: m */
    private int m20129m(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f7456r = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] m20136f = m20136f(this.f7450l, this.f7451m, i4);
        this.f7450l = m20136f;
        int i5 = this.f7440b;
        System.arraycopy(sArr, i * i5, m20136f, this.f7451m * i5, i5 * i2);
        m20126p(i3, this.f7440b, this.f7450l, this.f7451m + i2, sArr, i + i2, sArr, i);
        this.f7451m += i4;
        return i3;
    }

    /* renamed from: n */
    private short m20128n(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f7440b];
        int i4 = this.f7455q * i2;
        int i5 = this.f7454p;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: o */
    private void m20127o(int i) {
        int i2 = this.f7451m - i;
        short[] m20136f = m20136f(this.f7452n, this.f7453o, i2);
        this.f7452n = m20136f;
        short[] sArr = this.f7450l;
        int i3 = this.f7440b;
        System.arraycopy(sArr, i * i3, m20136f, this.f7453o * i3, i3 * i2);
        this.f7451m = i;
        this.f7453o += i2;
    }

    /* renamed from: p */
    private static void m20126p(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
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
    private boolean m20125q(int i, int i2) {
        return i != 0 && this.f7457s != 0 && i2 <= i * 3 && i * 2 > this.f7458t * 3;
    }

    /* renamed from: r */
    private void m20124r() {
        int i = this.f7451m;
        float f = this.f7441c;
        float f2 = this.f7442d;
        float f3 = f / f2;
        float f4 = this.f7443e * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m20140b(f3);
        } else {
            m20138d(this.f7448j, 0, this.f7449k);
            this.f7449k = 0;
        }
        if (f4 != 1.0f) {
            m20141a(f4, i);
        }
    }

    /* renamed from: u */
    private void m20121u(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.f7452n;
        int i2 = this.f7440b;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.f7453o - i) * i2);
        this.f7453o -= i;
    }

    /* renamed from: v */
    private void m20120v(int i) {
        int i2 = this.f7449k - i;
        short[] sArr = this.f7448j;
        int i3 = this.f7440b;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f7449k = i2;
    }

    /* renamed from: w */
    private int m20119w(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f7456r = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] m20136f = m20136f(this.f7450l, this.f7451m, i3);
        this.f7450l = m20136f;
        m20126p(i3, this.f7440b, m20136f, this.f7451m, sArr, i, sArr, i + i2);
        this.f7451m += i3;
        return i3;
    }

    /* renamed from: i */
    public void m20133i() {
        this.f7449k = 0;
        this.f7451m = 0;
        this.f7453o = 0;
        this.f7454p = 0;
        this.f7455q = 0;
        this.f7456r = 0;
        this.f7457s = 0;
        this.f7458t = 0;
        this.f7459u = 0;
        this.f7460v = 0;
    }

    /* renamed from: j */
    public void m20132j(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f7440b, this.f7451m);
        shortBuffer.put(this.f7450l, 0, this.f7440b * min);
        int i = this.f7451m - min;
        this.f7451m = i;
        short[] sArr = this.f7450l;
        int i2 = this.f7440b;
        System.arraycopy(sArr, min * i2, sArr, 0, i * i2);
    }

    /* renamed from: k */
    public int m20131k() {
        return this.f7451m * this.f7440b * 2;
    }

    /* renamed from: l */
    public int m20130l() {
        return this.f7449k * this.f7440b * 2;
    }

    /* renamed from: s */
    public void m20123s() {
        int i;
        int i2 = this.f7449k;
        float f = this.f7441c;
        float f2 = this.f7442d;
        int i3 = this.f7451m + ((int) ((((i2 / (f / f2)) + this.f7453o) / (this.f7443e * f2)) + 0.5f));
        this.f7448j = m20136f(this.f7448j, i2, (this.f7446h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f7446h;
            int i5 = this.f7440b;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f7448j[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f7449k += i * 2;
        m20124r();
        if (this.f7451m > i3) {
            this.f7451m = i3;
        }
        this.f7449k = 0;
        this.f7456r = 0;
        this.f7453o = 0;
    }

    /* renamed from: t */
    public void m20122t(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f7440b;
        int i2 = remaining / i;
        short[] m20136f = m20136f(this.f7448j, this.f7449k, i2);
        this.f7448j = m20136f;
        shortBuffer.get(m20136f, this.f7449k * this.f7440b, ((i * i2) * 2) / 2);
        this.f7449k += i2;
        m20124r();
    }
}
