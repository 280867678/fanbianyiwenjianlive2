package com.ali.auth.third.login;

import android.app.Activity;
import com.ali.auth.third.core.WebViewProxy;
import com.ali.auth.third.core.callback.CommonCallback;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.login.callback.LogoutCallback;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface LoginService {
    public static final String TAG = "login";

    /* renamed from: ًٌٌٌٌٍٍٍُُِّّْْْْْٕٖٟٕٕٟٖٓٞٞٚٙٗٙٗ٘ٚٝٚٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m242(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 685194576;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍَُُِِّّْْْٟٖٟٖٖٜٖٕٟٚ٘ٝٔٓٚٝٔٙٙٔٓ٘ٗٞٞٓٓ  reason: not valid java name and contains not printable characters */
    private static String m243(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29790));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53208));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29376));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void auth(Activity activity, LoginCallback loginCallback);

    void auth(LoginCallback loginCallback);

    void autoLogin(LoginCallback loginCallback);

    boolean checkSessionValid();

    void clear();

    Session getSession();

    boolean isLoginUrl(String str);

    boolean isLogoutUrl(String str);

    void loginBySsoToken(String str, LoginCallback loginCallback);

    void logout(Activity activity, LogoutCallback logoutCallback);

    void logout(LogoutCallback logoutCallback);

    void refreshCookie(CommonCallback commonCallback);

    void setLoginCallback(LoginCallback loginCallback);

    void setWebViewProxy(WebViewProxy webViewProxy);

    void showQrCodeLogin(Map<String, String> map, LoginCallback loginCallback);
}
