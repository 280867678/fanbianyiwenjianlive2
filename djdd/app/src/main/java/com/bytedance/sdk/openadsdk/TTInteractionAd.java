package com.bytedance.sdk.openadsdk;

import a.b.a.d0;
import android.app.Activity;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface TTInteractionAd {

    /* loaded from: classes.dex */
    public interface AdInteractionListener {
        /* renamed from: ًٍٍٍََُُِِِّّْْْْْْْٕٟٜٟٟٕٜٜٖٟٔٞ٘ٝٔٛٝٛٓ٘  reason: not valid java name and contains not printable characters */
        private static int m877(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-380604015);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍٍََُِّْْْٜٕٟٜٕٟٝٞ٘ٙٗٞٙٔٝٝٗٗ٘٘ٗٝٓ٘  reason: not valid java name and contains not printable characters */
        private static String m878(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42224));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46137));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9001));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onAdClicked();

        void onAdDismiss();

        void onAdShow();
    }

    /* renamed from: ًًٍٍٍٍَََََُْْْٖٟٜٜٟٓٞٞٝٗٚٗٗٛٞ٘ٓ٘ٛٞٙٛٔ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m875(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61691));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53249));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4622));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍٍََُُُُِِِّّٕٟٜٜٖٖٕٖٟٜٜٗٝٓٙٗٛٗ٘ٛ٘ٔٔٓ  reason: not valid java name and contains not printable characters */
    private static int m876(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1432537649;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    int getInteractionType();

    Map<String, Object> getMediaExtraInfo();

    void setAdInteractionListener(AdInteractionListener adInteractionListener);

    void setDownloadListener(TTAppDownloadListener tTAppDownloadListener);

    @d0
    void showInteractionAd(Activity activity);
}
