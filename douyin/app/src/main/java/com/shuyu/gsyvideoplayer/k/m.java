package com.shuyu.gsyvideoplayer.k;

/* compiled from: AnimatedGifEncoder.java */
/* loaded from: classes2.dex */
class m {
    protected static final int A = 6;
    protected static final int B = 64;
    protected static final int C = 2048;
    protected static final int D = 30;
    protected static final int E = 10;
    protected static final int F = 1024;
    protected static final int G = 8;
    protected static final int H = 256;
    protected static final int I = 18;
    protected static final int J = 262144;
    protected static final int j = 256;
    protected static final int k = 499;
    protected static final int l = 491;
    protected static final int m = 487;
    protected static final int n = 503;
    protected static final int o = 1509;
    protected static final int p = 255;
    protected static final int q = 4;
    protected static final int r = 100;
    protected static final int s = 16;
    protected static final int t = 65536;
    protected static final int u = 10;
    protected static final int v = 1024;
    protected static final int w = 10;
    protected static final int x = 64;
    protected static final int y = 65536;
    protected static final int z = 32;

    /* renamed from: a  reason: collision with root package name */
    protected int f9557a;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f9558b;

    /* renamed from: c  reason: collision with root package name */
    protected int f9559c;

    /* renamed from: d  reason: collision with root package name */
    protected int f9560d;
    protected int[] f = new int[256];
    protected int[] g = new int[256];
    protected int[] h = new int[256];
    protected int[] i = new int[32];
    protected int[][] e = new int[256];

    public m(byte[] bArr, int i, int i2) {
        this.f9558b = bArr;
        this.f9559c = i;
        this.f9560d = i2;
        for (int i3 = 0; i3 < 256; i3++) {
            int[][] iArr = this.e;
            iArr[i3] = new int[4];
            int[] iArr2 = iArr[i3];
            int i4 = (i3 << 12) / 256;
            iArr2[2] = i4;
            iArr2[1] = i4;
            iArr2[0] = i4;
            this.h[i3] = 256;
            this.g[i3] = 0;
        }
    }

    public byte[] a() {
        byte[] bArr = new byte[768];
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[this.e[i][3]] = i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = iArr[i3];
            int i5 = i2 + 1;
            int[][] iArr2 = this.e;
            bArr[i2] = (byte) iArr2[i4][0];
            int i6 = i5 + 1;
            bArr[i5] = (byte) iArr2[i4][1];
            i2 = i6 + 1;
            bArr[i6] = (byte) iArr2[i4][2];
        }
        return bArr;
    }

    public void b() {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < 256) {
            int[] iArr = this.e[i];
            int i4 = i + 1;
            int i5 = i;
            int i6 = iArr[1];
            for (int i7 = i4; i7 < 256; i7++) {
                int[] iArr2 = this.e[i7];
                if (iArr2[1] < i6) {
                    i6 = iArr2[1];
                    i5 = i7;
                }
            }
            int[] iArr3 = this.e[i5];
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
                this.f[i2] = (i3 + i) >> 1;
                while (true) {
                    i2++;
                    if (i2 >= i6) {
                        break;
                    }
                    this.f[i2] = i;
                }
                i3 = i;
                i2 = i6;
            }
            i = i4;
        }
        this.f[i2] = (i3 + 255) >> 1;
        for (int i12 = i2 + 1; i12 < 256; i12++) {
            this.f[i12] = 255;
        }
    }

    public void c() {
        int i;
        if (this.f9559c < o) {
            this.f9560d = 1;
        }
        int i2 = this.f9560d;
        this.f9557a = ((i2 - 1) / 3) + 30;
        byte[] bArr = this.f9558b;
        int i3 = this.f9559c;
        int i4 = i3 / (i2 * 3);
        int i5 = i4 / 100;
        for (int i6 = 0; i6 < 32; i6++) {
            this.i[i6] = 1024 * (((1024 - (i6 * i6)) * 256) / 1024);
        }
        int i7 = this.f9559c;
        if (i7 < o) {
            i = 3;
        } else if (i7 % k != 0) {
            i = 1497;
        } else if (i7 % l != 0) {
            i = 1473;
        } else {
            i = i7 % m != 0 ? 1461 : o;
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
            int a2 = a(i14, i15, i16);
            b(i11, a2, i14, i15, i16);
            if (i12 != 0) {
                a(i12, a2, i14, i15, i16);
            }
            i10 += i;
            if (i10 >= i3) {
                i10 -= this.f9559c;
            }
            i9++;
            if (i8 == 0) {
                i8 = 1;
            }
            if (i9 % i8 == 0) {
                i11 -= i11 / this.f9557a;
                i13 -= i13 / 30;
                int i17 = i13 >> 6;
                if (i17 <= 1) {
                    i17 = 0;
                }
                for (int i18 = 0; i18 < i17; i18++) {
                    int i19 = i17 * i17;
                    this.i[i18] = (((i19 - (i18 * i18)) * 256) / i19) * i11;
                }
                i12 = i17;
            }
        }
    }

    public byte[] d() {
        c();
        e();
        b();
        return a();
    }

    public void e() {
        for (int i = 0; i < 256; i++) {
            int[][] iArr = this.e;
            int[] iArr2 = iArr[i];
            iArr2[0] = iArr2[0] >> 4;
            int[] iArr3 = iArr[i];
            iArr3[1] = iArr3[1] >> 4;
            int[] iArr4 = iArr[i];
            iArr4[2] = iArr4[2] >> 4;
            iArr[i][3] = i;
        }
    }

    protected void a(int i, int i2, int i3, int i4, int i5) {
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
                int i12 = this.i[i10];
                if (i8 < i7) {
                    i8++;
                    int[] iArr = this.e[i8];
                    try {
                        iArr[0] = iArr[0] - (((iArr[0] - i3) * i12) / 262144);
                        iArr[1] = iArr[1] - (((iArr[1] - i4) * i12) / 262144);
                        iArr[2] = iArr[2] - (((iArr[2] - i5) * i12) / 262144);
                    } catch (Exception unused) {
                    }
                }
                if (i9 > i6) {
                    i9--;
                    int[] iArr2 = this.e[i9];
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

    protected int a(int i, int i2, int i3) {
        int i4 = -1;
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < 256; i8++) {
            int[] iArr = this.e[i8];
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
            int i14 = i13 - (this.g[i8] >> 12);
            if (i14 < i7) {
                i5 = i8;
                i7 = i14;
            }
            int[] iArr2 = this.h;
            int i15 = iArr2[i8] >> 10;
            iArr2[i8] = iArr2[i8] - i15;
            int[] iArr3 = this.g;
            iArr3[i8] = iArr3[i8] + (i15 << 10);
        }
        int[] iArr4 = this.h;
        iArr4[i4] = iArr4[i4] + 64;
        int[] iArr5 = this.g;
        iArr5[i4] = iArr5[i4] - 65536;
        return i5;
    }

    public int b(int i, int i2, int i3) {
        int i4 = this.f[i2];
        int i5 = i4 - 1;
        int i6 = -1;
        int i7 = 1000;
        while (true) {
            if (i4 >= 256 && i5 < 0) {
                return i6;
            }
            if (i4 < 256) {
                int[] iArr = this.e[i4];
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
                int[] iArr2 = this.e[i5];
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

    protected void b(int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.e[i2];
        iArr[0] = iArr[0] - (((iArr[0] - i3) * i) / 1024);
        iArr[1] = iArr[1] - (((iArr[1] - i4) * i) / 1024);
        iArr[2] = iArr[2] - ((i * (iArr[2] - i5)) / 1024);
    }
}
