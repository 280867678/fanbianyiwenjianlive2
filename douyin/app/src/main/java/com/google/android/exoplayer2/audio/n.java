package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.a;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* compiled from: Sonic.java */
/* loaded from: classes.dex */
final class n {
    private static final int w = 65;
    private static final int x = 400;
    private static final int y = 4000;

    /* renamed from: a  reason: collision with root package name */
    private final int f4519a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4520b;

    /* renamed from: c  reason: collision with root package name */
    private final float f4521c;

    /* renamed from: d  reason: collision with root package name */
    private final float f4522d;
    private final float e;
    private final int f;
    private final int g;
    private final int h;
    private final short[] i;
    private short[] j;
    private int k;
    private short[] l;
    private int m;
    private short[] n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;

    public n(int i, int i2, float f, float f2, int i3) {
        this.f4519a = i;
        this.f4520b = i2;
        this.f4521c = f;
        this.f4522d = f2;
        this.e = i / i3;
        this.f = i / x;
        this.g = i / 65;
        this.h = this.g * 2;
        int i4 = this.h;
        this.i = new short[i4];
        this.j = new short[i4 * i2];
        this.l = new short[i4 * i2];
        this.n = new short[i4 * i2];
    }

    private void d(int i) {
        int i2 = this.k - i;
        short[] sArr = this.j;
        int i3 = this.f4520b;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.k = i2;
    }

