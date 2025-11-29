package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.w;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: JsBridgeUtils.java */
/* loaded from: classes.dex */
public class p {
    public static void a(Uri uri, w wVar) {
        if (wVar != null && wVar.a(uri)) {
            try {
                wVar.b(uri);
            } catch (Exception e2) {
                s.d(m2504("璂㼀\u0f6dﾩ璼㼀ླྀ").intern(), m2504("璁㼱ཎﾑ璱㼗འﾖ璱㼪\u0f6dﾕ瓵㼍\u0f6eﾑ璱㼉ཪﾪ璧㼌༯ﾚ璭㼆ཪﾏ璡㼌འﾑ瓯㽅").intern() + e2);
            }
        }
    }

    /* renamed from: ًًٌٌٍٍََُُِِِِِِّْْٕٜٟٕٕٜٟٓٔٚٓٓٞٞٚ٘٘ٛٗٓٓ  reason: not valid java name and contains not printable characters */
    private static int m2503(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1346117861);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَُُِِّّْْٖٜٜٕٜٖٕٛ٘ٝٙٞٔٗٓٗٝٝٛٝٞٓٚٓٔٔٙ  reason: not valid java name and contains not printable characters */
    private static String m2504(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29909));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16229));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3855));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(WebView webView, int i2) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + m2504("瓵㼊ཿﾚ璻㼺ཡﾚ璢㼖").intern() + m2504("瓵㼊ཿﾚ璻㼺ཡﾚ璢㼖ཐﾊ璊㼖༠").intern() + i2;
    }
}
