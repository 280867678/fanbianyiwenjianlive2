package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.audio.n */
/* loaded from: classes.dex */
final class Sonic {

    /* renamed from: a */
    private static final int f15613a = 65;

    /* renamed from: b */
    private static final int f15614b = 400;

    /* renamed from: c */
    private static final int f15615c = 4000;

    /* renamed from: d */
    private final int f15616d;

    /* renamed from: e */
    private final int f15617e;

    /* renamed from: f */
    private final float f15618f;

    /* renamed from: g */
    private final float f15619g;

    /* renamed from: h */
    private final float f15620h;

    /* renamed from: i */
    private final int f15621i;

    /* renamed from: j */
    private final int f15622j;

    /* renamed from: k */
    private final int f15623k;

    /* renamed from: l */
    private final short[] f15624l;

    /* renamed from: m */
    private short[] f15625m;

    /* renamed from: n */
    private int f15626n;

    /* renamed from: o */
    private short[] f15627o;

    /* renamed from: p */
    private int f15628p;

    /* renamed from: q */
    private short[] f15629q;

    /* renamed from: r */
    private int f15630r;

    /* renamed from: s */
    private int f15631s;

    /* renamed from: t */
    private int f15632t;

    /* renamed from: u */
    private int f15633u;

    /* renamed from: v */
    private int f15634v;

    /* renamed from: w */
    private int f15635w;

    /* renamed from: x */
    private int f15636x;

