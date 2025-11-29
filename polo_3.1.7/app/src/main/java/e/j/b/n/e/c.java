package e.j.b.n.e;

import e.j.b.o.a;
import e.j.b.o.b;
import e.j.b.o.m.d;

/* compiled from: Encoder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f11034a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static int a(int i2, boolean z) {
        return ((z ? 88 : 112) + (i2 << 4)) * i2;
    }

    public static a a(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z;
        a aVar;
        int i7;
        a aVar2;
        a a2 = new d(bArr).a();
        int i8 = 11;
        int c2 = ((a2.c() * i2) / 100) + 11;
        int c3 = a2.c() + c2;
        int i9 = 32;
        int i10 = 0;
        int i11 = 1;
        if (i3 != 0) {
            z = i3 < 0;
            i5 = Math.abs(i3);
            if (z) {
                i9 = 4;
            }
            if (i5 <= i9) {
                i6 = a(i5, z);
                i4 = f11034a[i5];
                int i12 = i6 - (i6 % i4);
                aVar = a(a2, i4);
                if (aVar.c() + c2 > i12) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                } else if (z && aVar.c() > (i4 << 6)) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i3)));
            }
        } else {
            a aVar3 = null;
            int i13 = 0;
            int i14 = 0;
            while (i13 <= 32) {
                boolean z2 = i13 <= 3;
                int i15 = z2 ? i13 + 1 : i13;
                int a3 = a(i15, z2);
                if (c3 <= a3) {
                    if (aVar3 == null || i14 != f11034a[i15]) {
                        i4 = f11034a[i15];
                        aVar2 = a(a2, i4);
                    } else {
                        aVar2 = aVar3;
                        i4 = i14;
                    }
                    int i16 = a3 - (a3 % i4);
                    if ((!z2 || aVar2.c() <= (i4 << 6)) && aVar2.c() + c2 <= i16) {
                        aVar = aVar2;
                        z = z2;
                        i5 = i15;
                        i6 = a3;
                    } else {
                        i14 = i4;
                        aVar3 = aVar2;
                    }
                }
                i13++;
                i10 = 0;
                i11 = 1;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        a b2 = b(aVar, i6, i4);
        int c4 = aVar.c() / i4;
        a a4 = a(z, i5, c4);
        if (!z) {
            i8 = 14;
        }
        int i17 = i8 + (i5 << 2);
        int[] iArr = new int[i17];
        int i18 = 2;
        if (z) {
            for (int i19 = 0; i19 < iArr.length; i19++) {
                iArr[i19] = i19;
            }
            i7 = i17;
        } else {
            int i20 = i17 / 2;
            i7 = i17 + 1 + (((i20 - 1) / 15) * 2);
            int i21 = i7 / 2;
            for (int i22 = 0; i22 < i20; i22++) {
                int i23 = (i22 / 15) + i22;
                iArr[(i20 - i22) - i11] = (i21 - i23) - 1;
                iArr[i20 + i22] = i23 + i21 + i11;
            }
        }
        b bVar = new b(i7);
        int i24 = 0;
        int i25 = 0;
        while (i24 < i5) {
            int i26 = ((i5 - i24) << i18) + (z ? 9 : 12);
            int i27 = 0;
            while (i27 < i26) {
                int i28 = i27 << 1;
                while (i10 < i18) {
                    if (b2.b(i25 + i28 + i10)) {
                        int i29 = i24 << 1;
                        bVar.c(iArr[i29 + i10], iArr[i29 + i27]);
                    }
                    if (b2.b((i26 << 1) + i25 + i28 + i10)) {
                        int i30 = i24 << 1;
                        bVar.c(iArr[i30 + i27], iArr[((i17 - 1) - i30) - i10]);
                    }
                    if (b2.b((i26 << 2) + i25 + i28 + i10)) {
                        int i31 = (i17 - 1) - (i24 << 1);
                        bVar.c(iArr[i31 - i10], iArr[i31 - i27]);
                    }
                    if (b2.b((i26 * 6) + i25 + i28 + i10)) {
                        int i32 = i24 << 1;
                        bVar.c(iArr[((i17 - 1) - i32) - i27], iArr[i32 + i10]);
                    }
                    i10++;
                    i18 = 2;
                }
                i27++;
                i10 = 0;
                i18 = 2;
            }
            i25 += i26 << 3;
            i24++;
            i10 = 0;
            i18 = 2;
        }
        a(bVar, z, i7, a4);
        if (z) {
            a(bVar, i7 / 2, 5);
        } else {
            int i33 = i7 / 2;
            a(bVar, i33, 7);
            int i34 = 0;
            int i35 = 0;
            while (i34 < (i17 / 2) - 1) {
                for (int i36 = i33 & 1; i36 < i7; i36 += 2) {
                    int i37 = i33 - i35;
                    bVar.c(i37, i36);
                    int i38 = i33 + i35;
                    bVar.c(i38, i36);
                    bVar.c(i36, i37);
                    bVar.c(i36, i38);
                }
                i34 += 15;
                i35 += 16;
            }
        }
        a aVar4 = new a();
        aVar4.a(z);
        aVar4.c(i7);
        aVar4.b(i5);
        aVar4.a(c4);
        aVar4.a(bVar);
        return aVar4;
    }

    public static a b(a aVar, int i2, int i3) {
        d dVar = new d(a(i3));
        int i4 = i2 / i3;
        int[] a2 = a(aVar, i3, i4);
        dVar.a(a2, i4 - (aVar.c() / i3));
        a aVar2 = new a();
        aVar2.a(0, i2 % i3);
        for (int i5 : a2) {
            aVar2.a(i5, i3);
        }
        return aVar2;
    }

    public static void a(b bVar, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4 += 2) {
            int i5 = i2 - i4;
            int i6 = i5;
            while (true) {
                int i7 = i2 + i4;
                if (i6 <= i7) {
                    bVar.c(i6, i5);
                    bVar.c(i6, i7);
                    bVar.c(i5, i6);
                    bVar.c(i7, i6);
                    i6++;
                }
            }
        }
        int i8 = i2 - i3;
        bVar.c(i8, i8);
        int i9 = i8 + 1;
        bVar.c(i9, i8);
        bVar.c(i8, i9);
        int i10 = i2 + i3;
        bVar.c(i10, i8);
        bVar.c(i10, i9);
        bVar.c(i10, i10 - 1);
    }

    public static a a(boolean z, int i2, int i3) {
        a aVar = new a();
        if (z) {
            aVar.a(i2 - 1, 2);
            aVar.a(i3 - 1, 6);
            return b(aVar, 28, 4);
        }
        aVar.a(i2 - 1, 5);
        aVar.a(i3 - 1, 11);
        return b(aVar, 40, 4);
    }

    public static void a(b bVar, boolean z, int i2, a aVar) {
        int i3 = i2 / 2;
        int i4 = 0;
        if (z) {
            while (i4 < 7) {
                int i5 = (i3 - 3) + i4;
                if (aVar.b(i4)) {
                    bVar.c(i5, i3 - 5);
                }
                if (aVar.b(i4 + 7)) {
                    bVar.c(i3 + 5, i5);
                }
                if (aVar.b(20 - i4)) {
                    bVar.c(i5, i3 + 5);
                }
                if (aVar.b(27 - i4)) {
                    bVar.c(i3 - 5, i5);
                }
                i4++;
            }
            return;
        }
        while (i4 < 10) {
            int i6 = (i3 - 5) + i4 + (i4 / 5);
            if (aVar.b(i4)) {
                bVar.c(i6, i3 - 7);
            }
            if (aVar.b(i4 + 10)) {
                bVar.c(i3 + 7, i6);
            }
            if (aVar.b(29 - i4)) {
                bVar.c(i6, i3 + 7);
            }
            if (aVar.b(39 - i4)) {
                bVar.c(i3 - 7, i6);
            }
            i4++;
        }
    }

    public static int[] a(a aVar, int i2, int i3) {
        int[] iArr = new int[i3];
        int c2 = aVar.c() / i2;
        for (int i4 = 0; i4 < c2; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 |= aVar.b((i4 * i2) + i6) ? 1 << ((i2 - i6) - 1) : 0;
            }
            iArr[i4] = i5;
        }
        return iArr;
    }

    public static e.j.b.o.m.a a(int i2) {
        if (i2 == 4) {
            return e.j.b.o.m.a.k;
        }
        if (i2 == 6) {
            return e.j.b.o.m.a.j;
        }
        if (i2 == 8) {
            return e.j.b.o.m.a.n;
        }
        if (i2 == 10) {
            return e.j.b.o.m.a.f11092i;
        }
        if (i2 == 12) {
            return e.j.b.o.m.a.f11091h;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i2)));
    }

    public static a a(a aVar, int i2) {
        a aVar2 = new a();
        int c2 = aVar.c();
        int i3 = (1 << i2) - 2;
        int i4 = 0;
        while (i4 < c2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = i4 + i6;
                if (i7 >= c2 || aVar.b(i7)) {
                    i5 |= 1 << ((i2 - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                aVar2.a(i8, i2);
            } else if (i8 == 0) {
                aVar2.a(i5 | 1, i2);
            } else {
                aVar2.a(i5, i2);
                i4 += i2;
            }
            i4--;
            i4 += i2;
        }
        return aVar2;
    }
}
