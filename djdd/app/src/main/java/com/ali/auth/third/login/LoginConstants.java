package com.ali.auth.third.login;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class LoginConstants {
    public static final String AND = "&";
    public static final String APP_ID = "app_id";
    public static final String APP_NAME = "appName";
    public static final String APP_VERSION = "appVersion";
    public static final String CLIENT_IP = "clientIp";
    public static final String CODE = "code";
    public static final String CONFIG = "config";
    public static final String DOMAIN = "domain";
    public static final String EMPTY = "";
    public static final String EQUAL = "=";
    public static final String EXT = "ext";
    public static final String IBB = "ibb";
    public static final String IP = "ip";
    public static final String KEY_APPKEY = "appKey";
    public static final String KEY_APPVERSION = "appVersion";
    public static final String KEY_AUTOLOGINTOKEN = "autoLoginToken";
    public static final String KEY_HAVANAID = "havanaId";
    public static final String KEY_SDKVERSION = "sdkVersion";
    public static final String KEY_TIMESTAMP = "timestamp";
    public static final String LOG_TAG = "login";
    public static final String MESSAGE = "message";
    public static final String MIID = "miid";
    public static final String PARAMS = "params";
    public static final int PARAN_BIND_LOGIN = 1;
    public static final int PARAN_LOGIN = 0;
    public static final String PARAN_LOGIN_INFO = "loginInfo";
    public static final String PARAN_LOGIN_TYPE = "login_type";
    public static final int PARAN_QR_LOGIN = 4;
    public static final int PARAN_SSO_LOGIN = 5;
    public static final int PARAN_TRUST_LOGIN = 3;
    public static final int PARAN_UNBIND = 2;
    public static final String REQUEST = "request";
    public static final String RESULT = "result";
    public static final String RISK_CONTROL_INFO = "riskControlInfo";
    public static final String SCENE = "scene";
    public static final String SDK_PLATFORM = "sdkPlatform";
    public static final String SDK_VERSION = "sdkVersion";
    public static final String SHORTURL = "shortUrl";
    public static final String SID = "sid";
    public static final String TIMESTAMP = "t";
    public static final String TOKEN = "token";
    public static final String TOKEN_INFO = "tokenInfo";
    public static final String UMID_TOKEN = "umidToken";
    public static final String UNDER_LINE = "_";
    public static final String USER_ID = "userId";
    public static final String UTDID = "utdid";

    /* renamed from: ًًًٌٌٍََََُّّْْٜٖٟٕٖٟٟٕٛٓٓٔ٘٘ٚٝٙٝٗٚٔٞٙٞٞ  reason: not valid java name and contains not printable characters */
    private static String m238(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26112));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4986));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49631));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍَََُِِّّْْٜٕٟٖٟٟٖٕٖٟٖٖٗ٘ٛٔٞٚٔٞٚٗٝٔٚٚ  reason: not valid java name and contains not printable characters */
    private static int m239(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2104532281;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
