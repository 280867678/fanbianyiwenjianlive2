package com.alibaba.fastjson.util;

import com.alibaba.fastjson.asm.Label;
import com.bumptech.glide.integration.webp.decoder.WebpDownsampler;

/* loaded from: classes.dex */
public final class RyuFloat {
    public static final int[][] POW5_SPLIT = {new int[]{Label.FORWARD_REFERENCE_TYPE_WIDE, 0}, new int[]{671088640, 0}, new int[]{838860800, 0}, new int[]{1048576000, 0}, new int[]{655360000, 0}, new int[]{819200000, 0}, new int[]{1024000000, 0}, new int[]{640000000, 0}, new int[]{800000000, 0}, new int[]{WebpDownsampler.DENSITY_PRECISION_MULTIPLIER, 0}, new int[]{625000000, 0}, new int[]{781250000, 0}, new int[]{976562500, 0}, new int[]{610351562, AntiCollisionHashMap.MAXIMUM_CAPACITY}, new int[]{762939453, Label.FORWARD_REFERENCE_TYPE_SHORT}, new int[]{953674316, 872415232}, new int[]{596046447, 1619001344}, new int[]{745058059, 1486880768}, new int[]{931322574, 1321730048}, new int[]{582076609, 289210368}, new int[]{727595761, 898383872}, new int[]{909494701, 1659850752}, new int[]{568434188, 1305842176}, new int[]{710542735, 1632302720}, new int[]{888178419, 1503507488}, new int[]{555111512, 671256724}, new int[]{693889390, 839070905}, new int[]{867361737, 2122580455}, new int[]{542101086, 521306416}, new int[]{677626357, 1725374844}, new int[]{847032947, 546105819}, new int[]{1058791184, 145761362}, new int[]{661744490, 91100851}, new int[]{827180612, 1187617888}, new int[]{1033975765, 1484522360}, new int[]{646234853, 1196261931}, new int[]{807793566, 2032198326}, new int[]{1009741958, 1466506084}, new int[]{631088724, 379695390}, new int[]{788860905, 474619238}, new int[]{986076131, 1130144959}, new int[]{616297582, 437905143}, new int[]{770371977, 1621123253}, new int[]{962964972, 415791331}, new int[]{601853107, 1333611405}, new int[]{752316384, 1130143345}, new int[]{940395480, 1412679181}};
    public static final int[][] POW5_INV_SPLIT = {new int[]{Label.FORWARD_REFERENCE_TYPE_SHORT, 1}, new int[]{214748364, 1717986919}, new int[]{171798691, 1803886265}, new int[]{137438953, 1013612282}, new int[]{219902325, 1192282922}, new int[]{175921860, 953826338}, new int[]{140737488, 763061070}, new int[]{225179981, 791400982}, new int[]{180143985, 203624056}, new int[]{144115188, 162899245}, new int[]{230584300, 1978625710}, new int[]{184467440, 1582900568}, new int[]{147573952, 1266320455}, new int[]{236118324, 308125809}, new int[]{188894659, 675997377}, new int[]{151115727, 970294631}, new int[]{241785163, 1981968139}, new int[]{193428131, 297084323}, new int[]{154742504, 1955654377}, new int[]{247588007, 1840556814}, new int[]{198070406, 613451992}, new int[]{158456325, 61264864}, new int[]{253530120, 98023782}, new int[]{202824096, 78419026}, new int[]{162259276, 1780722139}, new int[]{259614842, 1990161963}, new int[]{207691874, 733136111}, new int[]{166153499, 1016005619}, new int[]{265845599, 337118801}, new int[]{212676479, 699191770}, new int[]{170141183, 988850146}};

    public static String toString(float f) {
        char[] cArr = new char[15];
        return new String(cArr, 0, toString(f, cArr, 0));
    }

