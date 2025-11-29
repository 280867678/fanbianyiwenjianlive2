package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class User {
    public String avatarUrl;
    public String cbuLoginId;
    public String deviceTokenKey;
    public String deviceTokenSalt;
    public String email;
    public String memberId;
    public String nick;
    public String openId;
    public String openSid;
    public String userId;

    /* renamed from: ًًًٌٌٌٌََِّّْٟٖٟٟٜٕٖٖٜٔٛٚ٘ٙٙٝٚٛٞٙٓٔٚٛٗ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m108(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 941707089;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍََََُُِِِْْْٟٜٖٜٖٕٖٛ٘ٓٔٔٚٓ٘ٙ٘ٗٓٔٙٝ٘  reason: not valid java name and contains not printable characters */
    private static String m109(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38416));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53214));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48899));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m109("际쾭뽦ﾍ阰쾅뽶ﾌ陵쾬뽊ﾛ阭").intern());
        sb.append(this.userId);
        sb.append(m109("阼쿾뽬ﾏ陵쾰뽊ﾛ阭").intern());
        sb.append(this.openId);
        sb.append(m109("阼쿾뽬ﾏ陵쾰뽐ﾖ陴쿣뼣").intern());
        sb.append(this.openSid);
        sb.append(m109("阼쿾뽭ﾖ陳쾵뼾").intern());
        sb.append(this.nick);
        sb.append(m109("阼쿾뽦ﾒ陱쾷뽯ￂ").intern());
        sb.append(this.email);
        sb.append(m109("阼쾽뽡ﾊ陼쾱뽤ﾖ陾쾗뽧ￂ").intern());
        sb.append(this.cbuLoginId);
        sb.append(m109("阼쾳뽦ﾒ陲쾻뽱ﾶ陴쿣").intern());
        sb.append(this.memberId);
        sb.append(m109("阼쾺뽦ﾉ陹쾽뽦ﾫ陿쾵뽦ﾑ陛쾻뽺ￂ").intern());
        sb.append(this.deviceTokenKey + "");
        sb.append(m109("阼쾺뽦ﾉ陹쾽뽦ﾫ陿쾵뽦ﾑ陃쾿뽯ﾋ阭").intern());
        sb.append(this.deviceTokenSalt + "");
        sb.append(m109("降").intern());
        return sb.toString();
    }
}