    public void a(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f4520b, this.m);
        shortBuffer.put(this.l, 0, this.f4520b * min);
        this.m -= min;
        short[] sArr = this.l;
        int i = this.f4520b;
        System.arraycopy(sArr, min * i, sArr, 0, this.m * i);
    }

    public void b(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f4520b;
        int i2 = remaining / i;
        this.j = c(this.j, this.k, i2);
        shortBuffer.get(this.j, this.k * this.f4520b, ((i * i2) * 2) / 2);
        this.k += i2;
        d();
    }

    public void c() {
        int i;
        int i2 = this.k;
        float f = this.f4521c;
        float f2 = this.f4522d;
        int i3 = this.m + ((int) ((((i2 / (f / f2)) + this.o) / (this.e * f2)) + 0.5f));
        this.j = c(this.j, i2, (this.h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.h;
            int i5 = this.f4520b;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.j[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.k += i * 2;
        d();
        if (this.m > i3) {
            this.m = i3;
        }
        this.k = 0;
        this.r = 0;
        this.o = 0;
    }

    private void d() {
        int i = this.m;
        float f = this.f4521c;
        float f2 = this.f4522d;
        float f3 = f / f2;
        float f4 = this.e * f2;
        double d2 = f3;
        if (d2 > 1.00001d || d2 < 0.99999d) {
            a(f3);
        } else {
            a(this.j, 0, this.k);
            this.k = 0;
        }
        if (f4 != 1.0f) {
            a(f4, i);
        }
    }

    public void a() {
        this.k = 0;
        this.m = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
    }

    public int b() {
        return this.m;
    }

    private void b(short[] sArr, int i, int i2) {
        int i3 = this.h / i2;
        int i4 = this.f4520b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.i[i7] = (short) (i8 / i5);
        }
    }

    private void b(int i) {
        int i2 = this.m - i;
        this.n = c(this.n, this.o, i2);
        short[] sArr = this.l;
        int i3 = this.f4520b;
        System.arraycopy(sArr, i * i3, this.n, this.o * i3, i3 * i2);
        this.m = i;
        this.o += i2;
    }

    private void a(short[] sArr, int i, int i2) {
        this.l = c(this.l, this.m, i2);
        int i3 = this.f4520b;
        System.arraycopy(sArr, i * i3, this.l, this.m * i3, i3 * i2);
        this.m += i2;
    }

    private short[] c(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f4520b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    private short b(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f4520b];
        int i4 = this.q * i2;
        int i5 = this.p;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    private int a(int i) {
        int min = Math.min(this.h, this.r);
        a(this.j, i, min);
        this.r -= min;
        return min;
    }

    private void c(int i) {
        if (i != 0) {
            short[] sArr = this.n;
            int i2 = this.f4520b;
            System.arraycopy(sArr, i * i2, sArr, 0, (this.o - i) * i2);
            this.o -= i;
        }
    }

    private int a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f4520b;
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
        this.u = i5 / i6;
        this.v = i7 / i8;
        return i6;
    }

    private int b(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.r = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        this.l = c(this.l, this.m, i3);
        a(i3, this.f4520b, this.l, this.m, sArr, i, sArr, i + i2);
        this.m += i3;
        return i3;
    }

    private boolean a(int i, int i2) {
        return i != 0 && this.s != 0 && i2 <= i * 3 && i * 2 > this.t * 3;
    }

    private int a(short[] sArr, int i) {
        int i2;
        int i3 = this.f4519a;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f4520b == 1 && i4 == 1) {
            i2 = a(sArr, i, this.f, this.g);
        } else {
            b(sArr, i, i4);
            int a2 = a(this.i, 0, this.f / i4, this.g / i4);
            if (i4 != 1) {
                int i5 = a2 * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f;
                if (i7 >= i9) {
                    i9 = i7;
                }
                int i10 = this.g;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f4520b == 1) {
                    i2 = a(sArr, i, i9, i8);
                } else {
                    b(sArr, i, 1);
                    i2 = a(this.i, 0, i9, i8);
                }
            } else {
                i2 = a2;
            }
        }
        int i11 = a(this.u, this.v) ? this.s : i2;
        this.t = this.u;
        this.s = i2;
        return i11;
    }

    private void a(float f, int i) {
        int i2;
        int i3;
        if (this.m != i) {
            int i4 = this.f4519a;
            int i5 = (int) (i4 / f);
            while (true) {
                if (i5 <= 16384 && i4 <= 16384) {
                    break;
                }
                i5 /= 2;
                i4 /= 2;
            }
            b(i);
            int i6 = 0;
            while (true) {
                int i7 = this.o;
                boolean z = true;
                if (i6 < i7 - 1) {
                    while (true) {
                        i2 = this.p;
                        int i8 = (i2 + 1) * i5;
                        i3 = this.q;
                        if (i8 <= i3 * i4) {
                            break;
                        }
                        this.l = c(this.l, this.m, 1);
                        int i9 = 0;
                        while (true) {
                            int i10 = this.f4520b;
                            if (i9 < i10) {
                                this.l[(this.m * i10) + i9] = b(this.n, (i10 * i6) + i9, i4, i5);
                                i9++;
                            }
                        }
                        this.q++;
                        this.m++;
                    }
                    this.p = i2 + 1;
                    if (this.p == i4) {
                        this.p = 0;
                        if (i3 != i5) {
                            z = false;
                        }
                        a.b(z);
                        this.q = 0;
                    }
                    i6++;
                } else {
                    c(i7 - 1);
                    return;
                }
            }
        }
    }

    private int a(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.r = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        this.l = c(this.l, this.m, i4);
        int i5 = this.f4520b;
        System.arraycopy(sArr, i * i5, this.l, this.m * i5, i5 * i2);
        a(i3, this.f4520b, this.l, this.m + i2, sArr, i + i2, sArr, i);
        this.m += i4;
        return i3;
    }

    private void a(float f) {
        int a2;
        int i = this.k;
        if (i >= this.h) {
            int i2 = 0;
            do {
                if (this.r > 0) {
                    a2 = a(i2);
                } else {
                    int a3 = a(this.j, i2);
                    if (f > 1.0d) {
                        a2 = a3 + b(this.j, i2, f, a3);
                    } else {
                        a2 = a(this.j, i2, f, a3);
                    }
                }
                i2 += a2;
            } while (this.h + i2 <= i);
            d(i2);
        }
    }

    private static void a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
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
