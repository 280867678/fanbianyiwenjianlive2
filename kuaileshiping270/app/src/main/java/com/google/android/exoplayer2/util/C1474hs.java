package com.google.android.exoplayer2.util;

import android.graphics.Bitmap;
import java.lang.reflect.Array;

/* renamed from: com.google.android.exoplayer2.util.hs */
/* loaded from: classes5.dex */
public class C1474hs {
    public static Bitmap OooO00o(Bitmap bitmap, int i, boolean z) {
        int[] iArr;
        int i2 = i;
        Bitmap copy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i2 < 1) {
            return null;
        }
        int width = copy.getWidth();
        int height = copy.getHeight();
        int i3 = width * height;
        int[] iArr2 = new int[i3];
        copy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i4 = width - 1;
        int i5 = height - 1;
        int i6 = i2 + i2 + 1;
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[i3];
        int[] iArr5 = new int[i3];
        int[] iArr6 = new int[Math.max(width, height)];
        int i7 = (i6 + 1) >> 1;
        int i8 = i7 * i7;
        int i9 = i8 * 256;
        int[] iArr7 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr7[i10] = i10 / i8;
        }
        int[][] iArr8 = (int[][]) Array.newInstance(int.class, i6, 3);
        int i11 = i2 + 1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < height) {
            copy = copy;
            height = height;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = -i2; i24 <= i2; i24++) {
                i5 = i5;
                iArr6 = iArr6;
                int i25 = iArr2[i13 + Math.min(i4, Math.max(i24, 0))];
                int[] iArr9 = iArr8[i24 + i2];
                iArr9[0] = (i25 & 16711680) >> 16;
                iArr9[1] = (i25 & 65280) >> 8;
                iArr9[2] = i25 & 255;
                int abs = i11 - Math.abs(i24);
                i23 += iArr9[0] * abs;
                i15 += iArr9[1] * abs;
                i16 += iArr9[2] * abs;
                if (i24 > 0) {
                    i20 += iArr9[0];
                    i21 += iArr9[1];
                    i22 += iArr9[2];
                } else {
                    i17 += iArr9[0];
                    i18 += iArr9[1];
                    i19 += iArr9[2];
                }
            }
            i5 = i5;
            int[] iArr10 = iArr6;
            int i26 = i2;
            int i27 = i23;
            int i28 = 0;
            while (i28 < width) {
                iArr3[i13] = iArr7[i27];
                iArr4[i13] = iArr7[i15];
                iArr5[i13] = iArr7[i16];
                int i29 = i27 - i17;
                int i30 = i15 - i18;
                int i31 = i16 - i19;
                int[] iArr11 = iArr8[((i26 - i2) + i6) % i6];
                int i32 = i17 - iArr11[0];
                int i33 = i18 - iArr11[1];
                int i34 = i19 - iArr11[2];
                if (i12 == 0) {
                    iArr = iArr7;
                    iArr10[i28] = Math.min(i28 + i2 + 1, i4);
                } else {
                    iArr = iArr7;
                }
                int i35 = iArr2[i14 + iArr10[i28]];
                iArr11[0] = (i35 & 16711680) >> 16;
                iArr11[1] = (i35 & 65280) >> 8;
                iArr11[2] = i35 & 255;
                int i36 = i20 + iArr11[0];
                int i37 = i21 + iArr11[1];
                int i38 = i22 + iArr11[2];
                i27 = i29 + i36;
                i15 = i30 + i37;
                i16 = i31 + i38;
                i26 = (i26 + 1) % i6;
                int[] iArr12 = iArr8[i26 % i6];
                i17 = i32 + iArr12[0];
                i18 = i33 + iArr12[1];
                i19 = i34 + iArr12[2];
                i20 = i36 - iArr12[0];
                i21 = i37 - iArr12[1];
                i22 = i38 - iArr12[2];
                i13++;
                i28++;
                iArr7 = iArr;
            }
            i14 += width;
            i12++;
            iArr6 = iArr10;
        }
        Bitmap bitmap2 = copy;
        int i39 = i5;
        int[] iArr13 = iArr6;
        int i40 = height;
        int[] iArr14 = iArr7;
        int i41 = 0;
        while (i41 < width) {
            int i42 = -i2;
            int i43 = i42 * width;
            int i44 = i6;
            int[] iArr15 = iArr2;
            int i45 = 0;
            int i46 = 0;
            int i47 = 0;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            int i52 = i42;
            int i53 = 0;
            int i54 = 0;
            while (i52 <= i2) {
                int i55 = width;
                int max = Math.max(0, i43) + i41;
                int[] iArr16 = iArr8[i52 + i2];
                iArr16[0] = iArr3[max];
                iArr16[1] = iArr4[max];
                iArr16[2] = iArr5[max];
                int abs2 = i11 - Math.abs(i52);
                i53 += iArr3[max] * abs2;
                i54 += iArr4[max] * abs2;
                i45 += iArr5[max] * abs2;
                if (i52 > 0) {
                    i49 += iArr16[0];
                    i50 += iArr16[1];
                    i51 += iArr16[2];
                } else {
                    i46 += iArr16[0];
                    i47 += iArr16[1];
                    i48 += iArr16[2];
                }
                int i56 = i39;
                if (i52 < i56) {
                    i43 += i55;
                }
                i52++;
                i39 = i56;
                width = i55;
            }
            int i57 = width;
            int i58 = i39;
            int i59 = i2;
            int i60 = i41;
            int i61 = i54;
            int i62 = i40;
            int i63 = i53;
            int i64 = 0;
            while (i64 < i62) {
                iArr15[i60] = (iArr15[i60] & (-16777216)) | (iArr14[i63] << 16) | (iArr14[i61] << 8) | iArr14[i45];
                int i65 = i63 - i46;
                int i66 = i61 - i47;
                int i67 = i45 - i48;
                int[] iArr17 = iArr8[((i59 - i2) + i44) % i44];
                int i68 = i46 - iArr17[0];
                int i69 = i47 - iArr17[1];
                int i70 = i48 - iArr17[2];
                if (i41 == 0) {
                    iArr13[i64] = Math.min(i64 + i11, i58) * i57;
                }
                int i71 = iArr13[i64] + i41;
                iArr17[0] = iArr3[i71];
                iArr17[1] = iArr4[i71];
                iArr17[2] = iArr5[i71];
                int i72 = i49 + iArr17[0];
                int i73 = i50 + iArr17[1];
                int i74 = i51 + iArr17[2];
                i63 = i65 + i72;
                i61 = i66 + i73;
                i45 = i67 + i74;
                i59 = (i59 + 1) % i44;
                int[] iArr18 = iArr8[i59];
                i46 = i68 + iArr18[0];
                i47 = i69 + iArr18[1];
                i48 = i70 + iArr18[2];
                i49 = i72 - iArr18[0];
                i50 = i73 - iArr18[1];
                i51 = i74 - iArr18[2];
                i60 += i57;
                i64++;
                i2 = i;
            }
            i41++;
            i2 = i;
            i39 = i58;
            i40 = i62;
            i6 = i44;
            iArr2 = iArr15;
            width = i57;
        }
        int i75 = width;
        bitmap2.setPixels(iArr2, 0, i75, 0, 0, i75, i40);
        return bitmap2;
    }
}
