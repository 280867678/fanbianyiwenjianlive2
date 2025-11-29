package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ShortBuffer;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.c2.h0 */
/* loaded from: classes.dex */
final class C1681h0 {

    /* renamed from: a */
    private final int f7433a;

    /* renamed from: b */
    private final int f7434b;

    /* renamed from: c */
    private final float f7435c;

    /* renamed from: d */
    private final float f7436d;

    /* renamed from: e */
    private final float f7437e;

    /* renamed from: f */
    private final int f7438f;

    /* renamed from: g */
    private final int f7439g;

    /* renamed from: h */
    private final int f7440h;

    /* renamed from: i */
    private final short[] f7441i;

    /* renamed from: j */
    private short[] f7442j;

    /* renamed from: k */
    private int f7443k;

    /* renamed from: l */
    private short[] f7444l;

    /* renamed from: m */
    private int f7445m;

    /* renamed from: n */
    private short[] f7446n;

    /* renamed from: o */
    private int f7447o;

    /* renamed from: p */
    private int f7448p;

    /* renamed from: q */
    private int f7449q;

    /* renamed from: r */
    private int f7450r;

    /* renamed from: s */
    private int f7451s;

    /* renamed from: t */
    private int f7452t;

    /* renamed from: u */
    private int f7453u;

    /* renamed from: v */
    private int f7454v;

    public C1681h0(int i, int i2, float f, float f2, int i3) {
        this.f7433a = i;
        this.f7434b = i2;
        this.f7435c = f;
        this.f7436d = f2;
        this.f7437e = i / i3;
        this.f7438f = i / 400;
        int i4 = i / 65;
        this.f7439g = i4;
        int i5 = i4 * 2;
        this.f7440h = i5;
        this.f7441i = new short[i5];
        this.f7442j = new short[i5 * i2];
        this.f7444l = new short[i5 * i2];
        this.f7446n = new short[i5 * i2];
    }

    /* renamed from: a */
    private void m8080a(float f, int i) {
        int i2;
        int i3;
        if (this.f7445m == i) {
            return;
        }
        int i4 = this.f7433a;
        int i5 = (int) (i4 / f);
        while (true) {
            if (i5 <= 16384 && i4 <= 16384) {
                break;
            }
            i5 /= 2;
            i4 /= 2;
        }
        m8090o(i);
        int i6 = 0;
        while (true) {
            int i7 = this.f7447o;
            boolean z = true;
            if (i6 >= i7 - 1) {
                m8094u(i7 - 1);
                return;
            }
            while (true) {
                i2 = this.f7448p;
                int i8 = (i2 + 1) * i5;
                i3 = this.f7449q;
                if (i8 <= i3 * i4) {
                    break;
                }
                this.f7444l = m8085f(this.f7444l, this.f7445m, 1);
                int i9 = 0;
                while (true) {
                    int i10 = this.f7434b;
                    if (i9 < i10) {
                        this.f7444l[(this.f7445m * i10) + i9] = m8089n(this.f7446n, (i10 * i6) + i9, i4, i5);
                        i9++;
                    }
                }
                this.f7449q++;
                this.f7445m++;
            }
            int i11 = i2 + 1;
            this.f7448p = i11;
            if (i11 == i4) {
                this.f7448p = 0;
                if (i3 != i5) {
                    z = false;
                }
                C2427f.m11767f(z);
                this.f7449q = 0;
            }
            i6++;
        }
    }

    /* renamed from: b */
    private void m8081b(float f) {
        int m8096w;
        int i = this.f7443k;
        if (i < this.f7440h) {
            return;
        }
        int i2 = 0;
        do {
            if (this.f7450r > 0) {
                m8096w = m8082c(i2);
            } else {
                int m8086g = m8086g(this.f7442j, i2);
                int i3 = (f > 1.0d ? 1 : (f == 1.0d ? 0 : -1));
                short[] sArr = this.f7442j;
                m8096w = i3 > 0 ? m8086g + m8096w(sArr, i2, f, m8086g) : m8088m(sArr, i2, f, m8086g);
            }
            i2 += m8096w;
        } while (this.f7440h + i2 <= i);
        m8095v(i2);
    }

    /* renamed from: c */
    private int m8082c(int i) {
        int min = Math.min(this.f7440h, this.f7450r);
        m8083d(this.f7442j, i, min);
        this.f7450r -= min;
        return min;
    }

    /* renamed from: d */
    private void m8083d(short[] sArr, int i, int i2) {
        short[] m8085f = m8085f(this.f7444l, this.f7445m, i2);
        this.f7444l = m8085f;
        int i3 = this.f7434b;
        System.arraycopy(sArr, i * i3, m8085f, this.f7445m * i3, i3 * i2);
        this.f7445m += i2;
    }

