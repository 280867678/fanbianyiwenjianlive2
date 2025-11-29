package com.duoduo.mobads.gdt.nativ;

import com.duoduo.mobads.gdt.IGdtAdError;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* loaded from: classes.dex */
public interface IGdtNativeExpressADListener {
    /* renamed from: ًًًٌٌٍٍٍَُِّّْْْٟٜٕٕٔ٘ٓٔٔٗٗٝٚٙٞٔ٘ٝٓٚٛٞٚٞ  reason: not valid java name and contains not printable characters */
    private static int m3037(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-621435945);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍٍََُُِِِّْٟٖٖٕٟٟٜٟٕٟٖٖٙ٘ٚٝٔٔٔٛ٘ٔٛٙ  reason: not valid java name and contains not printable characters */
    private static String m3038(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20622));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10270));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32074));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void onADClicked(IGdtNativeExpressADView iGdtNativeExpressADView);

    void onADCloseOverlay(IGdtNativeExpressADView iGdtNativeExpressADView);

    void onADClosed(IGdtNativeExpressADView iGdtNativeExpressADView);

    void onADExposure(IGdtNativeExpressADView iGdtNativeExpressADView);

    void onADLeftApplication(IGdtNativeExpressADView iGdtNativeExpressADView);

    void onADLoaded(List<IGdtNativeExpressADView> list);

    void onADOpenOverlay(IGdtNativeExpressADView iGdtNativeExpressADView);

    void onNoAD(IGdtAdError iGdtAdError);

    void onRenderFail(IGdtNativeExpressADView iGdtNativeExpressADView);

    void onRenderSuccess(IGdtNativeExpressADView iGdtNativeExpressADView);
}
