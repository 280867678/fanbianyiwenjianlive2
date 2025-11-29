package com.google.zxing.p243a.p246c;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;

/* compiled from: Encoder.java */
/* renamed from: com.google.zxing.a.c.c */
/* loaded from: classes2.dex */
public final class C4622c {

    /* renamed from: a */
    public static final int f25697a = 33;

    /* renamed from: b */
    public static final int f25698b = 0;

    /* renamed from: c */
    private static final int f25699c = 32;

    /* renamed from: d */
    private static final int f25700d = 4;

    /* renamed from: e */
    private static final int[] f25701e = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* renamed from: a */
    private static int m15953a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    private C4622c() {
    }

    /* renamed from: a */
    public static AztecCode m15947a(byte[] bArr) {
        return m15946a(bArr, 33, 0);
    }

    /* renamed from: a */
    public static AztecCode m15946a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        BitArray aVar;
        int i6;
        BitArray aVar2;
        BitArray a = new HighLevelEncoder(bArr).m15944a();
        int i7 = 11;
        int a2 = ((a.m15722a() * i) / 100) + 11;
        int a3 = a.m15722a() + a2;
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
                i5 = m15953a(i4, z);
                i3 = f25701e[i4];
                int i11 = i5 - (i5 % i3);
                aVar = m15952a(a, i3);
                if (aVar.m15722a() + a2 > i11) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                } else if (z && aVar.m15722a() > (i3 << 6)) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
            }
        } else {
            BitArray aVar3 = null;
            int i12 = 0;
            int i13 = 0;
            while (i12 <= 32) {
                boolean z2 = i12 <= 3;
                int i14 = z2 ? i12 + 1 : i12;
                int a4 = m15953a(i14, z2);
                if (a3 <= a4) {
                    if (aVar3 == null || i13 != f25701e[i14]) {
                        i3 = f25701e[i14];
                        aVar2 = m15952a(a, i3);
                    } else {
                        aVar2 = aVar3;
                        i3 = i13;
                    }
                    int i15 = a4 - (a4 % i3);
                    if ((!z2 || aVar2.m15722a() <= (i3 << 6)) && aVar2.m15722a() + a2 <= i15) {
                        aVar = aVar2;
                        z = z2;
                        i4 = i14;
                        i5 = a4;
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
        BitArray a5 = m15951a(aVar, i5, i3);
        int a6 = aVar.m15722a() / i3;
        BitArray a7 = m15948a(z, i4, a6);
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
        BitMatrix bVar = new BitMatrix(i6);
        int i23 = 0;
        int i24 = 0;
        while (i23 < i4) {
            int i25 = ((i4 - i23) << i17) + (z ? 9 : 12);
            int i26 = 0;
            while (i26 < i25) {
                int i27 = i26 << 1;
                while (i9 < i17) {
                    if (a5.m15721a(i24 + i27 + i9)) {
                        int i28 = i23 << 1;
                        bVar.m15681b(iArr[i28 + i9], iArr[i28 + i26]);
                    }
                    if (a5.m15721a((i25 << 1) + i24 + i27 + i9)) {
                        int i29 = i23 << 1;
                        bVar.m15681b(iArr[i29 + i26], iArr[((i16 - 1) - i29) - i9]);
                    }
                    if (a5.m15721a((i25 << 2) + i24 + i27 + i9)) {
                        int i30 = (i16 - 1) - (i23 << 1);
                        bVar.m15681b(iArr[i30 - i9], iArr[i30 - i26]);
                    }
                    if (a5.m15721a((i25 * 6) + i24 + i27 + i9)) {
                        int i31 = i23 << 1;
                        bVar.m15681b(iArr[((i16 - 1) - i31) - i26], iArr[i31 + i9]);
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
        m15949a(bVar, z, i6, a7);
        if (z) {
            m15950a(bVar, i6 / 2, 5);
        } else {
            int i32 = i6 / 2;
            m15950a(bVar, i32, 7);
            int i33 = 0;
            int i34 = 0;
            while (i33 < (i16 / 2) - 1) {
                for (int i35 = i32 & 1; i35 < i6; i35 += 2) {
                    int i36 = i32 - i34;
                    bVar.m15681b(i36, i35);
                    int i37 = i32 + i34;
                    bVar.m15681b(i37, i35);
                    bVar.m15681b(i35, i36);
                    bVar.m15681b(i35, i37);
                }
                i33 += 15;
                i34 += 16;
            }
        }
        AztecCode aVar4 = new AztecCode();
        aVar4.m15961a(z);
        aVar4.m15963a(i6);
        aVar4.m15959b(i4);
        aVar4.m15957c(a6);
        aVar4.m15962a(bVar);
        return aVar4;
    }

    /* renamed from: a */
    private static void m15950a(BitMatrix bVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bVar.m15681b(i5, i4);
                    bVar.m15681b(i5, i6);
                    bVar.m15681b(i4, i5);
                    bVar.m15681b(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bVar.m15681b(i7, i7);
        int i8 = i7 + 1;
        bVar.m15681b(i8, i7);
        bVar.m15681b(i7, i8);
        int i9 = i + i2;
        bVar.m15681b(i9, i7);
        bVar.m15681b(i9, i8);
        bVar.m15681b(i9, i9 - 1);
    }

    /* renamed from: a */
    static BitArray m15948a(boolean z, int i, int i2) {
        BitArray aVar = new BitArray();
        if (z) {
            aVar.m15709c(i - 1, 2);
            aVar.m15709c(i2 - 1, 6);
            return m15951a(aVar, 28, 4);
        }
        aVar.m15709c(i - 1, 5);
        aVar.m15709c(i2 - 1, 11);
        return m15951a(aVar, 40, 4);
    }

    /* renamed from: a */
    private static void m15949a(BitMatrix bVar, boolean z, int i, BitArray aVar) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (aVar.m15721a(i3)) {
                    bVar.m15681b(i4, i2 - 5);
                }
                if (aVar.m15721a(i3 + 7)) {
                    bVar.m15681b(i2 + 5, i4);
                }
                if (aVar.m15721a(20 - i3)) {
                    bVar.m15681b(i4, i2 + 5);
                }
                if (aVar.m15721a(27 - i3)) {
                    bVar.m15681b(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (aVar.m15721a(i3)) {
                bVar.m15681b(i5, i2 - 7);
            }
            if (aVar.m15721a(i3 + 10)) {
                bVar.m15681b(i2 + 7, i5);
            }
            if (aVar.m15721a(29 - i3)) {
                bVar.m15681b(i5, i2 + 7);
            }
            if (aVar.m15721a(39 - i3)) {
                bVar.m15681b(i2 - 7, i5);
            }
            i3++;
        }
    }

    /* renamed from: a */
    private static BitArray m15951a(BitArray aVar, int i, int i2) {
        ReedSolomonEncoder dVar = new ReedSolomonEncoder(m15954a(i2));
        int i3 = i / i2;
        int[] b = m15945b(aVar, i2, i3);
        dVar.m15600a(b, i3 - (aVar.m15722a() / i2));
        BitArray aVar2 = new BitArray();
        aVar2.m15709c(0, i % i2);
        for (int i4 : b) {
            aVar2.m15709c(i4, i2);
        }
        return aVar2;
    }

    /* renamed from: b */
    private static int[] m15945b(BitArray aVar, int i, int i2) {
        int[] iArr = new int[i2];
        int a = aVar.m15722a() / i;
        for (int i3 = 0; i3 < a; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= aVar.m15721a((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    /* renamed from: a */
    private static GenericGF m15954a(int i) {
        if (i == 4) {
            return GenericGF.f25944d;
        }
        if (i == 6) {
            return GenericGF.f25943c;
        }
        if (i == 8) {
            return GenericGF.f25947g;
        }
        if (i == 10) {
            return GenericGF.f25942b;
        }
        if (i == 12) {
            return GenericGF.f25941a;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i)));
    }

    /* renamed from: a */
    static BitArray m15952a(BitArray aVar, int i) {
        BitArray aVar2 = new BitArray();
        int a = aVar.m15722a();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < a) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= a || aVar.m15721a(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                aVar2.m15709c(i7, i);
                i3--;
            } else if (i7 == 0) {
                aVar2.m15709c(i4 | 1, i);
                i3--;
            } else {
                aVar2.m15709c(i4, i);
            }
            i3 += i;
        }
        return aVar2;
    }
}