    public static int toString(float f, char[] cArr, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if (Float.isNaN(f)) {
            int i15 = i + 1;
            cArr[i] = 'N';
            int i16 = i15 + 1;
            cArr[i15] = 'a';
            i14 = i16 + 1;
            cArr[i16] = 'N';
        } else {
            if (f == Float.POSITIVE_INFINITY) {
                int i17 = i + 1;
                cArr[i] = 'I';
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
                i13 = i23 + 1;
                cArr[i23] = 'y';
            } else if (f == Float.NEGATIVE_INFINITY) {
                int i24 = i + 1;
                cArr[i] = '-';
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
                int floatToIntBits = Float.floatToIntBits(f);
                if (floatToIntBits == 0) {
                    int i32 = i + 1;
                    cArr[i] = '0';
                    int i33 = i32 + 1;
                    cArr[i32] = '.';
                    i14 = i33 + 1;
                    cArr[i33] = '0';
                } else if (floatToIntBits == Integer.MIN_VALUE) {
                    int i34 = i + 1;
                    cArr[i] = '-';
                    int i35 = i34 + 1;
                    cArr[i34] = '0';
                    int i36 = i35 + 1;
                    cArr[i35] = '.';
                    i13 = i36 + 1;
                    cArr[i36] = '0';
                } else {
                    int i37 = (floatToIntBits >> 23) & 255;
                    int i38 = 8388607 & floatToIntBits;
                    if (i37 == 0) {
                        i2 = -149;
                    } else {
                        i2 = (i37 - 127) - 23;
                        i38 |= 8388608;
                    }
                    boolean z5 = floatToIntBits < 0;
                    boolean z6 = (i38 & 1) == 0;
                    int i39 = i38 * 4;
                    int i40 = i39 + 2;
                    int i41 = i39 - ((((long) i38) != 8388608 || i37 <= 1) ? 2 : 1);
                    int i42 = i2 - 2;
                    if (i42 >= 0) {
                        i6 = (int) ((i42 * 3010299) / 10000000);
                        int i43 = i6 == 0 ? 1 : (int) ((((i6 * 23219280) + 10000000) - 1) / 10000000);
                        int i44 = (-i42) + i6;
                        int[][] iArr = POW5_INV_SPLIT;
                        long j = iArr[i6][0];
                        long j2 = iArr[i6][1];
                        long j3 = i39;
                        int i45 = (((i43 + 59) - 1) + i44) - 31;
                        i4 = (int) (((j3 * j) + ((j3 * j2) >> 31)) >> i45);
                        long j4 = i40;
                        i3 = (int) (((j4 * j) + ((j4 * j2) >> 31)) >> i45);
                        int i46 = i39;
                        long j5 = i41;
                        i7 = (int) (((j * j5) + ((j5 * j2) >> 31)) >> i45);
                        if (i6 == 0 || (i3 - 1) / 10 > i7 / 10) {
                            i5 = 0;
                        } else {
                            int i47 = i6 - 1;
                            int i48 = (i44 - 1) + (((i47 == 0 ? 1 : (int) ((((i47 * 23219280) + 10000000) - 1) / 10000000)) + 59) - 1);
                            int[][] iArr2 = POW5_INV_SPLIT;
                            i5 = (int) ((((iArr2[i47][0] * j3) + ((j3 * iArr2[i47][1]) >> 31)) >> (i48 - 31)) % 10);
                        }
                        int i49 = 0;
                        while (i40 > 0 && i40 % 5 == 0) {
                            i40 /= 5;
                            i49++;
                        }
                        int i50 = 0;
                        while (i46 > 0 && i46 % 5 == 0) {
                            i46 /= 5;
                            i50++;
                        }
                        int i51 = 0;
                        while (i41 > 0 && i41 % 5 == 0) {
                            i41 /= 5;
                            i51++;
                        }
                        z4 = i49 >= i6;
                        z3 = i50 >= i6;
                        z2 = i51 >= i6;
                        z = z6;
                    } else {
                        int i52 = -i42;
                        int i53 = (int) ((i52 * 6989700) / 10000000);
                        int i54 = i52 - i53;
                        int[][] iArr3 = POW5_SPLIT;
                        long j6 = iArr3[i54][0];
                        long j7 = iArr3[i54][1];
                        int i55 = (i53 - ((i54 == 0 ? 1 : (int) ((((i54 * 23219280) + 10000000) - 1) / 10000000)) - 61)) - 31;
                        long j8 = i39;
                        z = z6;
                        i4 = (int) (((j8 * j6) + ((j8 * j7) >> 31)) >> i55);
                        long j9 = i40;
                        int i56 = (int) (((j9 * j6) + ((j9 * j7) >> 31)) >> i55);
                        long j10 = i41;
                        i7 = (int) (((j6 * j10) + ((j10 * j7) >> 31)) >> i55);
                        if (i53 == 0 || (i56 - 1) / 10 > i7 / 10) {
                            i5 = 0;
                        } else {
                            int[][] iArr4 = POW5_SPLIT;
                            i5 = (int) ((((iArr4[i12][0] * j8) + ((j8 * iArr4[i12][1]) >> 31)) >> (((i53 - 1) - ((i54 + 1 == 0 ? 1 : (int) ((((i12 * 23219280) + 10000000) - 1) / 10000000)) - 61)) - 31)) % 10);
                        }
                        i6 = i53 + i42;
                        z4 = 1 >= i53;
                        z3 = i53 < 23 && (i39 & ((1 << (i53 + (-1))) - 1)) == 0;
                        z2 = (i41 % 2 == 1 ? 0 : 1) >= i53;
                        i3 = i56;
                    }
                    int i57 = 10;
                    int i58 = WebpDownsampler.DENSITY_PRECISION_MULTIPLIER;
                    while (i57 > 0 && i3 < i58) {
                        i58 /= 10;
                        i57--;
                    }
                    int i59 = (i6 + i57) - 1;
                    boolean z7 = i59 < -3 || i59 >= 7;
                    if (z4 && !z) {
                        i3--;
                    }
                    int i60 = 0;
                    while (true) {
                        int i61 = i3 / 10;
                        int i62 = i7 / 10;
                        if (i61 <= i62 || (i3 < 100 && z7)) {
                            break;
                        }
                        z2 &= i7 % 10 == 0;
                        i5 = i4 % 10;
                        i4 /= 10;
                        i60++;
                        i3 = i61;
                        i7 = i62;
                    }
                    if (z2 && z) {
                        while (i7 % 10 == 0 && (i3 >= 100 || !z7)) {
                            i3 /= 10;
                            i5 = i4 % 10;
                            i4 /= 10;
                            i7 /= 10;
                            i60++;
                        }
                    }
                    if (z3 && i5 == 5 && i4 % 2 == 0) {
                        i5 = 4;
                    }
                    int i63 = i4 + (((i4 != i7 || (z2 && z)) && i5 < 5) ? 0 : 1);
                    int i64 = i57 - i60;
                    if (z5) {
                        i8 = i + 1;
                        cArr[i] = '-';
                    } else {
                        i8 = i;
                    }
                    if (z7) {
                        for (int i65 = 0; i65 < i64 - 1; i65++) {
                            int i66 = i63 % 10;
                            i63 /= 10;
                            cArr[(i8 + i64) - i65] = (char) (i66 + 48);
                        }
                        cArr[i8] = (char) ((i63 % 10) + 48);
                        cArr[i8 + 1] = '.';
                        int i67 = i8 + i64 + 1;
                        if (i64 == 1) {
                            i67++;
                            cArr[i67] = '0';
                        }
                        int i68 = i67 + 1;
                        cArr[i67] = 'E';
                        if (i59 < 0) {
                            i10 = i68 + 1;
                            cArr[i68] = '-';
                            i59 = -i59;
                        } else {
                            i10 = i68;
                        }
                        if (i59 >= 10) {
                            i10++;
                            i11 = 48;
                            cArr[i10] = (char) ((i59 / 10) + 48);
                        } else {
                            i11 = 48;
                        }
                        i9 = i10 + 1;
                        cArr[i10] = (char) ((i59 % 10) + i11);
                    } else {
                        int i69 = 48;
                        if (i59 < 0) {
                            int i70 = i8 + 1;
                            cArr[i8] = '0';
                            int i71 = i70 + 1;
                            cArr[i70] = '.';
                            for (int i72 = -1; i72 > i59; i72--) {
                                i71++;
                                cArr[i71] = '0';
                            }
                            int i73 = i71;
                            int i74 = 0;
                            while (i74 < i64) {
                                cArr[((i71 + i64) - i74) - 1] = (char) ((i63 % 10) + i69);
                                i63 /= 10;
                                i73++;
                                i74++;
                                i69 = 48;
                            }
                            i9 = i73;
                        } else {
                            int i75 = i59 + 1;
                            if (i75 >= i64) {
                                for (int i76 = 0; i76 < i64; i76++) {
                                    cArr[((i8 + i64) - i76) - 1] = (char) ((i63 % 10) + 48);
                                    i63 /= 10;
                                }
                                int i77 = i8 + i64;
                                while (i64 < i75) {
                                    i77++;
                                    cArr[i77] = '0';
                                    i64++;
                                }
                                int i78 = i77 + 1;
                                cArr[i77] = '.';
                                i9 = i78 + 1;
                                cArr[i78] = '0';
                            } else {
                                int i79 = i8 + 1;
                                for (int i80 = 0; i80 < i64; i80++) {
                                    if ((i64 - i80) - 1 == i59) {
                                        cArr[((i79 + i64) - i80) - 1] = '.';
                                        i79--;
                                    }
                                    cArr[((i79 + i64) - i80) - 1] = (char) ((i63 % 10) + 48);
                                    i63 /= 10;
                                }
                                i9 = i8 + i64 + 1;
                            }
                        }
                    }
                    return i9 - i;
                }
            }
            return i13 - i;
        }
        return i14 - i;
    }
}
