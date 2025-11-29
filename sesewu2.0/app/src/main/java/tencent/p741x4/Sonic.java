package tencent.p741x4;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Arrays;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.x4.g0 */
/* loaded from: classes.dex */
public final class Sonic {

    /* renamed from: a */
    public final int f24965a;

    /* renamed from: b */
    public final int f24966b;

    /* renamed from: c */
    public final float f24967c;

    /* renamed from: d */
    public final float f24968d;

    /* renamed from: e */
    public final float f24969e;

    /* renamed from: f */
    public final int f24970f;

    /* renamed from: g */
    public final int f24971g;

    /* renamed from: h */
    public final int f24972h;

    /* renamed from: i */
    public final short[] f24973i;

    /* renamed from: j */
    public short[] f24974j;

    /* renamed from: k */
    public int f24975k;

    /* renamed from: l */
    public short[] f24976l;

    /* renamed from: m */
    public int f24977m;

    /* renamed from: n */
    public short[] f24978n;

    /* renamed from: o */
    public int f24979o;

    /* renamed from: p */
    public int f24980p;

    /* renamed from: q */
    public int f24981q;

    /* renamed from: r */
    public int f24982r;

    /* renamed from: s */
    public int f24983s;

    /* renamed from: t */
    public int f24984t;

    /* renamed from: u */
    public int f24985u;

