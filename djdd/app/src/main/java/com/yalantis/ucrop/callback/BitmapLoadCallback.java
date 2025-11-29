package com.yalantis.ucrop.callback;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.model.ExifInfo;

/* loaded from: classes.dex */
public interface BitmapLoadCallback {
    /* renamed from: ًٌٌَُُِّّّْْْٟٜٖٕ٘ٗٚٗٞٞٔٞٙٝٞٚٚٗ٘ٙٙٝٓٝٝ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m5274(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2046376528;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًًًٌٌٌٍَََُُِّْْٖٜٟٜٖٟٙٞٗٚٞٗٞٙٙٝٙٛٙٚ  reason: not valid java name and contains not printable characters */
    private static String m5275(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33008));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24832));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24060));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void onBitmapLoaded(@g0 Bitmap bitmap, @g0 ExifInfo exifInfo, @g0 String str, @h0 String str2);

    void onFailure(@g0 Exception exc);
}
