package com.google.android.exoplayer2.util;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: NalUnitUtil.java */
/* loaded from: classes.dex */
public final class l {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object c = new Object();
    private static int[] d = new int[10];

    /* compiled from: NalUnitUtil.java */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;
        public final int b;
        public final boolean c;

        public a(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* loaded from: classes.dex */
    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final float d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;

        public b(int i, int i2, int i3, float f, boolean z, boolean z2, int i4, int i5, int i6, boolean z3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = f;
            this.e = z;
            this.f = z2;
            this.g = i4;
            this.h = i5;
            this.i = i6;
            this.j = z3;
        }
    }

    public static void a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < position) {
                int i4 = byteBuffer.get(i) & 255;
                if (i2 == 3) {
                    if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                        ByteBuffer duplicate = byteBuffer.duplicate();
                        duplicate.position(i - 3);
                        duplicate.limit(position);
                        byteBuffer.position(0);
                        byteBuffer.put(duplicate);
                        return;
                    }
                } else if (i4 == 0) {
                    i2++;
                }
                if (i4 != 0) {
                    i2 = 0;
                }
                i = i3;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    public static int b(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    public static int c(byte[] bArr, int i) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = a(bArr, i3, i);
                    if (i3 < i) {
                        if (d.length <= i4) {
                            d = Arrays.copyOf(d, d.length * 2);
                        }
                        i4++;
                        d[i4] = i3;
                        i3 += 3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i10 + 1;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    public static a b(byte[] bArr, int i, int i2) {
        p pVar = new p(bArr, i, i2);
        pVar.c(8);
        int d2 = pVar.d();
        int d3 = pVar.d();
        pVar.e();
        return new a(d2, d3, pVar.b());
    }

    public static boolean a(String str, byte b2) {
        if (!"video/avc".equals(str) || (b2 & 31) != 6) {
            return "video/hevc".equals(str) && ((b2 & 126) >> 1) == 39;
        }
        return true;
    }

    public static int a(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0097, code lost:
        r8 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        com.google.android.exoplayer2.util.a.b(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr != null) {
            if (zArr[0]) {
                a(zArr);
                return i - 3;
            } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
                a(zArr);
                return i - 2;
            } else if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
                a(zArr);
                return i - 1;
            }
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            if ((bArr[i5] & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                    if (zArr != null) {
                        a(zArr);
                    }
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        if (zArr != null) {
            boolean z2 = i3 > 2 ? false : false;
            zArr[0] = z2;
            zArr[1] = i3 <= 1 ? !(!zArr[2] || bArr[i4] != 0) : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
            if (bArr[i4] == 0) {
                z = true;
            }
            zArr[2] = z;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0144  */
    /* JADX WARN: Type inference failed for: r10v0, types: [int, boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b c(byte[] bArr, int i, int i2) {
        boolean z;
        int i3;
        int i4;
        boolean z2;
        int i5;
        ?? b2;
        float f;
        int b3;
        int i6;
        int i7;
        p pVar = new p(bArr, i, i2);
        pVar.c(8);
        int b4 = pVar.b(8);
        pVar.c(16);
        int d2 = pVar.d();
        int i8 = 1;
        if (b4 == 100 || b4 == 110 || b4 == 122 || b4 == 244 || b4 == 44 || b4 == 83 || b4 == 86 || b4 == 118 || b4 == 128 || b4 == 138) {
            i3 = pVar.d();
            boolean b5 = i3 == 3 ? pVar.b() : false;
            pVar.d();
            pVar.d();
            pVar.e();
            if (pVar.b()) {
                int i9 = i3 != 3 ? 8 : 12;
                int i10 = 0;
                while (i10 < i9) {
                    if (pVar.b()) {
                        a(pVar, i10 < 6 ? 16 : 64);
                    }
                    i10++;
                }
            }
            z = b5;
        } else {
            i3 = 1;
            z = false;
        }
        int d3 = pVar.d() + 4;
        int d4 = pVar.d();
        if (d4 == 0) {
            i5 = pVar.d() + 4;
            i4 = d2;
        } else if (d4 == 1) {
            boolean b6 = pVar.b();
            pVar.c();
            pVar.c();
            long d5 = pVar.d();
            i4 = d2;
            for (int i11 = 0; i11 < d5; i11++) {
                pVar.d();
            }
            z2 = b6;
            i5 = 0;
            pVar.d();
            pVar.e();
            int d6 = pVar.d() + 1;
            b2 = pVar.b();
            int d7 = (2 - (b2 == true ? 1 : 0)) * (pVar.d() + 1);
            if (b2 == 0) {
                pVar.e();
            }
            pVar.e();
            int i12 = d6 * 16;
            int i13 = d7 * 16;
            if (pVar.b()) {
                int d8 = pVar.d();
                int d9 = pVar.d();
                int d10 = pVar.d();
                int d11 = pVar.d();
                if (i3 == 0) {
                    i6 = 2 - b2;
                    i7 = 1;
                } else {
                    i7 = i3 == 3 ? 1 : 2;
                    if (i3 == 1) {
                        i8 = 2;
                    }
                    i6 = (2 - b2) * i8;
                }
                i12 -= (d8 + d9) * i7;
                i13 -= (d10 + d11) * i6;
            }
            int i14 = i12;
            int i15 = i13;
            float f2 = 1.0f;
            if (pVar.b() && pVar.b()) {
                b3 = pVar.b(8);
                if (b3 != 255) {
                    int b7 = pVar.b(16);
                    int b8 = pVar.b(16);
                    if (!(b7 == 0 || b8 == 0)) {
                        f2 = b7 / b8;
                    }
                    f = f2;
                } else {
                    float[] fArr = b;
                    if (b3 < fArr.length) {
                        f = fArr[b3];
                    } else {
                        Log.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + b3);
                    }
                }
                return new b(i4, i14, i15, f, z, b2, d3, d4, i5, z2);
            }
            f = 1.0f;
            return new b(i4, i14, i15, f, z, b2, d3, d4, i5, z2);
        } else {
            i4 = d2;
            i5 = 0;
        }
        z2 = false;
        pVar.d();
        pVar.e();
        int d62 = pVar.d() + 1;
        b2 = pVar.b();
        int d72 = (2 - (b2 == true ? 1 : 0)) * (pVar.d() + 1);
        if (b2 == 0) {
        }
        pVar.e();
        int i122 = d62 * 16;
        int i132 = d72 * 16;
        if (pVar.b()) {
        }
        int i142 = i122;
        int i152 = i132;
        float f22 = 1.0f;
        if (pVar.b()) {
            b3 = pVar.b(8);
            if (b3 != 255) {
            }
            return new b(i4, i142, i152, f, z, b2, d3, d4, i5, z2);
        }
        f = 1.0f;
        return new b(i4, i142, i152, f, z, b2, d3, d4, i5, z2);
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static int a(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static void a(p pVar, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((pVar.c() + i3) + 256) % 256;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }
}
