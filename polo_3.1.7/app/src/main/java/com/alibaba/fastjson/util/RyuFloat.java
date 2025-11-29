package com.alibaba.fastjson.util;

import com.alibaba.fastjson.asm.Label;
import com.bumptech.glide.integration.webp.decoder.WebpDownsampler;

/* loaded from: classes.dex */
public final class RyuFloat {
    public static final int[][] POW5_SPLIT = {new int[]{Label.FORWARD_REFERENCE_TYPE_WIDE, 0}, new int[]{671088640, 0}, new int[]{838860800, 0}, new int[]{1048576000, 0}, new int[]{655360000, 0}, new int[]{819200000, 0}, new int[]{1024000000, 0}, new int[]{640000000, 0}, new int[]{800000000, 0}, new int[]{WebpDownsampler.DENSITY_PRECISION_MULTIPLIER, 0}, new int[]{625000000, 0}, new int[]{781250000, 0}, new int[]{976562500, 0}, new int[]{610351562, AntiCollisionHashMap.MAXIMUM_CAPACITY}, new int[]{762939453, Label.FORWARD_REFERENCE_TYPE_SHORT}, new int[]{953674316, 872415232}, new int[]{596046447, 1619001344}, new int[]{745058059, 1486880768}, new int[]{931322574, 1321730048}, new int[]{582076609, 289210368}, new int[]{727595761, 898383872}, new int[]{909494701, 1659850752}, new int[]{568434188, 1305842176}, new int[]{710542735, 1632302720}, new int[]{888178419, 1503507488}, new int[]{555111512, 671256724}, new int[]{693889390, 839070905}, new int[]{867361737, 2122580455}, new int[]{542101086, 521306416}, new int[]{677626357, 1725374844}, new int[]{847032947, 546105819}, new int[]{1058791184, 145761362}, new int[]{661744490, 91100851}, new int[]{827180612, 1187617888}, new int[]{1033975765, 1484522360}, new int[]{646234853, 1196261931}, new int[]{807793566, 2032198326}, new int[]{1009741958, 1466506084}, new int[]{631088724, 379695390}, new int[]{788860905, 474619238}, new int[]{986076131, 1130144959}, new int[]{616297582, 437905143}, new int[]{770371977, 1621123253}, new int[]{962964972, 415791331}, new int[]{601853107, 1333611405}, new int[]{752316384, 1130143345}, new int[]{940395480, 1412679181}};
    public static final int[][] POW5_INV_SPLIT = {new int[]{Label.FORWARD_REFERENCE_TYPE_SHORT, 1}, new int[]{214748364, 1717986919}, new int[]{171798691, 1803886265}, new int[]{137438953, 1013612282}, new int[]{219902325, 1192282922}, new int[]{175921860, 953826338}, new int[]{140737488, 763061070}, new int[]{225179981, 791400982}, new int[]{180143985, 203624056}, new int[]{144115188, 162899245}, new int[]{230584300, 1978625710}, new int[]{184467440, 1582900568}, new int[]{147573952, 1266320455}, new int[]{236118324, 308125809}, new int[]{188894659, 675997377}, new int[]{151115727, 970294631}, new int[]{241785163, 1981968139}, new int[]{193428131, 297084323}, new int[]{154742504, 1955654377}, new int[]{247588007, 1840556814}, new int[]{198070406, 613451992}, new int[]{158456325, 61264864}, new int[]{253530120, 98023782}, new int[]{202824096, 78419026}, new int[]{162259276, 1780722139}, new int[]{259614842, 1990161963}, new int[]{207691874, 733136111}, new int[]{166153499, 1016005619}, new int[]{265845599, 337118801}, new int[]{212676479, 699191770}, new int[]{170141183, 988850146}};

    public static String toString(float f2) {
        char[] cArr = new char[15];
        return new String(cArr, 0, toString(f2, cArr, 0));
    }

