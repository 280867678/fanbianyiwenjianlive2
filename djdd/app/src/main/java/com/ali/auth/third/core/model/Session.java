package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class Session {
    public String avatarUrl;
    public String havanaSsoToken;
    public String nick;
    public String openId;
    public String openSid;
    public String ssoToken;
    public String topAccessToken;
    public String topAuthCode;
    public String topExpireTime;
    public String userid;

    /* renamed from: ًٌٌٍٍٍٍَََُِْٖٕٖٜٖٜٕٞ٘ٝٓٓٔٛٝٓٔٗٛٗٔٝٓٚٔٞٞ  reason: not valid java name and contains not printable characters */
    private static int m102(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-962515346);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌََََُُِّْْٟٖٟٖٕٕٜٟٔٗ٘ٙٙ٘ٔ٘ٔٝٞٚ٘ٔٚٔٞٙ  reason: not valid java name and contains not printable characters */
    private static String m103(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50447));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12281));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9749));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String toString() {
        return m103("액⾐♶ﾔ씯⿄☵").intern() + this.nick + m103("씣\u2fd9♴ﾉ앮\u2fd9☨\uffdf").intern() + this.avatarUrl + m103("씯⿕☵ﾐ앿⾜♻ﾶ앫⿄").intern() + this.openId + m103("씣\u2fd9♺ﾏ앪⾗♆ﾖ앫⿄").intern() + this.openSid + m103("씣\u2fd9♡ﾐ앿⾸♶ﾜ앪⾊♦ﾫ애⾒♰ﾑ씲").intern() + this.topAccessToken + m103("씣\u2fd9♡ﾐ앿⾸♠ﾋ앧⾺♺ﾛ앪⿄").intern() + this.topAuthCode + m103("씣⾍♺ﾏ않⾁♥ﾖ약⾜♁ﾖ앢⾜☨").intern() + this.topExpireTime;
    }
}
