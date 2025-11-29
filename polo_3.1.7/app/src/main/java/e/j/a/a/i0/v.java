package e.j.a.a.i0;

import e.j.a.a.w0.e;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* compiled from: Sonic.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final int f9046a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9047b;

    /* renamed from: c  reason: collision with root package name */
    public final float f9048c;

    /* renamed from: d  reason: collision with root package name */
    public final float f9049d;

    /* renamed from: e  reason: collision with root package name */
    public final float f9050e;

    /* renamed from: f  reason: collision with root package name */
    public final int f9051f;

    /* renamed from: g  reason: collision with root package name */
    public final int f9052g;

    /* renamed from: h  reason: collision with root package name */
    public final int f9053h;

    /* renamed from: i  reason: collision with root package name */
    public final short[] f9054i;
    public short[] j;
    public int k;
    public short[] l;
    public int m;
    public short[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;

    public v(int i2, int i3, float f2, float f3, int i4) {
        this.f9046a = i2;
        this.f9047b = i3;
        this.f9048c = f2;
        this.f9049d = f3;
        this.f9050e = i2 / i4;
        this.f9051f = i2 / 400;
        this.f9052g = i2 / 65;
        this.f9053h = this.f9052g * 2;
        int i5 = this.f9053h;
        this.f9054i = new short[i5];
        this.j = new short[i5 * i3];
        this.l = new short[i5 * i3];
        this.n = new short[i5 * i3];
    }

    public void a(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f9047b, this.m);
        shortBuffer.put(this.l, 0, this.f9047b * min);
        this.m -= min;
        short[] sArr = this.l;
        int i2 = this.f9047b;
        System.arraycopy(sArr, min * i2, sArr, 0, this.m * i2);
    }

    public void b(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i2 = this.f9047b;
        int i3 = remaining / i2;
        this.j = c(this.j, this.k, i3);
        shortBuffer.get(this.j, this.k * this.f9047b, ((i2 * i3) * 2) / 2);
        this.k += i3;
        c();
    }

    public final short[] c(short[] sArr, int i2, int i3) {
        int length = sArr.length;
        int i4 = this.f9047b;
        int i5 = length / i4;
        return i2 + i3 <= i5 ? sArr : Arrays.copyOf(sArr, (((i5 * 3) / 2) + i3) * i4);
    }

    public void d() {
        int i2;
        int i3 = this.k;
        float f2 = this.f9048c;
        float f3 = this.f9049d;
        int i4 = this.m + ((int) ((((i3 / (f2 / f3)) + this.o) / (this.f9050e * f3)) + 0.5f));
        this.j = c(this.j, i3, (this.f9053h * 2) + i3);
        int i5 = 0;
        while (true) {
            i2 = this.f9053h;
            int i6 = this.f9047b;
            if (i5 >= i2 * 2 * i6) {
                break;
            }
            this.j[(i6 * i3) + i5] = 0;
            i5++;
        }
        this.k += i2 * 2;
        c();
        if (this.m > i4) {
            this.m = i4;
        }
        this.k = 0;
        this.r = 0;
        this.o = 0;
    }

    public final void c(int i2) {
        if (i2 != 0) {
            short[] sArr = this.n;
            int i3 = this.f9047b;
            System.arraycopy(sArr, i2 * i3, sArr, 0, (this.o - i2) * i3);
            this.o -= i2;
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

    public final void c() {
        int i2 = this.m;
        float f2 = this.f9048c;
        float f3 = this.f9049d;
        float f4 = f2 / f3;
        float f5 = this.f9050e * f3;
        double d2 = f4;
        if (d2 > 1.00001d || d2 < 0.99999d) {
            a(f4);
        } else {
            a(this.j, 0, this.k);
            this.k = 0;
        }
        if (f5 != 1.0f) {
            a(f5, i2);
        }
    }

    public final void b(short[] sArr, int i2, int i3) {
        int i4 = this.f9053h / i3;
        int i5 = this.f9047b;
        int i6 = i3 * i5;
        int i7 = i2 * i5;
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 += sArr[(i8 * i6) + i7 + i10];
            }
            this.f9054i[i8] = (short) (i9 / i6);
        }
    }

    public final void b(int i2) {
        int i3 = this.m - i2;
        this.n = c(this.n, this.o, i3);
        short[] sArr = this.l;
        int i4 = this.f9047b;
        System.arraycopy(sArr, i2 * i4, this.n, this.o * i4, i4 * i3);
        this.m = i2;
        this.o += i3;
    }

    public final void a(short[] sArr, int i2, int i3) {
        this.l = c(this.l, this.m, i3);
        int i4 = this.f9047b;
        System.arraycopy(sArr, i2 * i4, this.l, this.m * i4, i4 * i3);
        this.m += i3;
    }

    public final void d(int i2) {
        int i3 = this.k - i2;
        short[] sArr = this.j;
        int i4 = this.f9047b;
        System.arraycopy(sArr, i2 * i4, sArr, 0, i4 * i3);
        this.k = i3;
    }

    public final short b(short[] sArr, int i2, int i3, int i4) {
        short s = sArr[i2];
        short s2 = sArr[i2 + this.f9047b];
        int i5 = this.q * i3;
        int i6 = this.p;
        int i7 = i6 * i4;
        int i8 = (i6 + 1) * i4;
        int i9 = i8 - i5;
        int i10 = i8 - i7;
        return (short) (((s * i9) + ((i10 - i9) * s2)) / i10);
    }

    public final int a(int i2) {
        int min = Math.min(this.f9053h, this.r);
        a(this.j, i2, min);
        this.r -= min;
        return min;
    }

    public final int a(short[] sArr, int i2, int i3, int i4) {
        int i5 = i2 * this.f9047b;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 255;
        while (i3 <= i4) {
            int i10 = 0;
            for (int i11 = 0; i11 < i3; i11++) {
                i10 += Math.abs(sArr[i5 + i11] - sArr[(i5 + i3) + i11]);
            }
            if (i10 * i7 < i6 * i3) {
                i7 = i3;
                i6 = i10;
            }
            if (i10 * i9 > i8 * i3) {
                i9 = i3;
                i8 = i10;
            }
            i3++;
        }
        this.u = i6 / i7;
        this.v = i8 / i9;
        return i7;
    }

    public final int b(short[] sArr, int i2, float f2, int i3) {
        int i4;
        if (f2 >= 2.0f) {
            i4 = (int) (i3 / (f2 - 1.0f));
        } else {
            this.r = (int) ((i3 * (2.0f - f2)) / (f2 - 1.0f));
            i4 = i3;
        }
        this.l = c(this.l, this.m, i4);
        a(i4, this.f9047b, this.l, this.m, sArr, i2, sArr, i2 + i3);
        this.m += i4;
        return i4;
    }

    public final boolean a(int i2, int i3) {
        return i2 != 0 && this.s != 0 && i3 <= i2 * 3 && i2 * 2 > this.t * 3;
    }

    public final int a(short[] sArr, int i2) {
        int i3;
        int i4 = this.f9046a;
        int i5 = i4 > 4000 ? i4 / 4000 : 1;
        if (this.f9047b == 1 && i5 == 1) {
            i3 = a(sArr, i2, this.f9051f, this.f9052g);
        } else {
            b(sArr, i2, i5);
            int a2 = a(this.f9054i, 0, this.f9051f / i5, this.f9052g / i5);
            if (i5 != 1) {
                int i6 = a2 * i5;
                int i7 = i5 * 4;
                int i8 = i6 - i7;
                int i9 = i6 + i7;
                int i10 = this.f9051f;
                if (i8 >= i10) {
                    i10 = i8;
                }
                int i11 = this.f9052g;
                if (i9 > i11) {
                    i9 = i11;
                }
                if (this.f9047b == 1) {
                    i3 = a(sArr, i2, i10, i9);
                } else {
                    b(sArr, i2, 1);
                    i3 = a(this.f9054i, 0, i10, i9);
                }
            } else {
                i3 = a2;
            }
        }
        int i12 = a(this.u, this.v) ? this.s : i3;
        this.t = this.u;
        this.s = i3;
        return i12;
    }

    public final void a(float f2, int i2) {
        int i3;
        int i4;
        if (this.m != i2) {
            int i5 = this.f9046a;
            int i6 = (int) (i5 / f2);
            while (true) {
                if (i6 <= 16384 && i5 <= 16384) {
                    break;
                }
                i6 /= 2;
                i5 /= 2;
            }
            b(i2);
            int i7 = 0;
            while (true) {
                int i8 = this.o;
                boolean z = true;
                if (i7 < i8 - 1) {
                    while (true) {
                        i3 = this.p;
                        int i9 = (i3 + 1) * i6;
                        i4 = this.q;
                        if (i9 <= i4 * i5) {
                            break;
                        }
                        this.l = c(this.l, this.m, 1);
                        int i10 = 0;
                        while (true) {
                            int i11 = this.f9047b;
                            if (i10 < i11) {
                                this.l[(this.m * i11) + i10] = b(this.n, (i11 * i7) + i10, i5, i6);
                                i10++;
                            }
                        }
                        this.q++;
                        this.m++;
                    }
                    this.p = i3 + 1;
                    if (this.p == i5) {
                        this.p = 0;
                        if (i4 != i6) {
                            z = false;
                        }
                        e.b(z);
                        this.q = 0;
                    }
                    i7++;
                } else {
                    c(i8 - 1);
                    return;
                }
            }
        }
    }

    public final int a(short[] sArr, int i2, float f2, int i3) {
        int i4;
        if (f2 < 0.5f) {
            i4 = (int) ((i3 * f2) / (1.0f - f2));
        } else {
            this.r = (int) ((i3 * ((2.0f * f2) - 1.0f)) / (1.0f - f2));
            i4 = i3;
        }
        int i5 = i3 + i4;
        this.l = c(this.l, this.m, i5);
        int i6 = this.f9047b;
        System.arraycopy(sArr, i2 * i6, this.l, this.m * i6, i6 * i3);
        a(i4, this.f9047b, this.l, this.m + i3, sArr, i2 + i3, sArr, i2);
        this.m += i5;
        return i4;
    }

    public final void a(float f2) {
        int a2;
        int i2 = this.k;
        if (i2 >= this.f9053h) {
            int i3 = 0;
            do {
                if (this.r > 0) {
                    a2 = a(i3);
                } else {
                    int a3 = a(this.j, i3);
                    if (f2 > 1.0d) {
                        a2 = a3 + b(this.j, i3, f2, a3);
                    } else {
                        a2 = a(this.j, i3, f2, a3);
                    }
                }
                i3 += a2;
            } while (this.f9053h + i3 <= i2);
            d(i3);
        }
    }

    public static void a(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i4 * i3) + i7;
            int i9 = (i6 * i3) + i7;
            int i10 = (i5 * i3) + i7;
            for (int i11 = 0; i11 < i2; i11++) {
                sArr[i8] = (short) (((sArr2[i10] * (i2 - i11)) + (sArr3[i9] * i11)) / i2);
                i8 += i3;
                i10 += i3;
                i9 += i3;
            }
        }
    }
}