    /* renamed from: e */
    private void m8084e(short[] sArr, int i, int i2) {
        int i3 = this.f7440h / i2;
        int i4 = this.f7434b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f7441i[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: f */
    private short[] m8085f(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f7434b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: g */
    private int m8086g(short[] sArr, int i) {
        int i2;
        int i3 = this.f7433a;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f7434b == 1 && i4 == 1) {
            i2 = m8087h(sArr, i, this.f7438f, this.f7439g);
        } else {
            m8084e(sArr, i, i4);
            int m8087h = m8087h(this.f7441i, 0, this.f7438f / i4, this.f7439g / i4);
            if (i4 != 1) {
                int i5 = m8087h * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f7438f;
                if (i7 < i9) {
                    i7 = i9;
                }
                int i10 = this.f7439g;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f7434b == 1) {
                    i2 = m8087h(sArr, i, i7, i8);
                } else {
                    m8084e(sArr, i, 1);
                    i2 = m8087h(this.f7441i, 0, i7, i8);
                }
            } else {
                i2 = m8087h;
            }
        }
        int i11 = m8092q(this.f7453u, this.f7454v) ? this.f7451s : i2;
        this.f7452t = this.f7453u;
        this.f7451s = i2;
        return i11;
    }

    /* renamed from: h */
    private int m8087h(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f7434b;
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
        this.f7453u = i5 / i7;
        this.f7454v = i8 / i6;
        return i7;
    }

    /* renamed from: m */
    private int m8088m(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f7450r = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] m8085f = m8085f(this.f7444l, this.f7445m, i4);
        this.f7444l = m8085f;
        int i5 = this.f7434b;
        System.arraycopy(sArr, i * i5, m8085f, this.f7445m * i5, i5 * i2);
        m8091p(i3, this.f7434b, this.f7444l, this.f7445m + i2, sArr, i + i2, sArr, i);
        this.f7445m += i4;
        return i3;
    }

    /* renamed from: n */
    private short m8089n(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f7434b];
        int i4 = this.f7449q * i2;
        int i5 = this.f7448p;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: o */
    private void m8090o(int i) {
        int i2 = this.f7445m - i;
        short[] m8085f = m8085f(this.f7446n, this.f7447o, i2);
        this.f7446n = m8085f;
        short[] sArr = this.f7444l;
        int i3 = this.f7434b;
        System.arraycopy(sArr, i * i3, m8085f, this.f7447o * i3, i3 * i2);
        this.f7445m = i;
        this.f7447o += i2;
    }

    /* renamed from: p */
    private static void m8091p(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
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
    private boolean m8092q(int i, int i2) {
        return i != 0 && this.f7451s != 0 && i2 <= i * 3 && i * 2 > this.f7452t * 3;
    }

    /* renamed from: r */
    private void m8093r() {
        int i = this.f7445m;
        float f = this.f7435c;
        float f2 = this.f7436d;
        float f3 = f / f2;
        float f4 = this.f7437e * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m8081b(f3);
        } else {
            m8083d(this.f7442j, 0, this.f7443k);
            this.f7443k = 0;
        }
        if (f4 != 1.0f) {
            m8080a(f4, i);
        }
    }

    /* renamed from: u */
    private void m8094u(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.f7446n;
        int i2 = this.f7434b;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.f7447o - i) * i2);
        this.f7447o -= i;
    }

    /* renamed from: v */
    private void m8095v(int i) {
        int i2 = this.f7443k - i;
        short[] sArr = this.f7442j;
        int i3 = this.f7434b;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f7443k = i2;
    }

    /* renamed from: w */
    private int m8096w(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f7450r = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] m8085f = m8085f(this.f7444l, this.f7445m, i3);
        this.f7444l = m8085f;
        m8091p(i3, this.f7434b, m8085f, this.f7445m, sArr, i, sArr, i + i2);
        this.f7445m += i3;
        return i3;
    }

    /* renamed from: i */
    public void mo7206i() {
        this.f7443k = 0;
        this.f7445m = 0;
        this.f7447o = 0;
        this.f7448p = 0;
        this.f7449q = 0;
        this.f7450r = 0;
        this.f7451s = 0;
        this.f7452t = 0;
        this.f7453u = 0;
        this.f7454v = 0;
    }

    /* renamed from: j */
    public void mo7207j(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f7434b, this.f7445m);
        shortBuffer.put(this.f7444l, 0, this.f7434b * min);
        int i = this.f7445m - min;
        this.f7445m = i;
        short[] sArr = this.f7444l;
        int i2 = this.f7434b;
        System.arraycopy(sArr, min * i2, sArr, 0, i * i2);
    }

    /* renamed from: k */
    public int mo7208k() {
        return this.f7445m * this.f7434b * 2;
    }

    /* renamed from: l */
    public int mo7209l() {
        return this.f7443k * this.f7434b * 2;
    }

    /* renamed from: s */
    public void mo7210s() {
        int i;
        int i2 = this.f7443k;
        float f = this.f7435c;
        float f2 = this.f7436d;
        int i3 = this.f7445m + ((int) ((((i2 / (f / f2)) + this.f7447o) / (this.f7437e * f2)) + 0.5f));
        this.f7442j = m8085f(this.f7442j, i2, (this.f7440h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f7440h;
            int i5 = this.f7434b;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f7442j[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f7443k += i * 2;
        m8093r();
        if (this.f7445m > i3) {
            this.f7445m = i3;
        }
        this.f7443k = 0;
        this.f7450r = 0;
        this.f7447o = 0;
    }

    /* renamed from: t */
    public void mo7211t(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f7434b;
        int i2 = remaining / i;
        short[] m8085f = m8085f(this.f7442j, this.f7443k, i2);
        this.f7442j = m8085f;
        shortBuffer.get(m8085f, this.f7443k * this.f7434b, ((i * i2) * 2) / 2);
        this.f7443k += i2;
        m8093r();
    }
}
