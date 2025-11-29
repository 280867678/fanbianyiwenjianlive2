package com.google.zxing.o.f;

import com.google.zxing.common.a;
import com.google.zxing.common.b;
import com.google.zxing.common.reedsolomon.d;

/* compiled from: Encoder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7441a = 33;

    /* renamed from: b  reason: collision with root package name */
    public static final int f7442b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7443c = 32;

    /* renamed from: d  reason: collision with root package name */
    private static final int f7444d = 4;
    private static final int[] e = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private c() {
    }

    private static int a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    public static a a(byte[] bArr) {
        return a(bArr, 33, 0);
    }

    private static a b(a aVar, int i, int i2) {
        d dVar = new d(a(i2));
        int i3 = i / i2;
        int[] a2 = a(aVar, i2, i3);
        dVar.a(a2, i3 - (aVar.e() / i2));
        a aVar2 = new a();
        aVar2.a(0, i % i2);
        for (int i4 : a2) {
            aVar2.a(i4, i2);
        }
        return aVar2;
    }

    public static a a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        a aVar;
        int i6;
        a aVar2;
        a a2 = new d(bArr).a();
        int i7 = 11;
        int e2 = ((a2.e() * i) / 100) + 11;
        int e3 = a2.e() + e2;
        int i8 = 32;
        int i9 = 0;
        int i10 = 1;
        if (i2 != 0) {
            z = i2 < 0;
            i4 = Math.abs(i2);
            if (z) {
                i8 = 4;
            }
            if (i4 <= i8) {
                i5 = a(i4, z);
                i3 = e[i4];
                int i11 = i5 - (i5 % i3);
                aVar = a(a2, i3);
                if (aVar.e() + e2 > i11) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                } else if (z && aVar.e() > (i3 << 6)) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
            }
        } else {
            a aVar3 = null;
            int i12 = 0;
            int i13 = 0;
            while (i12 <= 32) {
                boolean z2 = i12 <= 3;
                int i14 = z2 ? i12 + 1 : i12;
                int a3 = a(i14, z2);
                if (e3 <= a3) {
                    if (aVar3 == null || i13 != e[i14]) {
                        i3 = e[i14];
                        aVar2 = a(a2, i3);
                    } else {
                        aVar2 = aVar3;
                        i3 = i13;
                    }
                    int i15 = a3 - (a3 % i3);
                    if ((!z2 || aVar2.e() <= (i3 << 6)) && aVar2.e() + e2 <= i15) {
                        aVar = aVar2;
                        z = z2;
                        i4 = i14;
                        i5 = a3;
                    } else {
                        i13 = i3;
                        aVar3 = aVar2;
                    }
                }
                i12++;
                i9 = 0;
                i10 = 1;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        a b2 = b(aVar, i5, i3);
        int e4 = aVar.e() / i3;
        a a4 = a(z, i4, e4);
        if (!z) {
            i7 = 14;
        }
        int i16 = i7 + (i4 << 2);
        int[] iArr = new int[i16];
        int i17 = 2;
        if (z) {
            for (int i18 = 0; i18 < iArr.length; i18++) {
                iArr[i18] = i18;
            }
            i6 = i16;
        } else {
            int i19 = i16 / 2;
            i6 = i16 + 1 + (((i19 - 1) / 15) * 2);
            int i20 = i6 / 2;
            for (int i21 = 0; i21 < i19; i21++) {
                int i22 = (i21 / 15) + i21;
                iArr[(i19 - i21) - i10] = (i20 - i22) - 1;
                iArr[i19 + i21] = i22 + i20 + i10;
            }
        }
        b bVar = new b(i6);
        int i23 = 0;
        int i24 = 0;
        while (i23 < i4) {
            int i25 = ((i4 - i23) << i17) + (z ? 9 : 12);
            int i26 = 0;
            while (i26 < i25) {
                int i27 = i26 << 1;
                while (i9 < i17) {
                    if (b2.b(i24 + i27 + i9)) {
                        int i28 = i23 << 1;
                        bVar.c(iArr[i28 + i9], iArr[i28 + i26]);
                    }
                    if (b2.b((i25 << 1) + i24 + i27 + i9)) {
                        int i29 = i23 << 1;
                        bVar.c(iArr[i29 + i26], iArr[((i16 - 1) - i29) - i9]);
                    }
                    if (b2.b((i25 << 2) + i24 + i27 + i9)) {
                        int i30 = (i16 - 1) - (i23 << 1);
                        bVar.c(iArr[i30 - i9], iArr[i30 - i26]);
                    }
                    if (b2.b((i25 * 6) + i24 + i27 + i9)) {
                        int i31 = i23 << 1;
                        bVar.c(iArr[((i16 - 1) - i31) - i26], iArr[i31 + i9]);
                    }
                    i9++;
                    i17 = 2;
                }
                i26++;
                i9 = 0;
                i17 = 2;
            }
            i24 += i25 << 3;
            i23++;
            i9 = 0;
            i17 = 2;
        }
        a(bVar, z, i6, a4);
        if (z) {
            a(bVar, i6 / 2, 5);
        } else {
            int i32 = i6 / 2;
            a(bVar, i32, 7);
            int i33 = 0;
            int i34 = 0;
            while (i33 < (i16 / 2) - 1) {
                for (int i35 = i32 & 1; i35 < i6; i35 += 2) {
                    int i36 = i32 - i34;
                    bVar.c(i36, i35);
                    int i37 = i32 + i34;
                    bVar.c(i37, i35);
                    bVar.c(i35, i36);
                    bVar.c(i35, i37);
                }
                i33 += 15;
                i34 += 16;
            }
        }
        a aVar4 = new a();
        aVar4.a(z);
        aVar4.c(i6);
        aVar4.b(i4);
        aVar4.a(e4);
        aVar4.a(bVar);
        return aVar4;
    }

    private static void a(b bVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bVar.c(i5, i4);
                    bVar.c(i5, i6);
                    bVar.c(i4, i5);
                    bVar.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bVar.c(i7, i7);
        int i8 = i7 + 1;
        bVar.c(i8, i7);
        bVar.c(i7, i8);
        int i9 = i + i2;
        bVar.c(i9, i7);
        bVar.c(i9, i8);
        bVar.c(i9, i9 - 1);
    }

    static a a(boolean z, int i, int i2) {
        a aVar = new a();
        if (z) {
            aVar.a(i - 1, 2);
            aVar.a(i2 - 1, 6);
            return b(aVar, 28, 4);
        }
        aVar.a(i - 1, 5);
        aVar.a(i2 - 1, 11);
        return b(aVar, 40, 4);
    }

    private static void a(b bVar, boolean z, int i, a aVar) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (aVar.b(i3)) {
                    bVar.c(i4, i2 - 5);
                }
                if (aVar.b(i3 + 7)) {
                    bVar.c(i2 + 5, i4);
                }
                if (aVar.b(20 - i3)) {
                    bVar.c(i4, i2 + 5);
                }
                if (aVar.b(27 - i3)) {
                    bVar.c(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (aVar.b(i3)) {
                bVar.c(i5, i2 - 7);
            }
            if (aVar.b(i3 + 10)) {
                bVar.c(i2 + 7, i5);
            }
            if (aVar.b(29 - i3)) {
                bVar.c(i5, i2 + 7);
            }
            if (aVar.b(39 - i3)) {
                bVar.c(i2 - 7, i5);
            }
            i3++;
        }
    }

    private static int[] a(a aVar, int i, int i2) {
        int[] iArr = new int[i2];
        int e2 = aVar.e() / i;
        for (int i3 = 0; i3 < e2; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= aVar.b((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    private static com.google.zxing.common.reedsolomon.a a(int i) {
        if (i == 4) {
            return com.google.zxing.common.reedsolomon.a.k;
        }
        if (i == 6) {
            return com.google.zxing.common.reedsolomon.a.j;
        }
        if (i == 8) {
            return com.google.zxing.common.reedsolomon.a.n;
        }
        if (i == 10) {
            return com.google.zxing.common.reedsolomon.a.i;
        }
        if (i == 12) {
            return com.google.zxing.common.reedsolomon.a.h;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i)));
    }

    static a a(a aVar, int i) {
        a aVar2 = new a();
        int e2 = aVar.e();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < e2) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= e2 || aVar.b(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                aVar2.a(i7, i);
            } else if (i7 == 0) {
                aVar2.a(i4 | 1, i);
            } else {
                aVar2.a(i4, i);
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return aVar2;
    }
}
