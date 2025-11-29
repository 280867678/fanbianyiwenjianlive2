package com.shuyu.gsyvideoplayer.p296f;

/* compiled from: AnimatedGifEncoder.java */
/* renamed from: com.shuyu.gsyvideoplayer.f.m */
/* loaded from: classes2.dex */
class C5673m {

    /* renamed from: A */
    protected static final int f30282A = 18;

    /* renamed from: B */
    protected static final int f30283B = 262144;

    /* renamed from: a */
    protected static final int f30284a = 256;

    /* renamed from: b */
    protected static final int f30285b = 499;

    /* renamed from: c */
    protected static final int f30286c = 491;

    /* renamed from: d */
    protected static final int f30287d = 487;

    /* renamed from: e */
    protected static final int f30288e = 503;

    /* renamed from: f */
    protected static final int f30289f = 1509;

    /* renamed from: g */
    protected static final int f30290g = 255;

    /* renamed from: h */
    protected static final int f30291h = 4;

    /* renamed from: i */
    protected static final int f30292i = 100;

    /* renamed from: j */
    protected static final int f30293j = 16;

    /* renamed from: k */
    protected static final int f30294k = 65536;

    /* renamed from: l */
    protected static final int f30295l = 10;

    /* renamed from: m */
    protected static final int f30296m = 1024;

    /* renamed from: n */
    protected static final int f30297n = 10;

    /* renamed from: o */
    protected static final int f30298o = 64;

    /* renamed from: p */
    protected static final int f30299p = 65536;

    /* renamed from: q */
    protected static final int f30300q = 32;

    /* renamed from: r */
    protected static final int f30301r = 6;

    /* renamed from: s */
    protected static final int f30302s = 64;

    /* renamed from: t */
    protected static final int f30303t = 2048;

    /* renamed from: u */
    protected static final int f30304u = 30;

    /* renamed from: v */
    protected static final int f30305v = 10;

    /* renamed from: w */
    protected static final int f30306w = 1024;

    /* renamed from: y */
    protected static final int f30307y = 8;

    /* renamed from: z */
    protected static final int f30308z = 256;

    /* renamed from: C */
    protected byte[] f30309C;

    /* renamed from: D */
    protected int f30310D;

    /* renamed from: E */
    protected int f30311E;

    /* renamed from: x */
    protected int f30317x;

    /* renamed from: G */
    protected int[] f30313G = new int[256];

    /* renamed from: H */
    protected int[] f30314H = new int[256];

    /* renamed from: I */
    protected int[] f30315I = new int[256];

    /* renamed from: J */
    protected int[] f30316J = new int[32];

    /* renamed from: F */
    protected int[][] f30312F = new int[256];

    public C5673m(byte[] bArr, int i, int i2) {
        this.f30309C = bArr;
        this.f30310D = i;
        this.f30311E = i2;
        for (int i3 = 0; i3 < 256; i3++) {
            int[][] iArr = this.f30312F;
            iArr[i3] = new int[4];
            int[] iArr2 = iArr[i3];
            int i4 = (i3 << 12) / 256;
            iArr2[2] = i4;
            iArr2[1] = i4;
            iArr2[0] = i4;
            this.f30315I[i3] = 256;
            this.f30314H[i3] = 0;
        }
    }

