package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.C6808a;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.audio.o */
/* loaded from: classes4.dex */
final class C6005o {

    /* renamed from: a */
    private static final int f17596a = 65;

    /* renamed from: b */
    private static final int f17597b = 400;

    /* renamed from: c */
    private static final int f17598c = 4000;

    /* renamed from: d */
    private final int f17599d;

    /* renamed from: e */
    private final int f17600e;

    /* renamed from: f */
    private final float f17601f;

    /* renamed from: g */
    private final float f17602g;

    /* renamed from: h */
    private final float f17603h;

    /* renamed from: i */
    private final int f17604i;

    /* renamed from: j */
    private final int f17605j;

    /* renamed from: k */
    private final int f17606k;

    /* renamed from: l */
    private final short[] f17607l;

    /* renamed from: m */
    private short[] f17608m;

    /* renamed from: n */
    private int f17609n;

    /* renamed from: o */
    private short[] f17610o;

    /* renamed from: p */
    private int f17611p;

    /* renamed from: q */
    private short[] f17612q;

    /* renamed from: r */
    private int f17613r;

    /* renamed from: s */
    private int f17614s;

    /* renamed from: t */
    private int f17615t;

    /* renamed from: u */
    private int f17616u;

    /* renamed from: v */
    private int f17617v;

    /* renamed from: w */
    private int f17618w;

    /* renamed from: x */
    private int f17619x;

    /* renamed from: y */
    private int f17620y;

    public C6005o(int i, int i2, float f, float f2, int i3) {
        this.f17599d = i;
        this.f17600e = i2;
        this.f17601f = f;
        this.f17602g = f2;
        this.f17603h = i / i3;
        this.f17604i = i / 400;
        this.f17605j = i / 65;
        this.f17606k = this.f17605j * 2;
        int i4 = this.f17606k;
        this.f17607l = new short[i4];
        this.f17608m = new short[i4 * i2];
        this.f17610o = new short[i4 * i2];
        this.f17612q = new short[i4 * i2];
    }

    /* renamed from: a */
    public void m50815a(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.f17600e;
        int i2 = remaining / i;
        this.f17608m = m50812a(this.f17608m, this.f17609n, i2);
        shortBuffer.get(this.f17608m, this.f17609n * this.f17600e, ((i * i2) * 2) / 2);
        this.f17609n += i2;
        m50801d();
    }

