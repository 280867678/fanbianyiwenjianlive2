package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.audio.n */
/* loaded from: classes.dex */
final class Sonic {

    /* renamed from: a */
    private static final int f13587a = 65;

    /* renamed from: b */
    private static final int f13588b = 400;

    /* renamed from: c */
    private static final int f13589c = 4000;

    /* renamed from: d */
    private final int f13590d;

    /* renamed from: e */
    private final int f13591e;

    /* renamed from: f */
    private final float f13592f;

    /* renamed from: g */
    private final float f13593g;

    /* renamed from: h */
    private final float f13594h;

    /* renamed from: i */
    private final int f13595i;

    /* renamed from: j */
    private final int f13596j;

    /* renamed from: k */
    private final int f13597k;

    /* renamed from: l */
    private final short[] f13598l;

    /* renamed from: m */
    private short[] f13599m;

    /* renamed from: n */
    private int f13600n;

    /* renamed from: o */
    private short[] f13601o;

    /* renamed from: p */
    private int f13602p;

    /* renamed from: q */
    private short[] f13603q;

    /* renamed from: r */
    private int f13604r;

    /* renamed from: s */
    private int f13605s;

    /* renamed from: t */
    private int f13606t;

    /* renamed from: u */
    private int f13607u;

    /* renamed from: v */
    private int f13608v;

    /* renamed from: w */
    private int f13609w;

    /* renamed from: x */
    private int f13610x;