    /* renamed from: y */
    private int f15637y;

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.f15616d = i;
        this.f15617e = i2;
        this.f15618f = f;
        this.f15619g = f2;
        this.f15620h = i / i3;
        this.f15621i = i / f15614b;
        this.f15622j = i / 65;
        this.f15623k = this.f15622j * 2;
        int i4 = this.f15623k;
        this.f15624l = new short[i4];
        this.f15625m = new short[i4 * i2];
        this.f15627o = new short[i4 * i2];
        this.f15629q = new short[i4 * i2];
    }

    /* renamed from: a */
    public void m26034a(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f15617e;
        int i2 = remaining / i;
        this.f15625m = m26031a(this.f15625m, this.f15626n, i2);
        shortBuffer.get(this.f15625m, this.f15626n * this.f15617e, ((i * i2) * 2) / 2);
        this.f15626n += i2;
        m26020d();
    }

    /* renamed from: b */
    public void m26027b(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f15617e, this.f15628p);
        shortBuffer.put(this.f15627o, 0, this.f15617e * min);
        this.f15628p -= min;
        short[] sArr = this.f15627o;
        int i = this.f15617e;
        System.arraycopy(sArr, min * i, sArr, 0, this.f15628p * i);
    }

    /* renamed from: a */
    public void m26040a() {
        int i;
        int i2 = this.f15626n;
        float f = this.f15618f;
        float f2 = this.f15619g;
        int i3 = this.f15628p + ((int) ((((i2 / (f / f2)) + this.f15630r) / (this.f15620h * f2)) + 0.5f));
        this.f15625m = m26031a(this.f15625m, i2, (this.f15623k * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f15623k;
            int i5 = this.f15617e;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f15625m[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f15626n += i * 2;
        m26020d();
        if (this.f15628p > i3) {
            this.f15628p = i3;
        }
        this.f15626n = 0;
        this.f15633u = 0;
        this.f15630r = 0;
    }

    /* renamed from: b */
    public void m26029b() {
        this.f15626n = 0;
        this.f15628p = 0;
        this.f15630r = 0;
        this.f15631s = 0;
        this.f15632t = 0;
        this.f15633u = 0;
        this.f15634v = 0;
        this.f15635w = 0;
        this.f15636x = 0;
        this.f15637y = 0;
    }

    /* renamed from: c */
    public int m26023c() {
        return this.f15628p;
    }

    /* renamed from: a */
    private short[] m26031a(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f15617e;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: a */
    private void m26037a(int i) {
        int i2 = this.f15626n - i;
        short[] sArr = this.f15625m;
        int i3 = this.f15617e;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f15626n = i2;
    }

    /* renamed from: b */
    private void m26025b(short[] sArr, int i, int i2) {
        this.f15627o = m26031a(this.f15627o, this.f15628p, i2);
        int i3 = this.f15617e;
        System.arraycopy(sArr, i * i3, this.f15627o, this.f15628p * i3, i3 * i2);
        this.f15628p += i2;
    }

    /* renamed from: b */
    private int m26028b(int i) {
        int min = Math.min(this.f15623k, this.f15633u);
        m26025b(this.f15625m, i, min);
        this.f15633u -= min;
        return min;
    }

    /* renamed from: c */
    private void m26021c(short[] sArr, int i, int i2) {
        int i3 = this.f15623k / i2;
        int i4 = this.f15617e;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f15624l[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: a */
    private int m26030a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f15617e;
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
        this.f15636x = i5 / i6;
        this.f15637y = i7 / i8;
        return i6;
    }

    /* renamed from: a */
    private boolean m26036a(int i, int i2) {
        return i != 0 && this.f15634v != 0 && i2 <= i * 3 && i * 2 > this.f15635w * 3;
    }

    /* renamed from: a */
    private int m26033a(short[] sArr, int i) {
        int i2;
        int i3 = this.f15616d;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f15617e == 1 && i4 == 1) {
            i2 = m26030a(sArr, i, this.f15621i, this.f15622j);
        } else {
            m26021c(sArr, i, i4);
            int a = m26030a(this.f15624l, 0, this.f15621i / i4, this.f15622j / i4);
            if (i4 != 1) {
                int i5 = a * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f15621i;
                if (i7 >= i9) {
                    i9 = i7;
                }
                int i10 = this.f15622j;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f15617e == 1) {
                    i2 = m26030a(sArr, i, i9, i8);
                } else {
                    m26021c(sArr, i, 1);
                    i2 = m26030a(this.f15624l, 0, i9, i8);
                }
            } else {
                i2 = a;
            }
        }
        int i11 = m26036a(this.f15636x, this.f15637y) ? this.f15634v : i2;
        this.f15635w = this.f15636x;
        this.f15634v = i2;
        return i11;
    }

    /* renamed from: c */
    private void m26022c(int i) {
        int i2 = this.f15628p - i;
        this.f15629q = m26031a(this.f15629q, this.f15630r, i2);
        short[] sArr = this.f15627o;
        int i3 = this.f15617e;
        System.arraycopy(sArr, i * i3, this.f15629q, this.f15630r * i3, i3 * i2);
        this.f15628p = i;
        this.f15630r += i2;
    }

    /* renamed from: d */
    private void m26019d(int i) {
        if (i != 0) {
            short[] sArr = this.f15629q;
            int i2 = this.f15617e;
            System.arraycopy(sArr, i * i2, sArr, 0, (this.f15630r - i) * i2);
            this.f15630r -= i;
        }
    }

    /* renamed from: b */
    private short m26024b(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f15617e];
        int i4 = this.f15632t * i2;
        int i5 = this.f15631s;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: a */
    private void m26038a(float f, int i) {
        int i2;
        int i3;
        if (this.f15628p != i) {
            int i4 = this.f15616d;
            int i5 = (int) (i4 / f);
            while (true) {
                if (i5 <= 16384 && i4 <= 16384) {
                    break;
                }
                i5 /= 2;
                i4 /= 2;
            }
            m26022c(i);
            int i6 = 0;
            while (true) {
                int i7 = this.f15630r;
                boolean z = true;
                if (i6 < i7 - 1) {
                    while (true) {
                        i2 = this.f15631s;
                        int i8 = (i2 + 1) * i5;
                        i3 = this.f15632t;
                        if (i8 <= i3 * i4) {
                            break;
                        }
                        this.f15627o = m26031a(this.f15627o, this.f15628p, 1);
                        int i9 = 0;
                        while (true) {
                            int i10 = this.f15617e;
                            if (i9 < i10) {
                                this.f15627o[(this.f15628p * i10) + i9] = m26024b(this.f15629q, (i10 * i6) + i9, i4, i5);
                                i9++;
                            }
                        }
                        this.f15632t++;
                        this.f15628p++;
                    }
                    this.f15631s = i2 + 1;
                    if (this.f15631s == i4) {
                        this.f15631s = 0;
                        if (i3 != i5) {
                            z = false;
                        }
                        Assertions.m22985b(z);
                        this.f15632t = 0;
                    }
                    i6++;
                } else {
                    m26019d(i7 - 1);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private int m26032a(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f15633u = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        this.f15627o = m26031a(this.f15627o, this.f15628p, i3);
        m26035a(i3, this.f15617e, this.f15627o, this.f15628p, sArr, i, sArr, i + i2);
        this.f15628p += i3;
        return i3;
    }

    /* renamed from: b */
    private int m26026b(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f15633u = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        this.f15627o = m26031a(this.f15627o, this.f15628p, i4);
        int i5 = this.f15617e;
        System.arraycopy(sArr, i * i5, this.f15627o, this.f15628p * i5, i5 * i2);
        m26035a(i3, this.f15617e, this.f15627o, this.f15628p + i2, sArr, i + i2, sArr, i);
        this.f15628p += i4;
        return i3;
    }

    /* renamed from: a */
    private void m26039a(float f) {
        int i = this.f15626n;
        if (i >= this.f15623k) {
            int i2 = 0;
            do {
                if (this.f15633u > 0) {
                    i2 += m26028b(i2);
                } else {
                    int a = m26033a(this.f15625m, i2);
                    if (f > 1.0d) {
                        i2 += a + m26032a(this.f15625m, i2, f, a);
                    } else {
                        i2 += m26026b(this.f15625m, i2, f, a);
                    }
                }
            } while (this.f15623k + i2 <= i);
            m26037a(i2);
        }
    }

    /* renamed from: d */
    private void m26020d() {
        int i = this.f15628p;
        float f = this.f15618f;
        float f2 = this.f15619g;
        float f3 = f / f2;
        float f4 = this.f15620h * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m26039a(f3);
        } else {
            m26025b(this.f15625m, 0, this.f15626n);
            this.f15626n = 0;
        }
        if (f4 != 1.0f) {
            m26038a(f4, i);
        }
    }

    /* renamed from: a */
    private static void m26035a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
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