    /* renamed from: b */
    public void m50808b(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f17600e, this.f17611p);
        shortBuffer.put(this.f17610o, 0, this.f17600e * min);
        this.f17611p -= min;
        short[] sArr = this.f17610o;
        int i = this.f17600e;
        System.arraycopy(sArr, min * i, sArr, 0, this.f17611p * i);
    }

    /* renamed from: a */
    public void m50821a() {
        int i;
        int i2 = this.f17609n;
        float f = this.f17601f;
        float f2 = this.f17602g;
        int i3 = this.f17611p + ((int) ((((i2 / (f / f2)) + this.f17613r) / (this.f17603h * f2)) + 0.5f));
        this.f17608m = m50812a(this.f17608m, i2, (this.f17606k * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f17606k;
            int i5 = this.f17600e;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f17608m[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f17609n += i * 2;
        m50801d();
        if (this.f17611p > i3) {
            this.f17611p = i3;
        }
        this.f17609n = 0;
        this.f17616u = 0;
        this.f17613r = 0;
    }

    /* renamed from: b */
    public void m50810b() {
        this.f17609n = 0;
        this.f17611p = 0;
        this.f17613r = 0;
        this.f17614s = 0;
        this.f17615t = 0;
        this.f17616u = 0;
        this.f17617v = 0;
        this.f17618w = 0;
        this.f17619x = 0;
        this.f17620y = 0;
    }

    /* renamed from: c */
    public int m50804c() {
        return this.f17611p;
    }

    /* renamed from: a */
    private short[] m50812a(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f17600e;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* renamed from: a */
    private void m50818a(int i) {
        int i2 = this.f17609n - i;
        short[] sArr = this.f17608m;
        int i3 = this.f17600e;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f17609n = i2;
    }

    /* renamed from: b */
    private void m50806b(short[] sArr, int i, int i2) {
        this.f17610o = m50812a(this.f17610o, this.f17611p, i2);
        int i3 = this.f17600e;
        System.arraycopy(sArr, i * i3, this.f17610o, this.f17611p * i3, i3 * i2);
        this.f17611p += i2;
    }

    /* renamed from: b */
    private int m50809b(int i) {
        int min = Math.min(this.f17606k, this.f17616u);
        m50806b(this.f17608m, i, min);
        this.f17616u -= min;
        return min;
    }

    /* renamed from: c */
    private void m50802c(short[] sArr, int i, int i2) {
        int i3 = this.f17606k / i2;
        int i4 = this.f17600e;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f17607l[i7] = (short) (i8 / i5);
        }
    }

    /* renamed from: a */
    private int m50811a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f17600e;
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
        this.f17619x = i5 / i6;
        this.f17620y = i7 / i8;
        return i6;
    }

    /* renamed from: a */
    private boolean m50817a(int i, int i2) {
        return i != 0 && this.f17617v != 0 && i2 <= i * 3 && i * 2 > this.f17618w * 3;
    }

    /* renamed from: a */
    private int m50814a(short[] sArr, int i) {
        int i2;
        int i3 = this.f17599d;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.f17600e == 1 && i4 == 1) {
            i2 = m50811a(sArr, i, this.f17604i, this.f17605j);
        } else {
            m50802c(sArr, i, i4);
            int a = m50811a(this.f17607l, 0, this.f17604i / i4, this.f17605j / i4);
            if (i4 != 1) {
                int i5 = a * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.f17604i;
                if (i7 >= i9) {
                    i9 = i7;
                }
                int i10 = this.f17605j;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.f17600e == 1) {
                    i2 = m50811a(sArr, i, i9, i8);
                } else {
                    m50802c(sArr, i, 1);
                    i2 = m50811a(this.f17607l, 0, i9, i8);
                }
            } else {
                i2 = a;
            }
        }
        int i11 = m50817a(this.f17619x, this.f17620y) ? this.f17617v : i2;
        this.f17618w = this.f17619x;
        this.f17617v = i2;
        return i11;
    }

    /* renamed from: c */
    private void m50803c(int i) {
        int i2 = this.f17611p - i;
        this.f17612q = m50812a(this.f17612q, this.f17613r, i2);
        short[] sArr = this.f17610o;
        int i3 = this.f17600e;
        System.arraycopy(sArr, i * i3, this.f17612q, this.f17613r * i3, i3 * i2);
        this.f17611p = i;
        this.f17613r += i2;
    }

    /* renamed from: d */
    private void m50800d(int i) {
        if (i != 0) {
            short[] sArr = this.f17612q;
            int i2 = this.f17600e;
            System.arraycopy(sArr, i * i2, sArr, 0, (this.f17613r - i) * i2);
            this.f17613r -= i;
        }
    }

    /* renamed from: b */
    private short m50805b(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f17600e];
        int i4 = this.f17615t * i2;
        int i5 = this.f17614s;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* renamed from: a */
    private void m50819a(float f, int i) {
        int i2;
        int i3;
        if (this.f17611p != i) {
            int i4 = this.f17599d;
            int i5 = (int) (i4 / f);
            while (true) {
                if (i5 <= 16384 && i4 <= 16384) {
                    break;
                }
                i5 /= 2;
                i4 /= 2;
            }
            m50803c(i);
            int i6 = 0;
            while (true) {
                int i7 = this.f17613r;
                boolean z = true;
                if (i6 < i7 - 1) {
                    while (true) {
                        i2 = this.f17614s;
                        int i8 = (i2 + 1) * i5;
                        i3 = this.f17615t;
                        if (i8 <= i3 * i4) {
                            break;
                        }
                        this.f17610o = m50812a(this.f17610o, this.f17611p, 1);
                        int i9 = 0;
                        while (true) {
                            int i10 = this.f17600e;
                            if (i9 < i10) {
                                this.f17610o[(this.f17611p * i10) + i9] = m50805b(this.f17612q, (i10 * i6) + i9, i4, i5);
                                i9++;
                            }
                        }
                        this.f17615t++;
                        this.f17611p++;
                    }
                    this.f17614s = i2 + 1;
                    if (this.f17614s == i4) {
                        this.f17614s = 0;
                        if (i3 != i5) {
                            z = false;
                        }
                        C6808a.m47822b(z);
                        this.f17615t = 0;
                    }
                    i6++;
                } else {
                    m50800d(i7 - 1);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private int m50813a(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f17616u = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        this.f17610o = m50812a(this.f17610o, this.f17611p, i3);
        m50816a(i3, this.f17600e, this.f17610o, this.f17611p, sArr, i, sArr, i + i2);
        this.f17611p += i3;
        return i3;
    }

    /* renamed from: b */
    private int m50807b(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f17616u = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        this.f17610o = m50812a(this.f17610o, this.f17611p, i4);
        int i5 = this.f17600e;
        System.arraycopy(sArr, i * i5, this.f17610o, this.f17611p * i5, i5 * i2);
        m50816a(i3, this.f17600e, this.f17610o, this.f17611p + i2, sArr, i + i2, sArr, i);
        this.f17611p += i4;
        return i3;
    }

    /* renamed from: a */
    private void m50820a(float f) {
        int b;
        int i = this.f17609n;
        if (i >= this.f17606k) {
            int i2 = 0;
            do {
                if (this.f17616u > 0) {
                    b = m50809b(i2);
                } else {
                    int a = m50814a(this.f17608m, i2);
                    if (f > 1.0d) {
                        b = a + m50813a(this.f17608m, i2, f, a);
                    } else {
                        b = m50807b(this.f17608m, i2, f, a);
                    }
                }
                i2 += b;
            } while (this.f17606k + i2 <= i);
            m50818a(i2);
        }
    }

    /* renamed from: d */
    private void m50801d() {
        int i = this.f17611p;
        float f = this.f17601f;
        float f2 = this.f17602g;
        float f3 = f / f2;
        float f4 = this.f17603h * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m50820a(f3);
        } else {
            m50806b(this.f17608m, 0, this.f17609n);
            this.f17609n = 0;
        }
        if (f4 != 1.0f) {
            m50819a(f4, i);
        }
    }

    /* renamed from: a */
    private static void m50816a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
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
