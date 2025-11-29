package com.ali.auth.third.ui.support;

import android.app.Activity;
import android.content.Intent;
import android.webkit.WebView;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface ActivityResultHandler {
    public static final int CALLBACK_CONTEXT = 1;
    public static final String REQUEST_CODE_KEY = "requestCodeKey";
    public static final int TAE_SDK_ACTIVITY = 2;

    /* renamed from: ًًٌٌٌٌٌٍٍُُِّٜٟٕٖٜٜٟٜٖٟٟٚٓ٘ٔٛٛٝ٘ٗٙٝٞ٘ٞٔٓ  reason: not valid java name and contains not printable characters */
    private static int m466(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-182029763);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌََََِّّْْٟٟٟٕٕٕٞٞٙٓٔٛٗٗٙٞٓ٘ٗٚٚٔ٘٘ٛٚ  reason: not valid java name and contains not printable characters */
    private static String m467(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18035));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1001));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39105));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void onActivityResult(int i2, int i3, int i4, Intent intent, Activity activity, Map<Class<?>, Object> map, WebView webView);
}
