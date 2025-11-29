package com.ali.auth.third.ui.support;

import android.app.Activity;
import android.content.Intent;
import android.webkit.WebView;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.ui.webview.BaseWebViewActivity;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class BaseActivityResultHandler implements ActivityResultHandler {
    /* renamed from: ًٌٌٌَََُُُِّْْٕٜٜٕٖٕٜٜٟٟٖ٘ٔٗٞٚٔٙٞٙٛ٘ٝٔٔ٘  reason: not valid java name and contains not printable characters */
    private static int m468(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1964029436;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍٍَُُُِِِِْْْٜٕٕٜٖٙٛٚٞٙٓٙٔٚٓٞٗٗٝٓٔٔ  reason: not valid java name and contains not printable characters */
    private static String m469(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38177));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30337));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14054));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.ui.support.ActivityResultHandler
    public void onActivityResult(int i2, int i3, int i4, Intent intent, Activity activity, Map<Class<?>, Object> map, WebView webView) {
        String str;
        if (i2 == 1) {
            onCallbackContext(i3, i4, intent, activity, map, webView);
            return;
        }
        String intern = m469("镒相㚕ﾋ镄盬").intern();
        if (i2 != 2) {
            str = m469("镴盯㚔ﾚ镂目㚁ﾑ镈盻㚃ﾛ锁盲㚉ﾊ镓盢㚃\uffdf").intern() + i2;
        } else if (activity instanceof BaseWebViewActivity) {
            onTaeSDKActivity(i3, i4, intent, (BaseWebViewActivity) activity, map, webView);
            return;
        } else {
            str = m469("镮盯㚧ﾜ镕盨㚐ﾖ镕相㚴ﾚ镒直㚊ﾋ锁盨㚕\uffdf镈盯㚐ﾐ镊盤㚂\uffdf镇盳㚉ﾒ锁直㚈ﾌ镔盱㚖ﾐ镓盵㚃ﾛ锁盠㚅ﾋ镈盷㚏ﾋ镘皡㚒ﾆ镑盤㛆").intern() + activity.getClass().getName();
        }
        SDKLogger.e(intern, str);
    }

    protected abstract void onCallbackContext(int i2, int i3, Intent intent, Activity activity, Map<Class<?>, Object> map, WebView webView);

    protected abstract void onTaeSDKActivity(int i2, int i3, Intent intent, BaseWebViewActivity baseWebViewActivity, Map<Class<?>, Object> map, WebView webView);
}
