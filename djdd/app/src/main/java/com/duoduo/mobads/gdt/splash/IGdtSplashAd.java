package com.duoduo.mobads.gdt.splash;

import android.view.ViewGroup;
import com.duoduo.mobads.gdt.g.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface IGdtSplashAd {
    /* renamed from: ًًٌٌٌٍٍُِِِّّّْٜٖٜٟٕٕٕٜٜٜٗ٘ٛٚٓٗٙٝٚٔٝٚٚٙٔ  reason: not valid java name and contains not printable characters */
    private static String m3051(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36834));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56425));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11376));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍَُُِّّْْْْْٕٖٖٖٖٖٕٜٕٕٔٞٙٚٔٝٙٗٛٚٝٗٓ  reason: not valid java name and contains not printable characters */
    private static int m3052(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1328421982;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void fetchAndShowIn(ViewGroup viewGroup);

    Map getExt();

    void preLoad();

    void setLoadAdParams(b bVar);
}