    /* renamed from: a */
    public byte[] m5337a() {
        byte[] bArr = new byte[768];
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[this.f30312F[i][3]] = i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = iArr[i3];
            int i5 = i2 + 1;
            int[][] iArr2 = this.f30312F;
            bArr[i2] = (byte) iArr2[i4][0];
            int i6 = i5 + 1;
            bArr[i5] = (byte) iArr2[i4][1];
            i2 = i6 + 1;
            bArr[i6] = (byte) iArr2[i4][2];
        }
        return bArr;
    }

    /* renamed from: b */
    public void m5334b() {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < 256) {
            int[] iArr = this.f30312F[i];
            int i4 = i + 1;
            int i5 = i;
            int i6 = iArr[1];
            for (int i7 = i4; i7 < 256; i7++) {
                int[] iArr2 = this.f30312F[i7];
                if (iArr2[1] < i6) {
                    i6 = iArr2[1];
                    i5 = i7;
                }
            }
            int[] iArr3 = this.f30312F[i5];
            if (i != i5) {
                int i8 = iArr3[0];
                iArr3[0] = iArr[0];
                iArr[0] = i8;
                int i9 = iArr3[1];
                iArr3[1] = iArr[1];
                iArr[1] = i9;
                int i10 = iArr3[2];
                iArr3[2] = iArr[2];
                iArr[2] = i10;
                int i11 = iArr3[3];
                iArr3[3] = iArr[3];
                iArr[3] = i11;
            }
            if (i6 != i2) {
                this.f30313G[i2] = (i3 + i) >> 1;
                while (true) {
                    i2++;
                    if (i2 >= i6) {
                        break;
                    }
                    this.f30313G[i2] = i;
                }
                i3 = i;
                i2 = i6;
            }
            i = i4;
        }
        this.f30313G[i2] = (i3 + 255) >> 1;
        for (int i12 = i2 + 1; i12 < 256; i12++) {
            this.f30313G[i12] = 255;
        }
    }

    /* renamed from: c */
    public void m5331c() {
        int i;
        if (this.f30310D < f30289f) {
            this.f30311E = 1;
        }
        int i2 = this.f30311E;
        this.f30317x = ((i2 - 1) / 3) + 30;
        byte[] bArr = this.f30309C;
        int i3 = this.f30310D;
        int i4 = i3 / (i2 * 3);
        int i5 = i4 / 100;
        for (int i6 = 0; i6 < 32; i6++) {
            this.f30316J[i6] = 1024 * (((1024 - (i6 * i6)) * 256) / 1024);
        }
        int i7 = this.f30310D;
        if (i7 < f30289f) {
            i = 3;
        } else if (i7 % f30285b != 0) {
            i = 1497;
        } else if (i7 % f30286c != 0) {
            i = 1473;
        } else {
            i = i7 % f30287d != 0 ? 1461 : f30289f;
        }
        int i8 = i5;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1024;
        int i12 = 32;
        int i13 = 2048;
        while (i9 < i4) {
            int i14 = (bArr[i10 + 0] & 255) << 4;
            int i15 = (bArr[i10 + 1] & 255) << 4;
            int i16 = (bArr[i10 + 2] & 255) << 4;
            int b = m5333b(i14, i15, i16);
            m5332b(i11, b, i14, i15, i16);
            if (i12 != 0) {
                m5335a(i12, b, i14, i15, i16);
            }
            i10 += i;
            if (i10 >= i3) {
                i10 -= this.f30310D;
            }
            i9++;
            if (i8 == 0) {
                i8 = 1;
            }
            if (i9 % i8 == 0) {
                i11 -= i11 / this.f30317x;
                i13 -= i13 / 30;
                int i17 = i13 >> 6;
                if (i17 <= 1) {
                    i17 = 0;
                }
                for (int i18 = 0; i18 < i17; i18++) {
                    int i19 = i17 * i17;
                    this.f30316J[i18] = (((i19 - (i18 * i18)) * 256) / i19) * i11;
                }
                i12 = i17;
            }
        }
    }

    /* renamed from: a */
    public int m5336a(int i, int i2, int i3) {
        int i4 = this.f30313G[i2];
        int i5 = i4 - 1;
        int i6 = -1;
        int i7 = 1000;
        while (true) {
            if (i4 >= 256 && i5 < 0) {
                return i6;
            }
            if (i4 < 256) {
                int[] iArr = this.f30312F[i4];
                int i8 = iArr[1] - i2;
                if (i8 >= i7) {
                    i4 = 256;
                } else {
                    i4++;
                    if (i8 < 0) {
                        i8 = -i8;
                    }
                    int i9 = iArr[0] - i;
                    if (i9 < 0) {
                        i9 = -i9;
                    }
                    int i10 = i8 + i9;
                    if (i10 < i7) {
                        int i11 = iArr[2] - i3;
                        if (i11 < 0) {
                            i11 = -i11;
                        }
                        int i12 = i10 + i11;
                        if (i12 < i7) {
                            i6 = iArr[3];
                            i7 = i12;
                        }
                    }
                }
            }
            if (i5 >= 0) {
                int[] iArr2 = this.f30312F[i5];
                int i13 = i2 - iArr2[1];
                if (i13 >= i7) {
                    i5 = -1;
                } else {
                    i5--;
                    if (i13 < 0) {
                        i13 = -i13;
                    }
                    int i14 = iArr2[0] - i;
                    if (i14 < 0) {
                        i14 = -i14;
                    }
                    int i15 = i13 + i14;
                    if (i15 < i7) {
                        int i16 = iArr2[2] - i3;
                        if (i16 < 0) {
                            i16 = -i16;
                        }
                        int i17 = i16 + i15;
                        if (i17 < i7) {
                            i6 = iArr2[3];
                            i7 = i17;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public byte[] m5330d() {
        m5331c();
        m5329e();
        m5334b();
        return m5337a();
    }

    /* renamed from: e */
    public void m5329e() {
        for (int i = 0; i < 256; i++) {
            int[][] iArr = this.f30312F;
            int[] iArr2 = iArr[i];
            iArr2[0] = iArr2[0] >> 4;
            int[] iArr3 = iArr[i];
            iArr3[1] = iArr3[1] >> 4;
            int[] iArr4 = iArr[i];
            iArr4[2] = iArr4[2] >> 4;
            iArr[i][3] = i;
        }
    }

    /* renamed from: a */
    protected void m5335a(int i, int i2, int i3, int i4, int i5) {
        int i6 = i2 - i;
        if (i6 < -1) {
            i6 = -1;
        }
        int i7 = i2 + i;
        if (i7 > 256) {
            i7 = 256;
        }
        int i8 = i2 + 1;
        int i9 = i2 - 1;
        int i10 = 1;
        while (true) {
            if (i8 < i7 || i9 > i6) {
                int i11 = i10 + 1;
                int i12 = this.f30316J[i10];
                if (i8 < i7) {
                    i8++;
                    int[] iArr = this.f30312F[i8];
                    try {
                        iArr[0] = iArr[0] - (((iArr[0] - i3) * i12) / 262144);
                        iArr[1] = iArr[1] - (((iArr[1] - i4) * i12) / 262144);
                        iArr[2] = iArr[2] - (((iArr[2] - i5) * i12) / 262144);
                    } catch (Exception unused) {
                    }
                }
                if (i9 > i6) {
                    i9--;
                    int[] iArr2 = this.f30312F[i9];
                    try {
                        iArr2[0] = iArr2[0] - (((iArr2[0] - i3) * i12) / 262144);
                        iArr2[1] = iArr2[1] - (((iArr2[1] - i4) * i12) / 262144);
                        iArr2[2] = iArr2[2] - ((i12 * (iArr2[2] - i5)) / 262144);
                    } catch (Exception unused2) {
                    }
                    i10 = i11;
                } else {
                    i10 = i11;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    protected void m5332b(int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.f30312F[i2];
        iArr[0] = iArr[0] - (((iArr[0] - i3) * i) / 1024);
        iArr[1] = iArr[1] - (((iArr[1] - i4) * i) / 1024);
        iArr[2] = iArr[2] - ((i * (iArr[2] - i5)) / 1024);
    }

    /* renamed from: b */
    protected int m5333b(int i, int i2, int i3) {
        int i4 = -1;
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < 256; i8++) {
            int[] iArr = this.f30312F[i8];
            int i9 = iArr[0] - i;
            if (i9 < 0) {
                i9 = -i9;
            }
            int i10 = iArr[1] - i2;
            if (i10 < 0) {
                i10 = -i10;
            }
            int i11 = i9 + i10;
            int i12 = iArr[2] - i3;
            if (i12 < 0) {
                i12 = -i12;
            }
            int i13 = i11 + i12;
            if (i13 < i6) {
                i4 = i8;
                i6 = i13;
            }
            int i14 = i13 - (this.f30314H[i8] >> 12);
            if (i14 < i7) {
                i5 = i8;
                i7 = i14;
            }
            int[] iArr2 = this.f30315I;
            int i15 = iArr2[i8] >> 10;
            iArr2[i8] = iArr2[i8] - i15;
            int[] iArr3 = this.f30314H;
            iArr3[i8] = iArr3[i8] + (i15 << 10);
        }
        int[] iArr4 = this.f30315I;
        iArr4[i4] = iArr4[i4] + 64;
        int[] iArr5 = this.f30314H;
        iArr5[i4] = iArr5[i4] - 65536;
        return i5;
    }
}
