package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class Constants {
    public static final String ACTION_CONFIRMLOGIN = "mobile_confirm_login";
    public static final String ACTION_CONTINUELOGIN = "continueLogin";
    public static final String ACTION_QUIT = "quit";
    public static final String ACTION_RELOGIN = "relogin";
    public static final String ACTION_TRUSTLOGIN = "trustLogin";
    public static final String COOKIES = "cookies";
    public static final String COOKIE_SPLIT = "\u0005";
    public static final String H5_SCENE = "h5_scene";
    public static final String H5_TOKEN = "h5_token";
    public static final String ISV_SCOPE_FLAG = "$isv_scope$";
    public static final String KERNEL_NAME = "kernel";
    public static final String NATIVE_SCENE = "native_scene";
    public static final String NATIVE_TOKEN = "native_token";
    public static final String PARAM_HAVANA_IV_TOKEN = "havana_iv_token";
    public static final String PARAM_IV_TOKEN = "iv_token";
    public static final String PARAM_SCENE = "scene";
    public static final String PARAM_TOKEN = "token";
    public static final String PLUGIN_VENDOR_KEY = "plugin.vendor";
    public static final String QUERY_STRING = "aliusersdk_h5querystring";
    public static final String SERVICE_SCOPE_FLAG_VALUE = "true";
    public static final String SHORTURL = "shortUrl";
    public static String TB_SESSION = "tb_session";
    public static final String TITLE = "title";
    public static final String UA = "ua";
    public static final String UMID = "umidtoken";
    public static final String URL = "url";
    public static final String USER_ACTIVITY = "userDefActivity";
    public static final String UTF_8 = "UTF-8";
    public static final String WEB_ACTION = "action";
    public static long mBusyControl = 0;
    public static final long mBusyControlThreshold = 10000;

    /* renamed from: ًًٍََُُِِِِّّّّّْْٖٟٜٕٚٙٞٓٔٞٗٓٓٝٓٗٗ٘ٓٙٙٓ  reason: not valid java name and contains not printable characters */
    private static String m68(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28258));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25220));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15775));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍَُُُِّّْْْْٟٟٕٜٟٜٕٟٜٟٙٛٙٗٙٛٔٚٛٓٞٛٝٓٚ٘  reason: not valid java name and contains not printable characters */
    private static int m69(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-494819009);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
