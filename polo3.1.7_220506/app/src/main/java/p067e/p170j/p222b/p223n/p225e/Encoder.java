package p067e.p170j.p222b.p223n.p225e;

import p067e.p170j.p222b.p226o.BitArray;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.p228m.GenericGF;
import p067e.p170j.p222b.p226o.p228m.ReedSolomonEncoder;

/* renamed from: e.j.b.n.e.c */
/* loaded from: classes.dex */
public final class Encoder {

    /* renamed from: a */
    public static final int[] f16656a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* renamed from: a */
    public static int m5869a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: a */
    public static AztecCode m5863a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        BitArray aVar;
        int i6;
        BitArray aVar2;
        BitArray a = new HighLevelEncoder(bArr).m5861a();
        int i7 = 11;
        int c = ((a.m5830c() * i) / 100) + 11;
        int c2 = a.m5830c() + c;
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
                i5 = m5869a(i4, z);
                i3 = f16656a[i4];
                int i11 = i5 - (i5 % i3);
                aVar = m5868a(a, i3);
                if (aVar.m5830c() + c > i11) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                } else if (z && aVar.m5830c() > (i3 << 6)) {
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
                int a2 = m5869a(i14, z2);
                if (c2 <= a2) {
                    if (aVar3 == null || i13 != f16656a[i14]) {
                        i3 = f16656a[i14];
                        aVar2 = m5868a(a, i3);
                    } else {
                        aVar2 = aVar3;
                        i3 = i13;
                    }
                    int i15 = a2 - (a2 % i3);
                    if ((!z2 || aVar2.m5830c() <= (i3 << 6)) && aVar2.m5830c() + c <= i15) {
                        aVar = aVar2;
                        z = z2;
                        i4 = i14;
                        i5 = a2;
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
        BitArray b = m5862b(aVar, i5, i3);
        int c3 = aVar.m5830c() / i3;
        BitArray a3 = m5864a(z, i4, c3);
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
                    if (b.m5833b(i24 + i27 + i9)) {
                        int i28 = i23 << 1;
                        bVar.m5813c(iArr[i28 + i9], iArr[i28 + i26]);
                    }
                    if (b.m5833b((i25 << 1) + i24 + i27 + i9)) {
                        int i29 = i23 << 1;
                        bVar.m5813c(iArr[i29 + i26], iArr[((i16 - 1) - i29) - i9]);
                    }
                    if (b.m5833b((i25 << 2) + i24 + i27 + i9)) {
                        int i30 = (i16 - 1) - (i23 << 1);
                        bVar.m5813c(iArr[i30 - i9], iArr[i30 - i26]);
                    }
                    if (b.m5833b((i25 * 6) + i24 + i27 + i9)) {
                        int i31 = i23 << 1;
                        bVar.m5813c(iArr[((i16 - 1) - i31) - i26], iArr[i31 + i9]);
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
        m5865a(bVar, z, i6, a3);
        if (z) {
            m5866a(bVar, i6 / 2, 5);
        } else {
            int i32 = i6 / 2;
            m5866a(bVar, i32, 7);
            int i33 = 0;
            int i34 = 0;
            while (i33 < (i16 / 2) - 1) {
                for (int i35 = i32 & 1; i35 < i6; i35 += 2) {
                    int i36 = i32 - i34;
                    bVar.m5813c(i36, i35);
                    int i37 = i32 + i34;
                    bVar.m5813c(i37, i35);
                    bVar.m5813c(i35, i36);
                    bVar.m5813c(i35, i37);
                }
                i33 += 15;
                i34 += 16;
            }
        }
        AztecCode aVar4 = new AztecCode();
        aVar4.m5873a(z);
        aVar4.m5871c(i6);
        aVar4.m5872b(i4);
        aVar4.m5875a(c3);
        aVar4.m5874a(bVar);
        return aVar4;
    }

    /* renamed from: b */
    public static BitArray m5862b(BitArray aVar, int i, int i2) {
        ReedSolomonEncoder dVar = new ReedSolomonEncoder(m5870a(i2));
        int i3 = i / i2;
        int[] a = m5867a(aVar, i2, i3);
        dVar.m5737a(a, i3 - (aVar.m5830c() / i2));
        BitArray aVar2 = new BitArray();
        aVar2.m5839a(0, i % i2);
        for (int i4 : a) {
            aVar2.m5839a(i4, i2);
        }
        return aVar2;
    }

    /* renamed from: a */
    public static void m5866a(BitMatrix bVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bVar.m5813c(i5, i4);
                    bVar.m5813c(i5, i6);
                    bVar.m5813c(i4, i5);
                    bVar.m5813c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bVar.m5813c(i7, i7);
        int i8 = i7 + 1;
        bVar.m5813c(i8, i7);
        bVar.m5813c(i7, i8);
        int i9 = i + i2;
        bVar.m5813c(i9, i7);
        bVar.m5813c(i9, i8);
        bVar.m5813c(i9, i9 - 1);
    }

    /* renamed from: a */
    public static BitArray m5864a(boolean z, int i, int i2) {
        BitArray aVar = new BitArray();
        if (z) {
            aVar.m5839a(i - 1, 2);
            aVar.m5839a(i2 - 1, 6);
            return m5862b(aVar, 28, 4);
        }
        aVar.m5839a(i - 1, 5);
        aVar.m5839a(i2 - 1, 11);
        return m5862b(aVar, 40, 4);
    }

    /* renamed from: a */
    public static void m5865a(BitMatrix bVar, boolean z, int i, BitArray aVar) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (aVar.m5833b(i3)) {
                    bVar.m5813c(i4, i2 - 5);
                }
                if (aVar.m5833b(i3 + 7)) {
                    bVar.m5813c(i2 + 5, i4);
                }
                if (aVar.m5833b(20 - i3)) {
                    bVar.m5813c(i4, i2 + 5);
                }
                if (aVar.m5833b(27 - i3)) {
                    bVar.m5813c(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (aVar.m5833b(i3)) {
                bVar.m5813c(i5, i2 - 7);
            }
            if (aVar.m5833b(i3 + 10)) {
                bVar.m5813c(i2 + 7, i5);
            }
            if (aVar.m5833b(29 - i3)) {
                bVar.m5813c(i5, i2 + 7);
            }
            if (aVar.m5833b(39 - i3)) {
                bVar.m5813c(i2 - 7, i5);
            }
            i3++;
        }
    }

    /* renamed from: a */
    public static int[] m5867a(BitArray aVar, int i, int i2) {
        int[] iArr = new int[i2];
        int c = aVar.m5830c() / i;
        for (int i3 = 0; i3 < c; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= aVar.m5833b((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    /* renamed from: a */
    public static GenericGF m5870a(int i) {
        if (i == 4) {
            return GenericGF.f16716k;
        }
        if (i == 6) {
            return GenericGF.f16715j;
        }
        if (i == 8) {
            return GenericGF.f16719n;
        }
        if (i == 10) {
            return GenericGF.f16714i;
        }
        if (i == 12) {
            return GenericGF.f16713h;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i)));
    }

    /* renamed from: a */
    public static BitArray m5868a(BitArray aVar, int i) {
        BitArray aVar2 = new BitArray();
        int c = aVar.m5830c();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < c) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= c || aVar.m5833b(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                aVar2.m5839a(i7, i);
            } else if (i7 == 0) {
                aVar2.m5839a(i4 | 1, i);
            } else {
                aVar2.m5839a(i4, i);
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return aVar2;
    }
}
