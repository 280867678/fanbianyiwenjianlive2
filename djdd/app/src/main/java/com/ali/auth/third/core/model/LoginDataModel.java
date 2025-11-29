package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public class LoginDataModel {
    public String autoLoginToken;
    public String[] cookies;
    public String email;
    public long expires;
    public Map<String, Object> extendAttribute;
    public String[] externalCookies;
    public String havanaSsoToken;
    public String headPicLink;
    public String loginPhone;
    public Map<String, String> loginServiceExt;
    public long loginTime;
    public String nick;
    public String openId;
    public String openSid;
    public String phone;
    public String sid;
    public String topAccessToken;
    public String topAuthCode;
    public String topExpireTime;
    public String userId;

    /* renamed from: ًًًٌٍٍٍٍٍٍَُِّّٜٕٟٟٕٜٖٖٕٟٕٟٜٓٛٙٔ٘ٛٝٓٔٔٙٝ  reason: not valid java name and contains not printable characters */
    private static int m78(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1432059379);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٌََُُِِْْْْْْْٟٕٕٕٚٗٙ٘ٚ٘ٝٓٚٚٛٙٗٛٔٓ  reason: not valid java name and contains not printable characters */
    private static String m79(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24673));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61210));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13089));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