    public static int toString(float f2, char[] cArr, int i2) {
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (Float.isNaN(f2)) {
            int i16 = i2 + 1;
            cArr[i2] = 'N';
            int i17 = i16 + 1;
            cArr[i16] = 'a';
            i15 = i17 + 1;
            cArr[i17] = 'N';
        } else {
            if (f2 == Float.POSITIVE_INFINITY) {
                int i18 = i2 + 1;
                cArr[i2] = 'I';
                int i19 = i18 + 1;
                cArr[i18] = 'n';
                int i20 = i19 + 1;
                cArr[i19] = 'f';
                int i21 = i20 + 1;
                cArr[i20] = 'i';
                int i22 = i21 + 1;
                cArr[i21] = 'n';
                int i23 = i22 + 1;
                cArr[i22] = 'i';
                int i24 = i23 + 1;
                cArr[i23] = 't';
                i14 = i24 + 1;
                cArr[i24] = 'y';
            } else if (f2 == Float.NEGATIVE_INFINITY) {
                int i25 = i2 + 1;
                cArr[i2] = '-';
                int i26 = i25 + 1;
                cArr[i25] = 'I';
                int i27 = i26 + 1;
                cArr[i26] = 'n';
                int i28 = i27 + 1;
                cArr[i27] = 'f';
                int i29 = i28 + 1;
                cArr[i28] = 'i';
                int i30 = i29 + 1;
                cArr[i29] = 'n';
                int i31 = i30 + 1;
                cArr[i30] = 'i';
                int i32 = i31 + 1;
                cArr[i31] = 't';
                i15 = i32 + 1;
                cArr[i32] = 'y';
            } else {
                int floatToIntBits = Float.floatToIntBits(f2);
                if (floatToIntBits == 0) {
                    int i33 = i2 + 1;
                    cArr[i2] = '0';
                    int i34 = i33 + 1;
                    cArr[i33] = '.';
                    i15 = i34 + 1;
                    cArr[i34] = '0';
                } else if (floatToIntBits == Integer.MIN_VALUE) {
                    int i35 = i2 + 1;
                    cArr[i2] = '-';
                    int i36 = i35 + 1;
                    cArr[i35] = '0';
                    int i37 = i36 + 1;
                    cArr[i36] = '.';
                    i14 = i37 + 1;
                    cArr[i37] = '0';
                } else {
                    int i38 = (floatToIntBits >> 23) & 255;
                    int i39 = 8388607 & floatToIntBits;
                    if (i38 == 0) {
                        i3 = -149;
                    } else {
                        i3 = (i38 - 127) - 23;
                        i39 |= 8388608;
                    }
                    boolean z5 = floatToIntBits < 0;
                    boolean z6 = (i39 & 1) == 0;
                    int i40 = i39 * 4;
                    int i41 = i40 + 2;
                    int i42 = i40 - ((((long) i39) != 8388608 || i38 <= 1) ? 2 : 1);
                    int i43 = i3 - 2;
                    if (i43 >= 0) {
                        i7 = (int) ((i43 * 3010299) / 10000000);
                        int i44 = i7 == 0 ? 1 : (int) ((((i7 * 23219280) + 10000000) - 1) / 10000000);
                        int i45 = (-i43) + i7;
                        int[][] iArr = POW5_INV_SPLIT;
                        long j = iArr[i7][0];
                        long j2 = iArr[i7][1];
                        long j3 = i40;
                        int i46 = (((i44 + 59) - 1) + i45) - 31;
                        i5 = (int) (((j3 * j) + ((j3 * j2) >> 31)) >> i46);
                        long j4 = i41;
                        i4 = (int) (((j4 * j) + ((j4 * j2) >> 31)) >> i46);
                        int i47 = i40;
                        long j5 = i42;
                        i8 = (int) (((j * j5) + ((j5 * j2) >> 31)) >> i46);
                        if (i7 == 0 || (i4 - 1) / 10 > i8 / 10) {
                            i6 = 0;
                        } else {
                            int i48 = i7 - 1;
                            int i49 = (i45 - 1) + (((i48 == 0 ? 1 : (int) ((((i48 * 23219280) + 10000000) - 1) / 10000000)) + 59) - 1);
                            int[][] iArr2 = POW5_INV_SPLIT;
                            i6 = (int) ((((iArr2[i48][0] * j3) + ((j3 * iArr2[i48][1]) >> 31)) >> (i49 - 31)) % 10);
                        }
                        int i50 = 0;
                        while (i41 > 0 && i41 % 5 == 0) {
                            i41 /= 5;
                            i50++;
                        }
                        int i51 = 0;
                        while (i47 > 0 && i47 % 5 == 0) {
                            i47 /= 5;
                            i51++;
                        }
                        int i52 = 0;
                        while (i42 > 0 && i42 % 5 == 0) {
                            i42 /= 5;
                            i52++;
                        }
                        z4 = i50 >= i7;
                        z3 = i51 >= i7;
                        z2 = i52 >= i7;
                        z = z6;
                    } else {
                        int i53 = -i43;
                        int i54 = (int) ((i53 * 6989700) / 10000000);
                        int i55 = i53 - i54;
                        int[][] iArr3 = POW5_SPLIT;
                        long j6 = iArr3[i55][0];
                        long j7 = iArr3[i55][1];
                        int i56 = (i54 - ((i55 == 0 ? 1 : (int) ((((i55 * 23219280) + 10000000) - 1) / 10000000)) - 61)) - 31;
                        long j8 = i40;
                        z = z6;
                        i5 = (int) (((j8 * j6) + ((j8 * j7) >> 31)) >> i56);
                        long j9 = i41;
                        int i57 = (int) (((j9 * j6) + ((j9 * j7) >> 31)) >> i56);
                        long j10 = i42;
                        i8 = (int) (((j6 * j10) + ((j10 * j7) >> 31)) >> i56);
                        if (i54 == 0 || (i57 - 1) / 10 > i8 / 10) {
                            i6 = 0;
                        } else {
                            int[][] iArr4 = POW5_SPLIT;
                            i6 = (int) ((((iArr4[i13][0] * j8) + ((j8 * iArr4[i13][1]) >> 31)) >> (((i54 - 1) - ((i55 + 1 == 0 ? 1 : (int) ((((i13 * 23219280) + 10000000) - 1) / 10000000)) - 61)) - 31)) % 10);
                        }
                        i7 = i54 + i43;
                        z4 = 1 >= i54;
                        z3 = i54 < 23 && (i40 & ((1 << (i54 + (-1))) - 1)) == 0;
                        z2 = (i42 % 2 == 1 ? 0 : 1) >= i54;
                        i4 = i57;
                    }
                    int i58 = 10;
                    int i59 = WebpDownsampler.DENSITY_PRECISION_MULTIPLIER;
                    while (i58 > 0 && i4 < i59) {
                        i59 /= 10;
                        i58--;
                    }
                    int i60 = (i7 + i58) - 1;
                    boolean z7 = i60 < -3 || i60 >= 7;
                    if (z4 && !z) {
                        i4--;
                    }
                    int i61 = 0;
                    while (true) {
                        int i62 = i4 / 10;
                        int i63 = i8 / 10;
                        if (i62 <= i63 || (i4 < 100 && z7)) {
                            break;
                        }
                        z2 &= i8 % 10 == 0;
                        i6 = i5 % 10;
                        i5 /= 10;
                        i61++;
                        i4 = i62;
                        i8 = i63;
                    }
                    if (z2 && z) {
                        while (i8 % 10 == 0 && (i4 >= 100 || !z7)) {
                            i4 /= 10;
                            i6 = i5 % 10;
                            i5 /= 10;
                            i8 /= 10;
                            i61++;
                        }
                    }
                    if (z3 && i6 == 5 && i5 % 2 == 0) {
                        i6 = 4;
                    }
                    int i64 = i5 + (((i5 != i8 || (z2 && z)) && i6 < 5) ? 0 : 1);
                    int i65 = i58 - i61;
                    if (z5) {
                        i9 = i2 + 1;
                        cArr[i2] = '-';
                    } else {
                        i9 = i2;
                    }
                    if (z7) {
                        for (int i66 = 0; i66 < i65 - 1; i66++) {
                            int i67 = i64 % 10;
                            i64 /= 10;
                            cArr[(i9 + i65) - i66] = (char) (i67 + 48);
                        }
                        cArr[i9] = (char) ((i64 % 10) + 48);
                        cArr[i9 + 1] = '.';
                        int i68 = i9 + i65 + 1;
                        if (i65 == 1) {
                            i68++;
                            cArr[i68] = '0';
                        }
                        int i69 = i68 + 1;
                        cArr[i68] = 'E';
                        if (i60 < 0) {
                            i11 = i69 + 1;
                            cArr[i69] = '-';
                            i60 = -i60;
                        } else {
                            i11 = i69;
                        }
                        if (i60 >= 10) {
                            i11++;
                            i12 = 48;
                            cArr[i11] = (char) ((i60 / 10) + 48);
                        } else {
                            i12 = 48;
                        }
                        i10 = i11 + 1;
                        cArr[i11] = (char) ((i60 % 10) + i12);
                    } else {
                        int i70 = 48;
                        if (i60 < 0) {
                            int i71 = i9 + 1;
                            cArr[i9] = '0';
                            int i72 = i71 + 1;
                            cArr[i71] = '.';
                            for (int i73 = -1; i73 > i60; i73--) {
                                i72++;
                                cArr[i72] = '0';
                            }
                            int i74 = i72;
                            int i75 = 0;
                            while (i75 < i65) {
                                cArr[((i72 + i65) - i75) - 1] = (char) ((i64 % 10) + i70);
                                i64 /= 10;
                                i74++;
                                i75++;
                                i70 = 48;
                            }
                            i10 = i74;
                        } else {
                            int i76 = i60 + 1;
                            if (i76 >= i65) {
                                for (int i77 = 0; i77 < i65; i77++) {
                                    cArr[((i9 + i65) - i77) - 1] = (char) ((i64 % 10) + 48);
                                    i64 /= 10;
                                }
                                int i78 = i9 + i65;
                                while (i65 < i76) {
                                    i78++;
                                    cArr[i78] = '0';
                                    i65++;
                                }
                                int i79 = i78 + 1;
                                cArr[i78] = '.';
                                i10 = i79 + 1;
                                cArr[i79] = '0';
                            } else {
                                int i80 = i9 + 1;
                                for (int i81 = 0; i81 < i65; i81++) {
                                    if ((i65 - i81) - 1 == i60) {
                                        cArr[((i80 + i65) - i81) - 1] = '.';
                                        i80--;
                                    }
                                    cArr[((i80 + i65) - i81) - 1] = (char) ((i64 % 10) + 48);
                                    i64 /= 10;
                                }
                                i10 = i9 + i65 + 1;
                            }
                        }
                    }
                    return i10 - i2;
                }
            }
            return i14 - i2;
        }
        return i15 - i2;
    }
}
