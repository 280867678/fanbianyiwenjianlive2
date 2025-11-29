package com.google.zxing.aztec.p222b;

import com.google.zxing.common.C7057a;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.reedsolomon.C7071a;
import com.google.zxing.common.reedsolomon.C7074d;

/* renamed from: com.google.zxing.aztec.b.c */
/* loaded from: classes4.dex */
public final class C7011c {

    /* renamed from: a */
    public static final int f23054a = 33;

    /* renamed from: b */
    public static final int f23055b = 0;

    /* renamed from: c */
    private static final int f23056c = 32;

    /* renamed from: d */
    private static final int f23057d = 4;

    /* renamed from: e */
    private static final int[] f23058e = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* renamed from: a */
    private static int m47047a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    private C7011c() {
    }

    /* renamed from: a */
    public static C7009a m47041a(byte[] bArr) {
        return m47040a(bArr, 33, 0);
    }

    /* renamed from: a */
    public static C7009a m47040a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        C7057a aVar;
        int i6;
        C7057a aVar2;
        C7057a a = new C7012d(bArr).m47038a();
        int i7 = 11;
        int a2 = ((a.m46826a() * i) / 100) + 11;
        int a3 = a.m46826a() + a2;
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
                i5 = m47047a(i4, z);
                i3 = f23058e[i4];
                int i11 = i5 - (i5 % i3);
                aVar = m47046a(a, i3);
                if (aVar.m46826a() + a2 > i11) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                } else if (z && aVar.m46826a() > (i3 << 6)) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
            }
        } else {
            C7057a aVar3 = null;
            int i12 = 0;
            int i13 = 0;
            while (i12 <= 32) {
                boolean z2 = i12 <= 3;
                int i14 = z2 ? i12 + 1 : i12;
                int a4 = m47047a(i14, z2);
                if (a3 <= a4) {
                    if (aVar3 == null || i13 != f23058e[i14]) {
                        i3 = f23058e[i14];
                        aVar2 = m47046a(a, i3);
                    } else {
                        i3 = i13;
                        aVar2 = aVar3;
                    }
                    int i15 = a4 - (a4 % i3);
                    if ((!z2 || aVar2.m46826a() <= (i3 << 6)) && aVar2.m46826a() + a2 <= i15) {
                        aVar = aVar2;
                        z = z2;
                        i4 = i14;
                        i5 = a4;
                    } else {
                        aVar3 = aVar2;
                        i13 = i3;
                    }
                }
                i12++;
                i9 = 0;
                i10 = 1;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        C7057a a5 = m47045a(aVar, i5, i3);
        int a6 = aVar.m46826a() / i3;
        C7057a a7 = m47042a(z, i4, a6);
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
        C7061b bVar = new C7061b(i6);
        int i23 = 0;
        int i24 = 0;
        while (i23 < i4) {
            int i25 = ((i4 - i23) << i17) + (z ? 9 : 12);
            int i26 = 0;
            while (i26 < i25) {
                int i27 = i26 << 1;
                while (i9 < i17) {
                    if (a5.m46825a(i24 + i27 + i9)) {
                        int i28 = i23 << 1;
                        bVar.m46785b(iArr[i28 + i9], iArr[i28 + i26]);
                    }
                    if (a5.m46825a((i25 << 1) + i24 + i27 + i9)) {
                        int i29 = i23 << 1;
                        bVar.m46785b(iArr[i29 + i26], iArr[((i16 - 1) - i29) - i9]);
                    }
                    if (a5.m46825a((i25 << 2) + i24 + i27 + i9)) {
                        int i30 = (i16 - 1) - (i23 << 1);
                        bVar.m46785b(iArr[i30 - i9], iArr[i30 - i26]);
                    }
                    if (a5.m46825a((i25 * 6) + i24 + i27 + i9)) {
                        int i31 = i23 << 1;
                        bVar.m46785b(iArr[((i16 - 1) - i31) - i26], iArr[i31 + i9]);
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
        m47043a(bVar, z, i6, a7);
        if (z) {
            m47044a(bVar, i6 / 2, 5);
        } else {
            int i32 = i6 / 2;
            m47044a(bVar, i32, 7);
            int i33 = 0;
            int i34 = 0;
            while (i33 < (i16 / 2) - 1) {
                for (int i35 = i32 & 1; i35 < i6; i35 += 2) {
                    int i36 = i32 - i34;
                    bVar.m46785b(i36, i35);
                    int i37 = i32 + i34;
                    bVar.m46785b(i37, i35);
                    bVar.m46785b(i35, i36);
                    bVar.m46785b(i35, i37);
                }
                i33 += 15;
                i34 += 16;
            }
        }
        C7009a aVar4 = new C7009a();
        aVar4.m47055a(z);
        aVar4.m47057a(i6);
        aVar4.m47053b(i4);
        aVar4.m47051c(a6);
        aVar4.m47056a(bVar);
        return aVar4;
    }

    /* renamed from: a */
    private static void m47044a(C7061b bVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bVar.m46785b(i5, i4);
                    bVar.m46785b(i5, i6);
                    bVar.m46785b(i4, i5);
                    bVar.m46785b(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bVar.m46785b(i7, i7);
        int i8 = i7 + 1;
        bVar.m46785b(i8, i7);
        bVar.m46785b(i7, i8);
        int i9 = i + i2;
        bVar.m46785b(i9, i7);
        bVar.m46785b(i9, i8);
        bVar.m46785b(i9, i9 - 1);
    }

    /* renamed from: a */
    static C7057a m47042a(boolean z, int i, int i2) {
        C7057a aVar = new C7057a();
        if (z) {
            aVar.m46813c(i - 1, 2);
            aVar.m46813c(i2 - 1, 6);
            return m47045a(aVar, 28, 4);
        }
        aVar.m46813c(i - 1, 5);
        aVar.m46813c(i2 - 1, 11);
        return m47045a(aVar, 40, 4);
    }

    /* renamed from: a */
    private static void m47043a(C7061b bVar, boolean z, int i, C7057a aVar) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (aVar.m46825a(i3)) {
                    bVar.m46785b(i4, i2 - 5);
                }
                if (aVar.m46825a(i3 + 7)) {
                    bVar.m46785b(i2 + 5, i4);
                }
                if (aVar.m46825a(20 - i3)) {
                    bVar.m46785b(i4, i2 + 5);
                }
                if (aVar.m46825a(27 - i3)) {
                    bVar.m46785b(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (aVar.m46825a(i3)) {
                bVar.m46785b(i5, i2 - 7);
            }
            if (aVar.m46825a(i3 + 10)) {
                bVar.m46785b(i2 + 7, i5);
            }
            if (aVar.m46825a(29 - i3)) {
                bVar.m46785b(i5, i2 + 7);
            }
            if (aVar.m46825a(39 - i3)) {
                bVar.m46785b(i2 - 7, i5);
            }
            i3++;
        }
    }

    /* renamed from: a */
    private static C7057a m47045a(C7057a aVar, int i, int i2) {
        C7074d dVar = new C7074d(m47048a(i2));
        int i3 = i / i2;
        int[] b = m47039b(aVar, i2, i3);
        dVar.m46704a(b, i3 - (aVar.m46826a() / i2));
        C7057a aVar2 = new C7057a();
        aVar2.m46813c(0, i % i2);
        for (int i4 : b) {
            aVar2.m46813c(i4, i2);
        }
        return aVar2;
    }

    /* renamed from: b */
    private static int[] m47039b(C7057a aVar, int i, int i2) {
        int[] iArr = new int[i2];
        int a = aVar.m46826a() / i;
        for (int i3 = 0; i3 < a; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= aVar.m46825a((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    /* renamed from: a */
    private static C7071a m47048a(int i) {
        if (i == 4) {
            return C7071a.f23272d;
        }
        if (i == 6) {
            return C7071a.f23271c;
        }
        if (i == 8) {
            return C7071a.f23275g;
        }
        if (i == 10) {
            return C7071a.f23270b;
        }
        if (i == 12) {
            return C7071a.f23269a;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i)));
    }

    /* renamed from: a */
    static C7057a m47046a(C7057a aVar, int i) {
        C7057a aVar2 = new C7057a();
        int a = aVar.m46826a();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < a) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= a || aVar.m46825a(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                aVar2.m46813c(i7, i);
            } else if (i7 == 0) {
                aVar2.m46813c(i4 | 1, i);
            } else {
                aVar2.m46813c(i4, i);
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return aVar2;
    }
}