    /* renamed from: y */
    private int f13611y;

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.f13590d = i;
        this.f13591e = i2;
        this.f13592f = f;
        this.f13593g = f2;
        this.f13594h = i / i3;
        this.f13595i = i / f13588b;
        this.f13596j = i / 65;
        this.f13597k = this.f13596j * 2;
        int i4 = this.f13597k;
        this.f13598l = new short[i4];
        this.f13599m = new short[i4 * i2];
        this.f13601o = new short[i4 * i2];
        this.f13603q = new short[i4 * i2];
    }

    /* renamed from: a */
    public void m23449a(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f13591e;
        int i2 = remaining / i;
        this.f13599m = m23446a(this.f13599m, this.f13600n, i2);
        shortBuffer.get(this.f13599m, this.f13600n * this.f13591e, ((i * i2) * 2) / 2);
        this.f13600n += i2;
        m23435d();
    }

    /* renamed from: b */
    public void m23442b(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f13591e, this.f13602p);
        shortBuffer.put(this.f13601o, 0, this.f13591e * min);
        this.f13602p -= min;
        short[] sArr = this.f13601o;
        int i = this.f13591e;
        System.arraycopy(sArr, min * i, sArr, 0, this.f13602p * i);
    }

    /* renamed from: a */
    public void m23455a() {
        int i;
        int i2 = this.f13600n;
        float f = this.f13592f;
        float f2 = this.f13593g;
        int i3 = this.f13602p + ((int) ((((i2 / (f / f2)) + this.f13604r) / (this.f13594h * f2)) + 0.5f));
        this.f13599m = m23446a(this.f13599m, i2, (this.f13597k * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f13597k;
            int i5 = this.f13591e;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f13599m[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f13600n += i * 2;
        m23435d();
        if (this.f13602p > i3) {
            this.f13602p = i3;
        }
        this.f13600n = 0;
        this.f13607u = 0;
        this.f13604r = 0;
    }

    /* renamed from: b */
    public void m23444b() {
        this.f13600n = 0;
        this.f13602p = 0;
        this.f13604r = 0;
        this.f13605s = 0;
        this.f13606t = 0;
        this.f13607u = 0;
        this.f13608v = 0;
        this.f13609w = 0;
        this.f13610x = 0;
        this.f13611y = 0;
    }

    /* renamed from: c */
    public int m23438c() {
        return this.f13602p;
    }

    /* renamed from: a */
    private short[] m23446a(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f13591e;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: a */
    private void m23452a(int i) {
        int i2 = this.f13600n - i;
        short[] sArr = this.f13599m;
        int i3 = this.f13591e;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f13600n = i2;
    }

    /* renamed from: b */
    private void m23440b(short[] sArr, int i, int i2) {
        this.f13601o = m23446a(this.f13601o, this.f13602p, i2);
        int i3 = this.f13591e;
        System.arraycopy(sArr, i * i3, this.f13601o, this.f13602p * i3, i3 * i2);
        this.f13602p += i2;
    }

    /* renamed from: b */
    private int m23443b(int i) {
        int min = Math.min(this.f13597k, this.f13607u);
        m23440b(this.f13599m, i, min);
        this.f13607u -= min;
        return min;
    }

    /* renamed from: c */
    private void m23436c(short[] sArr, int i, int i2) {
        int i3 = this.f13597k / i2;
        int i4 = this.f13591e;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f13598l[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: a */
    private int m23445a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f13591e;
        int i5 = 1;
        int i6 = 0;
        int i7 = 0;
        int i8 = 255;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                i9 += Math.abs(sArr[i4 + i10] - sArr[(i4 + i2) + i10]);
            }
            if (i9 * i6 < i5 * i2) {
                i6 = i2;
                i5 = i9;
            }
            if (i9 * i8 > i7 * i2) {
                i8 = i2;
                i7 = i9;
            }
            i2++;
        }
        this.f13610x = i5 / i6;
        this.f13611y = i7 / i8;
        return i6;
    }

    /* renamed from: a */
    private boolean m23451a(int i, int i2) {
        return i != 0 && this.f13608v != 0 && i2 <= i * 3 && i * 2 > this.f13609w * 3;
    }

    /* renamed from: a */
    private int m23448a(short[] sArr, int i) {
        int i2;
        int i3 = this.f13590d;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f13591e == 1 && i4 == 1) {
            i2 = m23445a(sArr, i, this.f13595i, this.f13596j);
        } else {
            m23436c(sArr, i, i4);
            int a = m23445a(this.f13598l, 0, this.f13595i / i4, this.f13596j / i4);
            if (i4 != 1) {
                int i5 = a * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f13595i;
                if (i7 >= i9) {
                    i9 = i7;
                }
                int i10 = this.f13596j;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f13591e == 1) {
                    i2 = m23445a(sArr, i, i9, i8);
                } else {
                    m23436c(sArr, i, 1);
                    i2 = m23445a(this.f13598l, 0, i9, i8);
                }
            } else {
                i2 = a;
            }
        }
        int i11 = m23451a(this.f13610x, this.f13611y) ? this.f13608v : i2;
        this.f13609w = this.f13610x;
        this.f13608v = i2;
        return i11;
    }

    /* renamed from: c */
    private void m23437c(int i) {
        int i2 = this.f13602p - i;
        this.f13603q = m23446a(this.f13603q, this.f13604r, i2);
        short[] sArr = this.f13601o;
        int i3 = this.f13591e;
        System.arraycopy(sArr, i * i3, this.f13603q, this.f13604r * i3, i3 * i2);
        this.f13602p = i;
        this.f13604r += i2;
    }

    /* renamed from: d */
    private void m23434d(int i) {
        if (i != 0) {
            short[] sArr = this.f13603q;
            int i2 = this.f13591e;
            System.arraycopy(sArr, i * i2, sArr, 0, (this.f13604r - i) * i2);
            this.f13604r -= i;
        }
    }

    /* renamed from: b */
    private short m23439b(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f13591e];
        int i4 = this.f13606t * i2;
        int i5 = this.f13605s;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: a */
    private void m23453a(float f, int i) {
        int i2;
        int i3;
        if (this.f13602p != i) {
            int i4 = this.f13590d;
            int i5 = (int) (i4 / f);
            while (true) {
                if (i5 <= 16384 && i4 <= 16384) {
                    break;
                }
                i5 /= 2;
                i4 /= 2;
            }
            m23437c(i);
            int i6 = 0;
            while (true) {
                int i7 = this.f13604r;
                boolean z = true;
                if (i6 < i7 - 1) {
                    while (true) {
                        i2 = this.f13605s;
                        int i8 = (i2 + 1) * i5;
                        i3 = this.f13606t;
                        if (i8 <= i3 * i4) {
                            break;
                        }
                        this.f13601o = m23446a(this.f13601o, this.f13602p, 1);
                        int i9 = 0;
                        while (true) {
                            int i10 = this.f13591e;
                            if (i9 < i10) {
                                this.f13601o[(this.f13602p * i10) + i9] = m23439b(this.f13603q, (i10 * i6) + i9, i4, i5);
                                i9++;
                            }
                        }
                        this.f13606t++;
                        this.f13602p++;
                    }
                    this.f13605s = i2 + 1;
                    if (this.f13605s == i4) {
                        this.f13605s = 0;
                        if (i3 != i5) {
                            z = false;
                        }
                        Assertions.m20400b(z);
                        this.f13606t = 0;
                    }
                    i6++;
                } else {
                    m23434d(i7 - 1);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private int m23447a(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f13607u = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        this.f13601o = m23446a(this.f13601o, this.f13602p, i3);
        m23450a(i3, this.f13591e, this.f13601o, this.f13602p, sArr, i, sArr, i + i2);
        this.f13602p += i3;
        return i3;
    }

    /* renamed from: b */
    private int m23441b(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f13607u = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        this.f13601o = m23446a(this.f13601o, this.f13602p, i4);
        int i5 = this.f13591e;
        System.arraycopy(sArr, i * i5, this.f13601o, this.f13602p * i5, i5 * i2);
        m23450a(i3, this.f13591e, this.f13601o, this.f13602p + i2, sArr, i + i2, sArr, i);
        this.f13602p += i4;
        return i3;
    }

    /* renamed from: a */
    private void m23454a(float f) {
        int i = this.f13600n;
        if (i >= this.f13597k) {
            int i2 = 0;
            do {
                if (this.f13607u > 0) {
                    i2 += m23443b(i2);
                } else {
                    int a = m23448a(this.f13599m, i2);
                    if (f > 1.0d) {
                        i2 += a + m23447a(this.f13599m, i2, f, a);
                    } else {
                        i2 += m23441b(this.f13599m, i2, f, a);
                    }
                }
            } while (this.f13597k + i2 <= i);
            m23452a(i2);
        }
    }

    /* renamed from: d */
    private void m23435d() {
        int i = this.f13602p;
        float f = this.f13592f;
        float f2 = this.f13593g;
        float f3 = f / f2;
        float f4 = this.f13594h * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m23454a(f3);
        } else {
            m23440b(this.f13599m, 0, this.f13600n);
            this.f13600n = 0;
        }
        if (f4 != 1.0f) {
            m23453a(f4, i);
        }
    }

    /* renamed from: a */
    private static void m23450a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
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
}
