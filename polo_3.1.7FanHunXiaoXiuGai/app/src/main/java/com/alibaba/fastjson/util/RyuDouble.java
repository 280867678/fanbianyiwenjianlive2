package com.alibaba.fastjson.util;

import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.Array;
import java.math.BigInteger;

/* loaded from: classes.dex */
public final class RyuDouble {
    public static final int[][] POW5_SPLIT = (int[][]) Array.newInstance(int.class, TbsListener.ErrorCode.TEST_THROWABLE_IS_NULL, 4);
    public static final int[][] POW5_INV_SPLIT = (int[][]) Array.newInstance(int.class, 291, 4);

    static {
        BigInteger subtract = BigInteger.ONE.shiftLeft(31).subtract(BigInteger.ONE);
        BigInteger subtract2 = BigInteger.ONE.shiftLeft(31).subtract(BigInteger.ONE);
        int i = 0;
        while (i < 326) {
            BigInteger pow = BigInteger.valueOf(5L).pow(i);
            int bitLength = pow.bitLength();
            int i2 = i == 0 ? 1 : (int) ((((i * 23219280) + 10000000) - 1) / 10000000);
            if (i2 == bitLength) {
                if (i < POW5_SPLIT.length) {
                    for (int i3 = 0; i3 < 4; i3++) {
                        POW5_SPLIT[i][i3] = pow.shiftRight((bitLength - 121) + ((3 - i3) * 31)).and(subtract).intValue();
                    }
                }
                if (i < POW5_INV_SPLIT.length) {
                    BigInteger add = BigInteger.ONE.shiftLeft(bitLength + 121).divide(pow).add(BigInteger.ONE);
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (i4 == 0) {
                            POW5_INV_SPLIT[i][i4] = add.shiftRight((3 - i4) * 31).intValue();
                        } else {
                            POW5_INV_SPLIT[i][i4] = add.shiftRight((3 - i4) * 31).and(subtract2).intValue();
                        }
                    }
                }
                i++;
            } else {
                throw new IllegalStateException(bitLength + " != " + i2);
            }
        }
    }

    public static String toString(double d) {
        char[] cArr = new char[24];
        return new String(cArr, 0, toString(d, cArr, 0));
    }

    public static int toString(double d, char[] cArr, int i) {
        int i2;
        long j;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        boolean z4;
        int i3;
        long j3;
        long j4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        if (Double.isNaN(d)) {
            int i14 = i + 1;
            cArr[i] = 'N';
            int i15 = i14 + 1;
            cArr[i14] = 'a';
            i13 = i15 + 1;
            cArr[i15] = 'N';
        } else {
            if (d == Double.POSITIVE_INFINITY) {
                int i16 = i + 1;
                cArr[i] = 'I';
                int i17 = i16 + 1;
                cArr[i16] = 'n';
                int i18 = i17 + 1;
                cArr[i17] = 'f';
                int i19 = i18 + 1;
                cArr[i18] = 'i';
                int i20 = i19 + 1;
                cArr[i19] = 'n';
                int i21 = i20 + 1;
                cArr[i20] = 'i';
                int i22 = i21 + 1;
                cArr[i21] = 't';
                i9 = i22 + 1;
                cArr[i22] = 'y';
            } else if (d == Double.NEGATIVE_INFINITY) {
                int i23 = i + 1;
                cArr[i] = '-';
                int i24 = i23 + 1;
                cArr[i23] = 'I';
                int i25 = i24 + 1;
                cArr[i24] = 'n';
                int i26 = i25 + 1;
                cArr[i25] = 'f';
                int i27 = i26 + 1;
                cArr[i26] = 'i';
                int i28 = i27 + 1;
                cArr[i27] = 'n';
                int i29 = i28 + 1;
                cArr[i28] = 'i';
                int i30 = i29 + 1;
                cArr[i29] = 't';
                i13 = i30 + 1;
                cArr[i30] = 'y';
            } else {
                long doubleToLongBits = Double.doubleToLongBits(d);
                if (doubleToLongBits == 0) {
                    int i31 = i + 1;
                    cArr[i] = '0';
                    int i32 = i31 + 1;
                    cArr[i31] = '.';
                    i13 = i32 + 1;
                    cArr[i32] = '0';
                } else if (doubleToLongBits == Long.MIN_VALUE) {
                    int i33 = i + 1;
                    cArr[i] = '-';
                    int i34 = i33 + 1;
                    cArr[i33] = '0';
                    int i35 = i34 + 1;
                    cArr[i34] = '.';
                    i9 = i35 + 1;
                    cArr[i35] = '0';
                } else {
                    int i36 = (int) ((doubleToLongBits >>> 52) & 2047);
                    long j5 = 4503599627370495L & doubleToLongBits;
                    if (i36 == 0) {
                        i2 = -1074;
                    } else {
                        i2 = (i36 - 1023) - 52;
                        j5 |= 4503599627370496L;
                    }
                    boolean z5 = doubleToLongBits < 0;
                    boolean z6 = (j5 & 1) == 0;
                    long j6 = 4 * j5;
                    long j7 = j6 + 2;
                    int i37 = (j5 != 4503599627370496L || i36 <= 1) ? 1 : 0;
                    long j8 = (j6 - 1) - i37;
                    int i38 = i2 - 2;
                    if (i38 >= 0) {
                        int max = Math.max(0, ((int) ((i38 * 3010299) / 10000000)) - 1);
                        int i39 = ((((-i38) + max) + (((max == 0 ? 1 : (int) ((((max * 23219280) + 10000000) - 1) / 10000000)) + 122) - 1)) - 93) - 21;
                        if (i39 >= 0) {
                            int[] iArr = POW5_INV_SPLIT[max];
                            long j9 = j6 >>> 31;
                            long j10 = j6 & 2147483647L;
                            z2 = z5;
                            z = z6;
                            j = ((((((((((((j10 * iArr[3]) >>> 31) + (iArr[2] * j10)) + (j9 * iArr[3])) >>> 31) + (iArr[1] * j10)) + (iArr[2] * j9)) >>> 31) + (iArr[0] * j10)) + (iArr[1] * j9)) >>> 21) + ((iArr[0] * j9) << 10)) >>> i39;
                            long j11 = j7 >>> 31;
                            long j12 = j7 & 2147483647L;
                            j2 = ((((((((((((j12 * iArr[3]) >>> 31) + (iArr[2] * j12)) + (j11 * iArr[3])) >>> 31) + (iArr[1] * j12)) + (iArr[2] * j11)) >>> 31) + (iArr[0] * j12)) + (iArr[1] * j11)) >>> 21) + ((iArr[0] * j11) << 10)) >>> i39;
                            long j13 = j8 >>> 31;
                            long j14 = j8 & 2147483647L;
                            j3 = ((((((((((((j14 * iArr[3]) >>> 31) + (iArr[2] * j14)) + (j13 * iArr[3])) >>> 31) + (iArr[1] * j14)) + (iArr[2] * j13)) >>> 31) + (iArr[0] * j14)) + (iArr[1] * j13)) >>> 21) + ((iArr[0] * j13) << 10)) >>> i39;
                            if (max <= 21) {
                                long j15 = j6 % 5;
                                if (j15 == 0) {
                                    if (j15 != 0) {
                                        i12 = 0;
                                    } else if (j6 % 25 != 0) {
                                        i12 = 1;
                                    } else if (j6 % 125 != 0) {
                                        i12 = 2;
                                    } else if (j6 % 625 != 0) {
                                        i12 = 3;
                                    } else {
                                        long j16 = j6 / 625;
                                        i12 = 4;
                                        for (long j17 = 0; j16 > j17 && j16 % 5 == j17; j17 = 0) {
                                            j16 /= 5;
                                            i12++;
                                        }
                                    }
                                    z4 = i12 >= max;
                                    z3 = false;
                                    i3 = max;
                                } else if (z) {
                                    if (j8 % 5 != 0) {
                                        i11 = 0;
                                    } else if (j8 % 25 != 0) {
                                        i11 = 1;
                                    } else if (j8 % 125 != 0) {
                                        i11 = 2;
                                    } else if (j8 % 625 != 0) {
                                        i11 = 3;
                                    } else {
                                        long j18 = j8 / 625;
                                        i11 = 4;
                                        for (long j19 = 0; j18 > j19 && j18 % 5 == j19; j19 = 0) {
                                            j18 /= 5;
                                            i11++;
                                        }
                                    }
                                    z3 = i11 >= max;
                                    z4 = false;
                                    i3 = max;
                                } else {
                                    if (j7 % 5 != 0) {
                                        i10 = 0;
                                    } else if (j7 % 25 != 0) {
                                        i10 = 1;
                                    } else if (j7 % 125 != 0) {
                                        i10 = 2;
                                    } else if (j7 % 625 != 0) {
                                        i10 = 3;
                                    } else {
                                        long j20 = j7 / 625;
                                        i10 = 4;
                                        for (long j21 = 0; j20 > j21 && j20 % 5 == j21; j21 = 0) {
                                            j20 /= 5;
                                            i10++;
                                        }
                                    }
                                    if (i10 >= max) {
                                        j2--;
                                    }
                                }
                            }
                            z4 = false;
                            z3 = false;
                            i3 = max;
                        } else {
                            throw new IllegalArgumentException("" + i39);
                        }
                    } else {
                        z2 = z5;
                        z = z6;
                        int i40 = -i38;
                        int max2 = Math.max(0, ((int) ((i40 * 6989700) / 10000000)) - 1);
                        int i41 = i40 - max2;
                        int i42 = ((max2 - ((i41 == 0 ? 1 : (int) ((((i41 * 23219280) + 10000000) - 1) / 10000000)) - 121)) - 93) - 21;
                        if (i42 >= 0) {
                            int[] iArr2 = POW5_SPLIT[i41];
                            long j22 = j6 >>> 31;
                            long j23 = j6 & 2147483647L;
                            j = ((((((((((((j23 * iArr2[3]) >>> 31) + (iArr2[2] * j23)) + (j22 * iArr2[3])) >>> 31) + (iArr2[1] * j23)) + (iArr2[2] * j22)) >>> 31) + (iArr2[0] * j23)) + (iArr2[1] * j22)) >>> 21) + ((iArr2[0] * j22) << 10)) >>> i42;
                            long j24 = j7 >>> 31;
                            long j25 = j7 & 2147483647L;
                            j2 = ((((((((((((j25 * iArr2[3]) >>> 31) + (iArr2[2] * j25)) + (iArr2[3] * j24)) >>> 31) + (iArr2[1] * j25)) + (iArr2[2] * j24)) >>> 31) + (iArr2[0] * j25)) + (iArr2[1] * j24)) >>> 21) + ((iArr2[0] * j24) << 10)) >>> i42;
                            long j26 = j8 >>> 31;
                            long j27 = j8 & 2147483647L;
                            j3 = ((((((((((((j27 * iArr2[3]) >>> 31) + (iArr2[2] * j27)) + (j26 * iArr2[3])) >>> 31) + (iArr2[1] * j27)) + (iArr2[2] * j26)) >>> 31) + (iArr2[0] * j27)) + (iArr2[1] * j26)) >>> 21) + ((iArr2[0] * j26) << 10)) >>> i42;
                            i3 = max2 + i38;
                            z4 = true;
                            if (max2 > 1) {
                                z4 = max2 < 63 ? (j6 & ((1 << (max2 - 1)) - 1)) == 0 : false;
                            } else if (!z) {
                                j2--;
                            } else if (i37 == 1) {
                                z3 = true;
                            }
                            z3 = false;
                        } else {
                            throw new IllegalArgumentException("" + i42);
                        }
                    }
                    int i43 = j2 >= 1000000000000000000L ? 19 : j2 >= 100000000000000000L ? 18 : j2 >= 10000000000000000L ? 17 : j2 >= 1000000000000000L ? 16 : j2 >= 100000000000000L ? 15 : j2 >= 10000000000000L ? 14 : j2 >= 1000000000000L ? 13 : j2 >= 100000000000L ? 12 : j2 >= 10000000000L ? 11 : j2 >= 1000000000 ? 10 : j2 >= 100000000 ? 9 : j2 >= 10000000 ? 8 : j2 >= 1000000 ? 7 : j2 >= 100000 ? 6 : j2 >= 10000 ? 5 : j2 >= 1000 ? 4 : j2 >= 100 ? 3 : j2 >= 10 ? 2 : 1;
                    int i44 = (i3 + i43) - 1;
                    boolean z7 = i44 < -3 || i44 >= 7;
                    if (z3 || z4) {
                        int i45 = 0;
                        i4 = 0;
                        while (true) {
                            long j28 = j2 / 10;
                            long j29 = j3 / 10;
                            if (j28 <= j29 || (j2 < 100 && z7)) {
                                break;
                            }
                            z3 &= j3 % 10 == 0;
                            z4 &= i45 == 0;
                            i45 = (int) (j % 10);
                            j /= 10;
                            i4++;
                            j2 = j28;
                            j3 = j29;
                        }
                        if (z3 && z) {
                            while (j3 % 10 == 0 && (j2 >= 100 || !z7)) {
                                z4 &= i45 == 0;
                                i45 = (int) (j % 10);
                                j2 /= 10;
                                j /= 10;
                                j3 /= 10;
                                i4++;
                            }
                        }
                        if (z4 && i45 == 5 && j % 2 == 0) {
                            i45 = 4;
                        }
                        j4 = j + (((j != j3 || (z3 && z)) && i45 < 5) ? 0 : 1);
                    } else {
                        i4 = 0;
                        int i46 = 0;
                        while (true) {
                            long j30 = j2 / 10;
                            long j31 = j3 / 10;
                            if (j30 <= j31 || (j2 < 100 && z7)) {
                                break;
                            }
                            i46 = (int) (j % 10);
                            j /= 10;
                            i4++;
                            j2 = j30;
                            j3 = j31;
                        }
                        j4 = j + ((j == j3 || i46 >= 5) ? 1 : 0);
                    }
                    int i47 = i43 - i4;
                    if (z2) {
                        i5 = i + 1;
                        cArr[i] = '-';
                    } else {
                        i5 = i;
                    }
                    if (z7) {
                        for (int i48 = 0; i48 < i47 - 1; i48++) {
                            int i49 = (int) (j4 % 10);
                            j4 /= 10;
                            cArr[(i5 + i47) - i48] = (char) (i49 + 48);
                        }
                        cArr[i5] = (char) ((j4 % 10) + 48);
                        cArr[i5 + 1] = '.';
                        int i50 = i5 + i47 + 1;
                        if (i47 == 1) {
                            i50++;
                            cArr[i50] = '0';
                        }
                        int i51 = i50 + 1;
                        cArr[i50] = 'E';
                        if (i44 < 0) {
                            i7 = i51 + 1;
                            cArr[i51] = '-';
                            i44 = -i44;
                        } else {
                            i7 = i51;
                        }
                        if (i44 >= 100) {
                            int i52 = i7 + 1;
                            i8 = 48;
                            cArr[i7] = (char) ((i44 / 100) + 48);
                            i44 %= 100;
                            i7 = i52 + 1;
                            cArr[i52] = (char) ((i44 / 10) + 48);
                        } else {
                            i8 = 48;
                            if (i44 >= 10) {
                                i7++;
                                cArr[i7] = (char) ((i44 / 10) + 48);
                            }
                        }
                        i9 = i7 + 1;
                        cArr[i7] = (char) ((i44 % 10) + i8);
                    } else {
                        char c = '0';
                        if (i44 < 0) {
                            int i53 = i5 + 1;
                            cArr[i5] = '0';
                            int i54 = i53 + 1;
                            cArr[i53] = '.';
                            int i55 = -1;
                            while (i55 > i44) {
                                i54++;
                                cArr[i54] = c;
                                i55--;
                                c = '0';
                            }
                            i6 = i54;
                            for (int i56 = 0; i56 < i47; i56++) {
                                cArr[((i54 + i47) - i56) - 1] = (char) ((j4 % 10) + 48);
                                j4 /= 10;
                                i6++;
                            }
                        } else {
                            int i57 = i44 + 1;
                            if (i57 >= i47) {
                                for (int i58 = 0; i58 < i47; i58++) {
                                    cArr[((i5 + i47) - i58) - 1] = (char) ((j4 % 10) + 48);
                                    j4 /= 10;
                                }
                                int i59 = i5 + i47;
                                while (i47 < i57) {
                                    i59++;
                                    cArr[i59] = '0';
                                    i47++;
                                }
                                int i60 = i59 + 1;
                                cArr[i59] = '.';
                                i6 = i60 + 1;
                                cArr[i60] = '0';
                            } else {
                                int i61 = i5 + 1;
                                for (int i62 = 0; i62 < i47; i62++) {
                                    if ((i47 - i62) - 1 == i44) {
                                        cArr[((i61 + i47) - i62) - 1] = '.';
                                        i61--;
                                    }
                                    cArr[((i61 + i47) - i62) - 1] = (char) ((j4 % 10) + 48);
                                    j4 /= 10;
                                }
                                i6 = i5 + i47 + 1;
                            }
                        }
                        return i6 - i;
                    }
                }
            }
            return i9 - i;
        }
        return i13 - i;
    }
}
