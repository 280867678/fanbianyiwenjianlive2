package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Sonic {

    /* renamed from: a */
    public final int f14771a;

    /* renamed from: b */
    public final int f14772b;

    /* renamed from: c */
    public final float f14773c;

    /* renamed from: d */
    public final float f14774d;

    /* renamed from: e */
    public final float f14775e;

    /* renamed from: f */
    public final int f14776f;

    /* renamed from: g */
    public final int f14777g;

    /* renamed from: h */
    public final int f14778h;

    /* renamed from: i */
    public final short[] f14779i;

    /* renamed from: j */
    public short[] f14780j;

    /* renamed from: k */
    public int f14781k;

    /* renamed from: l */
    public short[] f14782l;

    /* renamed from: m */
    public int f14783m;

    /* renamed from: n */
    public short[] f14784n;

    /* renamed from: o */
    public int f14785o;

    /* renamed from: p */
    public int f14786p;

    /* renamed from: q */
    public int f14787q;

    /* renamed from: r */
    public int f14788r;

    /* renamed from: s */
    public int f14789s;

    /* renamed from: t */
    public int f14790t;

    /* renamed from: u */
    public int f14791u;

    /* renamed from: v */
    public int f14792v;

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.f14771a = i;
        this.f14772b = i2;
        this.f14773c = f;
        this.f14774d = f2;
        this.f14775e = i / i3;
        this.f14776f = i / TbsListener.ErrorCode.INFO_CODE_BASE;
        this.f14777g = i / 65;
        this.f14778h = this.f14777g * 2;
        int i4 = this.f14778h;
        this.f14779i = new short[i4];
        this.f14780j = new short[i4 * i2];
        this.f14782l = new short[i4 * i2];
        this.f14784n = new short[i4 * i2];
    }

    /* renamed from: a */
    public void m29646a(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f14772b, this.f14783m);
        shortBuffer.put(this.f14782l, 0, this.f14772b * min);
        this.f14783m -= min;
        short[] sArr = this.f14782l;
        int i = this.f14772b;
        System.arraycopy(sArr, min * i, sArr, 0, this.f14783m * i);
    }

    /* renamed from: b */
    public void m29639b(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f14772b;
        int i2 = remaining / i;
        this.f14780j = m29633c(this.f14780j, this.f14781k, i2);
        shortBuffer.get(this.f14780j, this.f14781k * this.f14772b, ((i * i2) * 2) / 2);
        this.f14781k += i2;
        m29632d();
    }

    /* renamed from: c */
    public int m29635c() {
        return this.f14781k * this.f14772b * 2;
    }

    /* renamed from: d */
    public final void m29631d(int i) {
        int i2 = this.f14781k - i;
        short[] sArr = this.f14780j;
        int i3 = this.f14772b;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f14781k = i2;
    }

    /* renamed from: e */
    public void m29630e() {
        int i;
        int i2 = this.f14781k;
        float f = this.f14773c;
        float f2 = this.f14774d;
        int i3 = this.f14783m + ((int) ((((i2 / (f / f2)) + this.f14785o) / (this.f14775e * f2)) + 0.5f));
        this.f14780j = m29633c(this.f14780j, i2, (this.f14778h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f14778h;
            int i5 = this.f14772b;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f14780j[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f14781k += i * 2;
        m29632d();
        if (this.f14783m > i3) {
            this.f14783m = i3;
        }
        this.f14781k = 0;
        this.f14788r = 0;
        this.f14785o = 0;
    }

    /* renamed from: c */
    public final short[] m29633c(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f14772b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: d */
    public final void m29632d() {
        int i = this.f14783m;
        float f = this.f14773c;
        float f2 = this.f14774d;
        float f3 = f / f2;
        float f4 = this.f14775e * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m29651a(f3);
        } else {
            m29643a(this.f14780j, 0, this.f14781k);
            this.f14781k = 0;
        }
        if (f4 != 1.0f) {
            m29650a(f4, i);
        }
    }

    /* renamed from: a */
    public void m29652a() {
        this.f14781k = 0;
        this.f14783m = 0;
        this.f14785o = 0;
        this.f14786p = 0;
        this.f14787q = 0;
        this.f14788r = 0;
        this.f14789s = 0;
        this.f14790t = 0;
        this.f14791u = 0;
        this.f14792v = 0;
    }

    /* renamed from: c */
    public final void m29634c(int i) {
        if (i != 0) {
            short[] sArr = this.f14784n;
            int i2 = this.f14772b;
            System.arraycopy(sArr, i * i2, sArr, 0, (this.f14785o - i) * i2);
            this.f14785o -= i;
        }
    }

    /* renamed from: b */
    public int m29641b() {
        return this.f14783m * this.f14772b * 2;
    }

    /* renamed from: b */
    public final void m29637b(short[] sArr, int i, int i2) {
        int i3 = this.f14778h / i2;
        int i4 = this.f14772b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f14779i[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: b */
    public final void m29640b(int i) {
        int i2 = this.f14783m - i;
        this.f14784n = m29633c(this.f14784n, this.f14785o, i2);
        short[] sArr = this.f14782l;
        int i3 = this.f14772b;
        System.arraycopy(sArr, i * i3, this.f14784n, this.f14785o * i3, i3 * i2);
        this.f14783m = i;
        this.f14785o += i2;
    }

    /* renamed from: a */
    public final void m29643a(short[] sArr, int i, int i2) {
        this.f14782l = m29633c(this.f14782l, this.f14783m, i2);
        int i3 = this.f14772b;
        System.arraycopy(sArr, i * i3, this.f14782l, this.f14783m * i3, i3 * i2);
        this.f14783m += i2;
    }

    /* renamed from: b */
    public final short m29636b(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f14772b];
        int i4 = this.f14787q * i2;
        int i5 = this.f14786p;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: a */
    public final int m29649a(int i) {
        int min = Math.min(this.f14778h, this.f14788r);
        m29643a(this.f14780j, i, min);
        this.f14788r -= min;
        return min;
    }

    /* renamed from: a */
    public final int m29642a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f14772b;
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
        this.f14791u = i5 / i6;
        this.f14792v = i7 / i8;
        return i6;
    }

    /* renamed from: b */
    public final int m29638b(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f14788r = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        this.f14782l = m29633c(this.f14782l, this.f14783m, i3);
        m29647a(i3, this.f14772b, this.f14782l, this.f14783m, sArr, i, sArr, i + i2);
        this.f14783m += i3;
        return i3;
    }

    /* renamed from: a */
    public final boolean m29648a(int i, int i2) {
        return i != 0 && this.f14789s != 0 && i2 <= i * 3 && i * 2 > this.f14790t * 3;
    }

    /* renamed from: a */
    public final int m29645a(short[] sArr, int i) {
        int i2;
        int i3 = this.f14771a;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f14772b == 1 && i4 == 1) {
            i2 = m29642a(sArr, i, this.f14776f, this.f14777g);
        } else {
            m29637b(sArr, i, i4);
            int a = m29642a(this.f14779i, 0, this.f14776f / i4, this.f14777g / i4);
            if (i4 != 1) {
                int i5 = a * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f14776f;
                if (i7 >= i9) {
                    i9 = i7;
                }
                int i10 = this.f14777g;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f14772b == 1) {
                    i2 = m29642a(sArr, i, i9, i8);
                } else {
                    m29637b(sArr, i, 1);
                    i2 = m29642a(this.f14779i, 0, i9, i8);
                }
            } else {
                i2 = a;
            }
        }
        int i11 = m29648a(this.f14791u, this.f14792v) ? this.f14789s : i2;
        this.f14790t = this.f14791u;
        this.f14789s = i2;
        return i11;
    }

    /* renamed from: a */
    public final void m29650a(float f, int i) {
        int i2;
        int i3;
        if (this.f14783m != i) {
            int i4 = this.f14771a;
            int i5 = (int) (i4 / f);
            while (true) {
                if (i5 <= 16384 && i4 <= 16384) {
                    break;
                }
                i5 /= 2;
                i4 /= 2;
            }
            m29640b(i);
            int i6 = 0;
            while (true) {
                int i7 = this.f14785o;
                boolean z = true;
                if (i6 < i7 - 1) {
                    while (true) {
                        i2 = this.f14786p;
                        int i8 = (i2 + 1) * i5;
                        i3 = this.f14787q;
                        if (i8 <= i3 * i4) {
                            break;
                        }
                        this.f14782l = m29633c(this.f14782l, this.f14783m, 1);
                        int i9 = 0;
                        while (true) {
                            int i10 = this.f14772b;
                            if (i9 < i10) {
                                this.f14782l[(this.f14783m * i10) + i9] = m29636b(this.f14784n, (i10 * i6) + i9, i4, i5);
                                i9++;
                            }
                        }
                        this.f14787q++;
                        this.f14783m++;
                    }
                    this.f14786p = i2 + 1;
                    if (this.f14786p == i4) {
                        this.f14786p = 0;
                        if (i3 != i5) {
                            z = false;
                        }
                        Assertions.m25710b(z);
                        this.f14787q = 0;
                    }
                    i6++;
                } else {
                    m29634c(i7 - 1);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final int m29644a(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f14788r = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        this.f14782l = m29633c(this.f14782l, this.f14783m, i4);
        int i5 = this.f14772b;
        System.arraycopy(sArr, i * i5, this.f14782l, this.f14783m * i5, i5 * i2);
        m29647a(i3, this.f14772b, this.f14782l, this.f14783m + i2, sArr, i + i2, sArr, i);
        this.f14783m += i4;
        return i3;
    }

    /* renamed from: a */
    public final void m29651a(float f) {
        int a;
        int i = this.f14781k;
        if (i >= this.f14778h) {
            int i2 = 0;
            do {
                if (this.f14788r > 0) {
                    a = m29649a(i2);
                } else {
                    int a2 = m29645a(this.f14780j, i2);
                    if (f > 1.0d) {
                        a = a2 + m29638b(this.f14780j, i2, f, a2);
                    } else {
                        a = m29644a(this.f14780j, i2, f, a2);
                    }
                }
                i2 += a;
            } while (this.f14778h + i2 <= i);
            m29631d(i2);
        }
    }

    /* renamed from: a */
    public static void m29647a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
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
