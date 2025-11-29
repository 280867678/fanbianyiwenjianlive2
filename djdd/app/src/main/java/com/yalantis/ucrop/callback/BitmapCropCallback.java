package com.yalantis.ucrop.callback;

import a.b.a.g0;
import android.net.Uri;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface BitmapCropCallback {
    /* renamed from: ًًٌٌٍَِِّْٕٟٕٖٟٟٜٕٜ٘ٓٛٙٗٛٗٝٓ٘ٝٙٗٛٝٓٞٛٝٙٙ  reason: not valid java name and contains not printable characters */
    private static String m5272(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12904));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18536));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28188));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍُُُِِِّّْْٟٟٕٟٜٕٟٖٟٖٕ٘٘ٚٓٚٛ٘ٗٓٚٙٔٚٝ  reason: not valid java name and contains not printable characters */
    private static int m5273(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-177756119);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void onBitmapCropped(@g0 Uri uri, int i2, int i3, int i4, int i5);

    void onCropFailure(@g0 Throwable th);
}
