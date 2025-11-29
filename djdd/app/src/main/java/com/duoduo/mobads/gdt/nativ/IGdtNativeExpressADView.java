package com.duoduo.mobads.gdt.nativ;

import android.view.View;
import com.duoduo.mobads.gdt.IGdtAdData;
import com.duoduo.mobads.gdt.a;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface IGdtNativeExpressADView {
    /* renamed from: ٌٌٌٍٍٍٍَََُُِِّّْْٕٖٖٖٕٕٕٜٜٟٟٕٗٔٞٚٚٓٚٔٞٙ  reason: not valid java name and contains not printable characters */
    private static int m3039(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-326979884);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍَََُُِِِِّّّْْٟٕٖٕٖٕٟٖٔٔٞٔٓٔٛٞٔٛٙ  reason: not valid java name and contains not printable characters */
    private static String m3040(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63773));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45737));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38055));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void destroy();

    View getAdView();

    IGdtAdData getBoundData();

    void render();

    void setAdSize(a aVar);

    void setMediaListener(IGdtNativeExpressMediaListener iGdtNativeExpressMediaListener);
}
