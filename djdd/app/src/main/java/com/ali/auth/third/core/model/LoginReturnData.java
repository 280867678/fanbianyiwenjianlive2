package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public class LoginReturnData {
    public long alipayHid;
    public String checkCodeId;
    public String checkCodeUrl;
    public String data;
    public DeviceTokenRO deviceToken;
    public String email;
    public Map<String, String> extMap;
    public String h5Url;
    public long hid;
    public String loginType;
    public String mobile;
    public String scene;
    public String showLoginId;
    public String ssoToken;
    public String taobaoNick;
    public String token;

    /* renamed from: ًٌٌٌٌٍٍٍٍََََُِّْْٕٕٜٟٟٜٖٕٝٗٓٙٗٙٗٞٛٔٓٞٛٛ  reason: not valid java name and contains not printable characters */
    private static int m80(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1154370947);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍُُِِّٕٟٖٟٖٟٖٝٔٓٛٙٞٚٚٛٛٙٛٚٔٓ٘ٓٙٞٗ  reason: not valid java name and contains not printable characters */
    private static String m81(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53463));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47517));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22332));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