    /* renamed from: v */
    public int f24986v;

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.f24965a = i;
        this.f24966b = i2;
        this.f24967c = f;
        this.f24968d = f2;
        this.f24969e = i / i3;
        this.f24970f = i / 400;
        int i4 = i / 65;
        this.f24971g = i4;
        int i5 = i4 * 2;
        this.f24972h = i5;
        this.f24973i = new short[i5];
        this.f24974j = new short[i5 * i2];
        this.f24976l = new short[i5 * i2];
        this.f24978n = new short[i5 * i2];
    }

    /* renamed from: e */
    public static void m1440e(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr3[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    /* renamed from: a */
    public final void m1444a(short[] sArr, int i, int i2) {
        short[] c = m1442c(this.f24976l, this.f24977m, i2);
        this.f24976l = c;
        int i3 = this.f24966b;
        System.arraycopy(sArr, i * i3, c, this.f24977m * i3, i3 * i2);
        this.f24977m += i2;
    }

    /* renamed from: b */
    public final void m1443b(short[] sArr, int i, int i2) {
        int i3 = this.f24972h / i2;
        int i4 = this.f24966b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f24973i[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: c */
    public final short[] m1442c(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f24966b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: d */
    public final int m1441d(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f24966b;
        int i5 = 1;
        int i6 = NeuQuant.maxnetpos;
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
        this.f24985u = i5 / i7;
        this.f24986v = i8 / i6;
        return i7;
    }

    /* renamed from: f */
    public final void m1439f() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.f24977m;
        float f = this.f24967c;
        float f2 = this.f24968d;
        float f3 = f / f2;
        float f4 = this.f24969e * f2;
        double d = f3;
        float f5 = 1.0f;
        int i9 = 1;
        if (d > 1.00001d || d < 0.99999d) {
            int i10 = this.f24975k;
            if (i10 >= this.f24972h) {
                int i11 = 0;
                while (true) {
                    int i12 = this.f24982r;
                    if (i12 > 0) {
                        int min = Math.min(this.f24972h, i12);
                        m1444a(this.f24974j, i11, min);
                        this.f24982r -= min;
                        i11 += min;
                    } else {
                        short[] sArr = this.f24974j;
                        int i13 = this.f24965a;
                        int i14 = i13 > 4000 ? i13 / 4000 : i9;
                        if (this.f24966b == i9 && i14 == i9) {
                            i5 = m1441d(sArr, i11, this.f24970f, this.f24971g);
                        } else {
                            m1443b(sArr, i11, i14);
                            int d2 = m1441d(this.f24973i, 0, this.f24970f / i14, this.f24971g / i14);
                            if (i14 != i9) {
                                int i15 = d2 * i14;
                                int i16 = i14 * 4;
                                int i17 = i15 - i16;
                                int i18 = i15 + i16;
                                int i19 = this.f24970f;
                                if (i17 < i19) {
                                    i17 = i19;
                                }
                                int i20 = this.f24971g;
                                if (i18 > i20) {
                                    i18 = i20;
                                }
                                if (this.f24966b == i9) {
                                    i5 = m1441d(sArr, i11, i17, i18);
                                } else {
                                    m1443b(sArr, i11, i9);
                                    i5 = m1441d(this.f24973i, 0, i17, i18);
                                }
                            } else {
                                i5 = d2;
                            }
                        }
                        int i21 = this.f24985u;
                        int i22 = ((i21 == 0 || this.f24983s == 0 || this.f24986v > i21 * 3 || i21 * 2 <= this.f24984t * 3) ? 0 : i9) != 0 ? this.f24983s : i5;
                        this.f24984t = i21;
                        this.f24983s = i5;
                        if (d > 1.0d) {
                            short[] sArr2 = this.f24974j;
                            if (f3 >= 2.0f) {
                                i7 = (int) (i22 / (f3 - f5));
                            } else {
                                this.f24982r = (int) (((2.0f - f3) * i22) / (f3 - f5));
                                i7 = i22;
                            }
                            short[] c = m1442c(this.f24976l, this.f24977m, i7);
                            this.f24976l = c;
                            int i23 = i7;
                            m1440e(i7, this.f24966b, c, this.f24977m, sArr2, i11, sArr2, i11 + i22);
                            this.f24977m += i23;
                            i11 = i22 + i23 + i11;
                        } else {
                            int i24 = i22;
                            short[] sArr3 = this.f24974j;
                            if (f3 < 0.5f) {
                                i6 = (int) ((i24 * f3) / (f5 - f3));
                            } else {
                                this.f24982r = (int) ((((2.0f * f3) - f5) * i24) / (f5 - f3));
                                i6 = i24;
                            }
                            int i25 = i24 + i6;
                            short[] c2 = m1442c(this.f24976l, this.f24977m, i25);
                            this.f24976l = c2;
                            int i26 = this.f24966b;
                            System.arraycopy(sArr3, i11 * i26, c2, this.f24977m * i26, i26 * i24);
                            m1440e(i6, this.f24966b, this.f24976l, this.f24977m + i24, sArr3, i11 + i24, sArr3, i11);
                            this.f24977m += i25;
                            i11 += i6;
                        }
                    }
                    if (this.f24972h + i11 > i10) {
                        break;
                    }
                    f5 = 1.0f;
                    i9 = 1;
                }
                int i27 = this.f24975k - i11;
                short[] sArr4 = this.f24974j;
                int i28 = this.f24966b;
                System.arraycopy(sArr4, i11 * i28, sArr4, 0, i28 * i27);
                this.f24975k = i27;
            }
            f5 = 1.0f;
        } else {
            m1444a(this.f24974j, 0, this.f24975k);
            this.f24975k = 0;
        }
        if (f4 != f5 && this.f24977m != i8) {
            int i29 = this.f24965a;
            int i30 = (int) (i29 / f4);
            while (true) {
                if (i30 <= 16384 && i29 <= 16384) {
                    break;
                }
                i30 /= 2;
                i29 /= 2;
            }
            int i31 = this.f24977m - i8;
            short[] c3 = m1442c(this.f24978n, this.f24979o, i31);
            this.f24978n = c3;
            short[] sArr5 = this.f24976l;
            int i32 = this.f24966b;
            System.arraycopy(sArr5, i8 * i32, c3, this.f24979o * i32, i32 * i31);
            this.f24977m = i8;
            this.f24979o += i31;
            int i33 = 0;
            while (true) {
                i = this.f24979o;
                i2 = i - 1;
                if (i33 >= i2) {
                    break;
                }
                while (true) {
                    i3 = this.f24980p + 1;
                    int i34 = i3 * i30;
                    i4 = this.f24981q;
                    if (i34 <= i4 * i29) {
                        break;
                    }
                    this.f24976l = m1442c(this.f24976l, this.f24977m, 1);
                    int i35 = 0;
                    while (true) {
                        int i36 = this.f24966b;
                        if (i35 < i36) {
                            short[] sArr6 = this.f24978n;
                            int i37 = (i33 * i36) + i35;
                            short s = sArr6[i37];
                            short s2 = sArr6[i37 + i36];
                            int i38 = this.f24980p;
                            int i39 = i38 * i30;
                            int i40 = (i38 + 1) * i30;
                            int i41 = i40 - (this.f24981q * i29);
                            int i42 = i40 - i39;
                            this.f24976l[(this.f24977m * i36) + i35] = (short) ((((i42 - i41) * s2) + (s * i41)) / i42);
                            i35++;
                        }
                    }
                    this.f24981q++;
                    this.f24977m++;
                }
                this.f24980p = i3;
                if (i3 == i29) {
                    this.f24980p = 0;
                    C5817h0.m2426r(i4 == i30);
                    this.f24981q = 0;
                }
                i33++;
            }
            if (i2 != 0) {
                short[] sArr7 = this.f24978n;
                int i43 = this.f24966b;
                System.arraycopy(sArr7, i2 * i43, sArr7, 0, (i - i2) * i43);
                this.f24979o -= i2;
            }
        }
    }
}
