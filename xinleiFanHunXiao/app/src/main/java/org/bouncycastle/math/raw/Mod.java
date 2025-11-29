package org.bouncycastle.math.raw;

import java.util.Random;
import org.bouncycastle.util.Integers;

/* loaded from: classes3.dex */
public abstract class Mod {
    private static final int M30 = 1073741823;
    private static final long M32L = 4294967295L;

    public static void add(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (Nat.add(length, iArr2, iArr3, iArr4) != 0) {
            Nat.subFrom(length, iArr, iArr4);
        }
    }

    private static int add30(int i, int[] iArr, int[] iArr2) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + iArr[i4] + iArr2[i4];
            iArr[i4] = 1073741823 & i5;
            i3 = i5 >> 30;
        }
        int i6 = i3 + iArr[i2] + iArr2[i2];
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static void checkedModOddInverse(int[] iArr, int[] iArr2, int[] iArr3) {
        if (modOddInverse(iArr, iArr2, iArr3) == 0) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    public static void checkedModOddInverseVar(int[] iArr, int[] iArr2, int[] iArr3) {
        if (!modOddInverseVar(iArr, iArr2, iArr3)) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    private static void cnegate30(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i4 + ((iArr[i5] ^ i2) - i2);
            iArr[i5] = 1073741823 & i6;
            i4 = i6 >> 30;
        }
        iArr[i3] = i4 + ((iArr[i3] ^ i2) - i2);
    }

    private static void cnormalize30(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = i - 1;
        int i4 = iArr[i3] >> 31;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = i5 + (((iArr[i6] + (iArr2[i6] & i4)) ^ i2) - i2);
            iArr[i6] = 1073741823 & i7;
            i5 = i7 >> 30;
        }
        iArr[i3] = i5 + (((iArr[i3] + (i4 & iArr2[i3])) ^ i2) - i2);
        int i8 = iArr[i3] >> 31;
        int i9 = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            int i11 = i9 + iArr[i10] + (iArr2[i10] & i8);
            iArr[i10] = i11 & 1073741823;
            i9 = i11 >> 30;
        }
        iArr[i3] = i9 + iArr[i3] + (i8 & iArr2[i3]);
    }

    private static void decode30(int i, int[] iArr, int i2, int[] iArr2, int i3) {
        int i4 = 0;
        long j = 0;
        while (i > 0) {
            while (i4 < Math.min(32, i)) {
                i2++;
                j |= iArr[i2] << i4;
                i4 += 30;
            }
            i3++;
            iArr2[i3] = (int) j;
            j >>>= 32;
            i4 -= 32;
            i -= 32;
        }
    }

    private static int divsteps30(int i, int i2, int i3, int[] iArr) {
        int i4 = i;
        int i5 = i2;
        int i6 = i3;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1;
        for (int i11 = 0; i11 < 30; i11++) {
            int i12 = i4 >> 31;
            int i13 = -(i6 & 1);
            int i14 = i6 + (((i5 ^ i12) - i12) & i13);
            i9 += ((i7 ^ i12) - i12) & i13;
            i10 += ((i8 ^ i12) - i12) & i13;
            int i15 = i12 & i13;
            i4 = (i4 ^ i15) - (i15 + 1);
            i5 += i14 & i15;
            i6 = i14 >> 1;
            i7 = (i7 + (i9 & i15)) << 1;
            i8 = (i8 + (i15 & i10)) << 1;
        }
        iArr[0] = i7;
        iArr[1] = i8;
        iArr[2] = i9;
        iArr[3] = i10;
        return i4;
    }

    private static int divsteps30Var(int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        int i7 = i;
        int i8 = i2;
        int i9 = i3;
        int i10 = 30;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            int numberOfTrailingZeros = Integers.numberOfTrailingZeros(((-1) << i10) | i9);
            int i15 = i9 >> numberOfTrailingZeros;
            int i16 = i11 << numberOfTrailingZeros;
            int i17 = i12 << numberOfTrailingZeros;
            i7 -= numberOfTrailingZeros;
            i10 -= numberOfTrailingZeros;
            if (i10 <= 0) {
                iArr[0] = i16;
                iArr[1] = i17;
                iArr[2] = i13;
                iArr[3] = i14;
                return i7;
            }
            if (i7 < 0) {
                i7 = -i7;
                int i18 = -i8;
                i6 = -i16;
                i5 = -i17;
                int i19 = i7 + 1;
                if (i19 > i10) {
                    i19 = i10;
                }
                i4 = ((-1) >>> (32 - i19)) & 63 & (i15 * i18 * ((i15 * i15) - 2));
                i8 = i15;
                i15 = i18;
            } else {
                int i20 = i7 + 1;
                if (i20 > i10) {
                    i20 = i10;
                }
                i4 = ((-1) >>> (32 - i20)) & 15 & ((-((((i8 + 1) & 4) << 1) + i8)) * i15);
                i13 = i16;
                i6 = i13;
                i14 = i17;
                i5 = i14;
            }
            i9 = i15 + (i8 * i4);
            i13 = i6 + (i13 * i4);
            i14 = i5 + (i4 * i14);
            i11 = i13;
            i12 = i14;
        }
    }

    private static void encode30(int i, int[] iArr, int i2, int[] iArr2, int i3) {
        int i4 = 0;
        long j = 0;
        while (i > 0) {
            if (i4 < Math.min(30, i)) {
                i2++;
                j |= (iArr[i2] & 4294967295L) << i4;
                i4 += 32;
            }
            i3++;
            iArr2[i3] = ((int) j) & 1073741823;
            j >>>= 30;
            i4 -= 30;
            i -= 30;
        }
    }

    private static int getMaximumDivsteps(int i) {
        return ((i * 49) + (i < 46 ? 80 : 47)) / 17;
    }

    public static int inverse32(int i) {
        int i2 = (2 - (i * i)) * i;
        int i3 = i2 * (2 - (i * i2));
        int i4 = i3 * (2 - (i * i3));
        return i4 * (2 - (i * i4));
    }

    public static void invert(int[] iArr, int[] iArr2, int[] iArr3) {
        checkedModOddInverseVar(iArr, iArr2, iArr3);
    }

    public static int modOddInverse(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int numberOfLeadingZeros = (length << 5) - Integers.numberOfLeadingZeros(iArr[length - 1]);
        int i = (numberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i];
        int[] iArr6 = new int[i];
        int[] iArr7 = new int[i];
        int[] iArr8 = new int[i];
        int[] iArr9 = new int[i];
        char c = 0;
        iArr6[0] = 1;
        encode30(numberOfLeadingZeros, iArr2, 0, iArr8, 0);
        encode30(numberOfLeadingZeros, iArr, 0, iArr9, 0);
        System.arraycopy(iArr9, 0, iArr7, 0, i);
        int inverse32 = inverse32(iArr9[0]);
        int maximumDivsteps = getMaximumDivsteps(numberOfLeadingZeros);
        int i2 = -1;
        int i3 = 0;
        while (i3 < maximumDivsteps) {
            i2 = divsteps30(i2, iArr7[c], iArr8[c], iArr4);
            updateDE30(i, iArr5, iArr6, iArr4, inverse32, iArr9);
            updateFG30(i, iArr7, iArr8, iArr4);
            i3 += 30;
            maximumDivsteps = maximumDivsteps;
            c = 0;
        }
        int i4 = iArr7[i - 1] >> 31;
        cnegate30(i, i4, iArr7);
        cnormalize30(i, i4, iArr5, iArr9);
        decode30(numberOfLeadingZeros, iArr5, 0, iArr3, 0);
        return Nat.equalTo(i, iArr7, 1) & Nat.equalToZero(i, iArr8);
    }

    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean modOddInverseVar(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int numberOfLeadingZeros = (length << 5) - Integers.numberOfLeadingZeros(iArr[length - 1]);
        int i = (numberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i];
        int[] iArr6 = new int[i];
        int[] iArr7 = new int[i];
        int[] iArr8 = new int[i];
        int[] iArr9 = new int[i];
        ?? r9 = 0;
        iArr6[0] = 1;
        encode30(numberOfLeadingZeros, iArr2, 0, iArr8, 0);
        encode30(numberOfLeadingZeros, iArr, 0, iArr9, 0);
        System.arraycopy(iArr9, 0, iArr7, 0, i);
        int i2 = i - 1;
        int numberOfLeadingZeros2 = (-1) - (Integers.numberOfLeadingZeros(iArr8[i2] | 1) - (((i * 30) + 2) - numberOfLeadingZeros));
        int inverse32 = inverse32(iArr9[0]);
        int maximumDivsteps = getMaximumDivsteps(numberOfLeadingZeros);
        int i3 = i;
        int i4 = 0;
        while (!Nat.isZero(i3, iArr8)) {
            if (i4 >= maximumDivsteps) {
                return r9;
            }
            i4 += 30;
            char c = r9 == true ? 1 : 0;
            char c2 = r9 == true ? 1 : 0;
            numberOfLeadingZeros2 = divsteps30Var(numberOfLeadingZeros2, iArr7[c], iArr8[r9], iArr4);
            updateDE30(i, iArr5, iArr6, iArr4, inverse32, iArr9);
            updateFG30(i3, iArr7, iArr8, iArr4);
            int i5 = i3 - 1;
            int i6 = iArr7[i5];
            int i7 = iArr8[i5];
            int i8 = i3 - 2;
            if (((i8 >> 31) | ((i6 >> 31) ^ i6) | ((i7 >> 31) ^ i7)) == 0) {
                iArr7[i8] = (i6 << 30) | iArr7[i8];
                iArr8[i8] = iArr8[i8] | (i7 << 30);
                i3--;
            } else {
                i3 = i3;
            }
            maximumDivsteps = maximumDivsteps;
            iArr6 = iArr6;
            r9 = 0;
        }
        int i9 = iArr7[i3 - 1] >> 31;
        int i10 = iArr5[i2] >> 31;
        if (i10 < 0) {
            i10 = add30(i, iArr5, iArr9);
        }
        if (i9 < 0) {
            i10 = negate30(i, iArr5);
            negate30(i3, iArr7);
        }
        if (!Nat.isOne(i3, iArr7)) {
            return false;
        }
        if (i10 < 0) {
            add30(i, iArr5, iArr9);
        }
        decode30(numberOfLeadingZeros, iArr5, 0, iArr3, 0);
        return true;
    }

    private static int negate30(int i, int[] iArr) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 - iArr[i4];
            iArr[i4] = 1073741823 & i5;
            i3 = i5 >> 30;
        }
        int i6 = i3 - iArr[i2];
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static int[] random(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] create = Nat.create(length);
        int i = length - 1;
        int i2 = iArr[i];
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = i6 | (i6 >>> 16);
        do {
            for (int i8 = 0; i8 != length; i8++) {
                create[i8] = random.nextInt();
            }
            create[i] = create[i] & i7;
        } while (Nat.gte(length, create, iArr));
        return create;
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (Nat.sub(length, iArr2, iArr3, iArr4) != 0) {
            Nat.addTo(length, iArr, iArr4);
        }
    }

    private static void updateDE30(int i, int[] iArr, int[] iArr2, int[] iArr3, int i2, int[] iArr4) {
        int i3 = i;
        int i4 = iArr3[0];
        int i5 = iArr3[1];
        int i6 = iArr3[2];
        int i7 = iArr3[3];
        int i8 = i3 - 1;
        int i9 = iArr[i8] >> 31;
        int i10 = iArr2[i8] >> 31;
        int i11 = (i4 & i9) + (i5 & i10);
        int i12 = (i9 & i6) + (i10 & i7);
        int i13 = iArr4[0];
        long j = i4;
        long j2 = iArr[0];
        long j3 = i5;
        long j4 = iArr2[0];
        long j5 = (j * j2) + (j3 * j4);
        long j6 = i6;
        long j7 = i7;
        long j8 = (j2 * j6) + (j4 * j7);
        long j9 = i13;
        long j10 = i11 - (((((int) j5) * i2) + i11) & 1073741823);
        int i14 = i8;
        long j11 = i12 - (((((int) j8) * i2) + i12) & 1073741823);
        long j12 = (j5 + (j9 * j10)) >> 30;
        long j13 = (j8 + (j9 * j11)) >> 30;
        int i15 = 1;
        while (i15 < i3) {
            int i16 = iArr4[i15];
            long j14 = iArr[i15];
            long j15 = iArr2[i15];
            long j16 = i16;
            long j17 = j12 + (j * j14) + (j3 * j15) + (j16 * j10);
            long j18 = j13 + (j14 * j6) + (j15 * j7) + (j16 * j11);
            int i17 = i15 - 1;
            iArr[i17] = ((int) j17) & 1073741823;
            j12 = j17 >> 30;
            iArr2[i17] = ((int) j18) & 1073741823;
            j13 = j18 >> 30;
            i15++;
            i14 = i14;
            j11 = j11;
            i3 = i;
        }
        iArr[i14] = (int) j12;
        iArr2[i14] = (int) j13;
    }

    private static void updateFG30(int i, int[] iArr, int[] iArr2, int[] iArr3) {
        int i2 = iArr3[0];
        int i3 = iArr3[1];
        int i4 = iArr3[2];
        int i5 = iArr3[3];
        long j = i2;
        long j2 = iArr[0];
        long j3 = i3;
        long j4 = iArr2[0];
        long j5 = i4;
        long j6 = i5;
        long j7 = ((j * j2) + (j3 * j4)) >> 30;
        long j8 = ((j2 * j5) + (j4 * j6)) >> 30;
        int i6 = 1;
        while (i6 < i) {
            int i7 = iArr[i6];
            int i8 = iArr2[i6];
            long j9 = i7;
            long j10 = j * j9;
            long j11 = i8;
            long j12 = j7 + j10 + (j3 * j11);
            long j13 = j8 + (j9 * j5) + (j11 * j6);
            int i9 = i6 - 1;
            iArr[i9] = ((int) j12) & 1073741823;
            j7 = j12 >> 30;
            iArr2[i9] = 1073741823 & ((int) j13);
            j8 = j13 >> 30;
            i6++;
            j = j;
        }
        int i10 = i - 1;
        iArr[i10] = (int) j7;
        iArr2[i10] = (int) j8;
    }
}
