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
        int i2 = 0;
        while (i2 < 326) {
            BigInteger pow = BigInteger.valueOf(5L).pow(i2);
            int bitLength = pow.bitLength();
            int i3 = i2 == 0 ? 1 : (int) ((((i2 * 23219280) + 10000000) - 1) / 10000000);
            if (i3 == bitLength) {
                if (i2 < POW5_SPLIT.length) {
                    for (int i4 = 0; i4 < 4; i4++) {
                        POW5_SPLIT[i2][i4] = pow.shiftRight((bitLength - 121) + ((3 - i4) * 31)).and(subtract).intValue();
                    }
                }
                if (i2 < POW5_INV_SPLIT.length) {
                    BigInteger add = BigInteger.ONE.shiftLeft(bitLength + 121).divide(pow).add(BigInteger.ONE);
                    for (int i5 = 0; i5 < 4; i5++) {
                        if (i5 == 0) {
                            POW5_INV_SPLIT[i2][i5] = add.shiftRight((3 - i5) * 31).intValue();
                        } else {
                            POW5_INV_SPLIT[i2][i5] = add.shiftRight((3 - i5) * 31).and(subtract2).intValue();
                        }
                    }
                }
                i2++;
            } else {
                throw new IllegalStateException(bitLength + " != " + i3);
            }
        }
    }

    public static String toString(double d2) {
        char[] cArr = new char[24];
        return new String(cArr, 0, toString(d2, cArr, 0));
    }

    public static int toString(double d2, char[] cArr, int i2) {
        int i3;
        long j;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        boolean z4;
        int i4;
        long j3;
        long j4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if (Double.isNaN(d2)) {
            int i15 = i2 + 1;
            cArr[i2] = 'N';
            int i16 = i15 + 1;
            cArr[i15] = 'a';
            i14 = i16 + 1;
            cArr[i16] = 'N';
        } else {
            if (d2 == Double.POSITIVE_INFINITY) {
                int i17 = i2 + 1;
                cArr[i2] = 'I';
                int i18 = i17 + 1;
                cArr[i17] = 'n';
                int i19 = i18 + 1;
                cArr[i18] = 'f';
                int i20 = i19 + 1;
                cArr[i19] = 'i';
                int i21 = i20 + 1;
                cArr[i20] = 'n';
                int i22 = i21 + 1;
                cArr[i21] = 'i';
                int i23 = i22 + 1;
                cArr[i22] = 't';
                i10 = i23 + 1;
                cArr[i23] = 'y';
            } else if (d2 == Double.NEGATIVE_INFINITY) {
                int i24 = i2 + 1;
                cArr[i2] = '-';
                int i25 = i24 + 1;
                cArr[i24] = 'I';
                int i26 = i25 + 1;
                cArr[i25] = 'n';
                int i27 = i26 + 1;
                cArr[i26] = 'f';
                int i28 = i27 + 1;
                cArr[i27] = 'i';
                int i29 = i28 + 1;
                cArr[i28] = 'n';
                int i30 = i29 + 1;
                cArr[i29] = 'i';
                int i31 = i30 + 1;
                cArr[i30] = 't';
                i14 = i31 + 1;
                cArr[i31] = 'y';
            } else {
                long doubleToLongBits = Double.doubleToLongBits(d2);
                if (doubleToLongBits == 0) {
                    int i32 = i2 + 1;
                    cArr[i2] = '0';
                    int i33 = i32 + 1;
                    cArr[i32] = '.';
                    i14 = i33 + 1;
                    cArr[i33] = '0';
                } else if (doubleToLongBits == Long.MIN_VALUE) {
                    int i34 = i2 + 1;
                    cArr[i2] = '-';
                    int i35 = i34 + 1;
                    cArr[i34] = '0';
                    int i36 = i35 + 1;
                    cArr[i35] = '.';
                    i10 = i36 + 1;
                    cArr[i36] = '0';
                } else {
                    int i37 = (int) ((doubleToLongBits >>> 52) & 2047);
                    long j5 = 4503599627370495L & doubleToLongBits;
                    if (i37 == 0) {
                        i3 = -1074;
                    } else {
                        i3 = (i37 - 1023) - 52;
                        j5 |= 4503599627370496L;
                    }
                    boolean z5 = doubleToLongBits < 0;
                    boolean z6 = (j5 & 1) == 0;
                    long j6 = 4 * j5;
                    long j7 = j6 + 2;
                    int i38 = (j5 != 4503599627370496L || i37 <= 1) ? 1 : 0;
                    long j8 = (j6 - 1) - i38;
                    int i39 = i3 - 2;
                    if (i39 >= 0) {
                        int max = Math.max(0, ((int) ((i39 * 3010299) / 10000000)) - 1);
                        int i40 = ((((-i39) + max) + (((max == 0 ? 1 : (int) ((((max * 23219280) + 10000000) - 1) / 10000000)) + 122) - 1)) - 93) - 21;
                        if (i40 >= 0) {
                            int[] iArr = POW5_INV_SPLIT[max];
                            long j9 = j6 >>> 31;
                            long j10 = j6 & 2147483647L;
                            z2 = z5;
                            z = z6;
                            j = ((((((((((((j10 * iArr[3]) >>> 31) + (iArr[2] * j10)) + (j9 * iArr[3])) >>> 31) + (iArr[1] * j10)) + (iArr[2] * j9)) >>> 31) + (iArr[0] * j10)) + (iArr[1] * j9)) >>> 21) + ((iArr[0] * j9) << 10)) >>> i40;
                            long j11 = j7 >>> 31;
                            long j12 = j7 & 2147483647L;
                            j2 = ((((((((((((j12 * iArr[3]) >>> 31) + (iArr[2] * j12)) + (j11 * iArr[3])) >>> 31) + (iArr[1] * j12)) + (iArr[2] * j11)) >>> 31) + (iArr[0] * j12)) + (iArr[1] * j11)) >>> 21) + ((iArr[0] * j11) << 10)) >>> i40;
                            long j13 = j8 >>> 31;
                            long j14 = j8 & 2147483647L;
                            j3 = ((((((((((((j14 * iArr[3]) >>> 31) + (iArr[2] * j14)) + (j13 * iArr[3])) >>> 31) + (iArr[1] * j14)) + (iArr[2] * j13)) >>> 31) + (iArr[0] * j14)) + (iArr[1] * j13)) >>> 21) + ((iArr[0] * j13) << 10)) >>> i40;
                            if (max <= 21) {
                                long j15 = j6 % 5;
                                if (j15 == 0) {
                                    if (j15 != 0) {
                                        i13 = 0;
                                    } else if (j6 % 25 != 0) {
                                        i13 = 1;
                                    } else if (j6 % 125 != 0) {
                                        i13 = 2;
                                    } else if (j6 % 625 != 0) {
                                        i13 = 3;
                                    } else {
                                        long j16 = j6 / 625;
                                        i13 = 4;
                                        for (long j17 = 0; j16 > j17 && j16 % 5 == j17; j17 = 0) {
                                            j16 /= 5;
                                            i13++;
                                        }
                                    }
                                    z4 = i13 >= max;
                                    z3 = false;
                                    i4 = max;
                                } else if (z) {
                                    if (j8 % 5 != 0) {
                                        i12 = 0;
                                    } else if (j8 % 25 != 0) {
                                        i12 = 1;
                                    } else if (j8 % 125 != 0) {
                                        i12 = 2;
                                    } else if (j8 % 625 != 0) {
                                        i12 = 3;
                                    } else {
                                        long j18 = j8 / 625;
                                        i12 = 4;
                                        for (long j19 = 0; j18 > j19 && j18 % 5 == j19; j19 = 0) {
                                            j18 /= 5;
                                            i12++;
                                        }
                                    }
                                    z3 = i12 >= max;
                                    z4 = false;
                                    i4 = max;
                                } else {
                                    if (j7 % 5 != 0) {
                                        i11 = 0;
                                    } else if (j7 % 25 != 0) {
                                        i11 = 1;
                                    } else if (j7 % 125 != 0) {
                                        i11 = 2;
                                    } else if (j7 % 625 != 0) {
                                        i11 = 3;
                                    } else {
                                        long j20 = j7 / 625;
                                        i11 = 4;
                                        for (long j21 = 0; j20 > j21 && j20 % 5 == j21; j21 = 0) {
                                            j20 /= 5;
                                            i11++;
                                        }
                                    }
                                    if (i11 >= max) {
                                        j2--;
                                    }
                                }
                            }
                            z4 = false;
                            z3 = false;
                            i4 = max;
                        } else {
                            throw new IllegalArgumentException("" + i40);
                        }
                    } else {
                        z2 = z5;
                        z = z6;
                        int i41 = -i39;
                        int max2 = Math.max(0, ((int) ((i41 * 6989700) / 10000000)) - 1);
                        int i42 = i41 - max2;
                        int i43 = ((max2 - ((i42 == 0 ? 1 : (int) ((((i42 * 23219280) + 10000000) - 1) / 10000000)) - 121)) - 93) - 21;
                        if (i43 >= 0) {
                            int[] iArr2 = POW5_SPLIT[i42];
                            long j22 = j6 >>> 31;
                            long j23 = j6 & 2147483647L;
                            j = ((((((((((((j23 * iArr2[3]) >>> 31) + (iArr2[2] * j23)) + (j22 * iArr2[3])) >>> 31) + (iArr2[1] * j23)) + (iArr2[2] * j22)) >>> 31) + (iArr2[0] * j23)) + (iArr2[1] * j22)) >>> 21) + ((iArr2[0] * j22) << 10)) >>> i43;
                            long j24 = j7 >>> 31;
                            long j25 = j7 & 2147483647L;
                            j2 = ((((((((((((j25 * iArr2[3]) >>> 31) + (iArr2[2] * j25)) + (iArr2[3] * j24)) >>> 31) + (iArr2[1] * j25)) + (iArr2[2] * j24)) >>> 31) + (iArr2[0] * j25)) + (iArr2[1] * j24)) >>> 21) + ((iArr2[0] * j24) << 10)) >>> i43;
                            long j26 = j8 >>> 31;
                            long j27 = j8 & 2147483647L;
                            j3 = ((((((((((((j27 * iArr2[3]) >>> 31) + (iArr2[2] * j27)) + (j26 * iArr2[3])) >>> 31) + (iArr2[1] * j27)) + (iArr2[2] * j26)) >>> 31) + (iArr2[0] * j27)) + (iArr2[1] * j26)) >>> 21) + ((iArr2[0] * j26) << 10)) >>> i43;
                            i4 = max2 + i39;
                            z4 = true;
                            if (max2 > 1) {
                                z4 = max2 < 63 ? (j6 & ((1 << (max2 - 1)) - 1)) == 0 : false;
                            } else if (!z) {
                                j2--;
                            } else if (i38 == 1) {
                                z3 = true;
                            }
                            z3 = false;
                        } else {
                            throw new IllegalArgumentException("" + i43);
                        }
                    }
                    int i44 = j2 >= 1000000000000000000L ? 19 : j2 >= 100000000000000000L ? 18 : j2 >= 10000000000000000L ? 17 : j2 >= 1000000000000000L ? 16 : j2 >= 100000000000000L ? 15 : j2 >= 10000000000000L ? 14 : j2 >= 1000000000000L ? 13 : j2 >= 100000000000L ? 12 : j2 >= 10000000000L ? 11 : j2 >= 1000000000 ? 10 : j2 >= 100000000 ? 9 : j2 >= 10000000 ? 8 : j2 >= 1000000 ? 7 : j2 >= 100000 ? 6 : j2 >= 10000 ? 5 : j2 >= 1000 ? 4 : j2 >= 100 ? 3 : j2 >= 10 ? 2 : 1;
                    int i45 = (i4 + i44) - 1;
                    boolean z7 = i45 < -3 || i45 >= 7;
                    if (z3 || z4) {
                        int i46 = 0;
                        i5 = 0;
                        while (true) {
                            long j28 = j2 / 10;
                            long j29 = j3 / 10;
                            if (j28 <= j29 || (j2 < 100 && z7)) {
                                break;
                            }
                            z3 &= j3 % 10 == 0;
                            z4 &= i46 == 0;
                            i46 = (int) (j % 10);
                            j /= 10;
                            i5++;
                            j2 = j28;
                            j3 = j29;
                        }
                        if (z3 && z) {
                            while (j3 % 10 == 0 && (j2 >= 100 || !z7)) {
                                z4 &= i46 == 0;
                                i46 = (int) (j % 10);
                                j2 /= 10;
                                j /= 10;
                                j3 /= 10;
                                i5++;
                            }
                        }
                        if (z4 && i46 == 5 && j % 2 == 0) {
                            i46 = 4;
                        }
                        j4 = j + (((j != j3 || (z3 && z)) && i46 < 5) ? 0 : 1);
                    } else {
                        i5 = 0;
                        int i47 = 0;
                        while (true) {
                            long j30 = j2 / 10;
                            long j31 = j3 / 10;
                            if (j30 <= j31 || (j2 < 100 && z7)) {
                                break;
                            }
                            i47 = (int) (j % 10);
                            j /= 10;
                            i5++;
                            j2 = j30;
                            j3 = j31;
                        }
                        j4 = j + ((j == j3 || i47 >= 5) ? 1 : 0);
                    }
                    int i48 = i44 - i5;
                    if (z2) {
                        i6 = i2 + 1;
                        cArr[i2] = '-';
                    } else {
                        i6 = i2;
                    }
                    if (z7) {
                        for (int i49 = 0; i49 < i48 - 1; i49++) {
                            int i50 = (int) (j4 % 10);
                            j4 /= 10;
                            cArr[(i6 + i48) - i49] = (char) (i50 + 48);
                        }
                        cArr[i6] = (char) ((j4 % 10) + 48);
                        cArr[i6 + 1] = '.';
                        int i51 = i6 + i48 + 1;
                        if (i48 == 1) {
                            i51++;
                            cArr[i51] = '0';
                        }
                        int i52 = i51 + 1;
                        cArr[i51] = 'E';
                        if (i45 < 0) {
                            i8 = i52 + 1;
                            cArr[i52] = '-';
                            i45 = -i45;
                        } else {
                            i8 = i52;
                        }
                        if (i45 >= 100) {
                            int i53 = i8 + 1;
                            i9 = 48;
                            cArr[i8] = (char) ((i45 / 100) + 48);
                            i45 %= 100;
                            i8 = i53 + 1;
                            cArr[i53] = (char) ((i45 / 10) + 48);
                        } else {
                            i9 = 48;
                            if (i45 >= 10) {
                                i8++;
                                cArr[i8] = (char) ((i45 / 10) + 48);
                            }
                        }
                        i10 = i8 + 1;
                        cArr[i8] = (char) ((i45 % 10) + i9);
                    } else {
                        char c2 = '0';
                        if (i45 < 0) {
                            int i54 = i6 + 1;
                            cArr[i6] = '0';
                            int i55 = i54 + 1;
                            cArr[i54] = '.';
                            int i56 = -1;
                            while (i56 > i45) {
                                i55++;
                                cArr[i55] = c2;
                                i56--;
                                c2 = '0';
                            }
                            i7 = i55;
                            for (int i57 = 0; i57 < i48; i57++) {
                                cArr[((i55 + i48) - i57) - 1] = (char) ((j4 % 10) + 48);
                                j4 /= 10;
                                i7++;
                            }
                        } else {
                            int i58 = i45 + 1;
                            if (i58 >= i48) {
                                for (int i59 = 0; i59 < i48; i59++) {
                                    cArr[((i6 + i48) - i59) - 1] = (char) ((j4 % 10) + 48);
                                    j4 /= 10;
                                }
                                int i60 = i6 + i48;
                                while (i48 < i58) {
                                    i60++;
                                    cArr[i60] = '0';
                                    i48++;
                                }
                                int i61 = i60 + 1;
                                cArr[i60] = '.';
                                i7 = i61 + 1;
                                cArr[i61] = '0';
                            } else {
                                int i62 = i6 + 1;
                                for (int i63 = 0; i63 < i48; i63++) {
                                    if ((i48 - i63) - 1 == i45) {
                                        cArr[((i62 + i48) - i63) - 1] = '.';
                                        i62--;
                                    }
                                    cArr[((i62 + i48) - i63) - 1] = (char) ((j4 % 10) + 48);
                                    j4 /= 10;
                                }
                                i7 = i6 + i48 + 1;
                            }
                        }
                        return i7 - i2;
                    }
                }
            }
            return i10 - i2;
        }
        return i14 - i2;
    }
}
