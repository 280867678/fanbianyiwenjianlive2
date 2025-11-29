package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public class InternalSession {
    public String autoLoginToken;
    public long expireIn;
    public String[] externalCookies;
    public String havanaSsoToken;
    public String loginId;
    public long loginTime;
    public String mobile;
    public Map<String, Object> otherInfo;
    public String sid;
    public String ssoToken;
    public String topAccessToken;
    public String topAuthCode;
    public String topExpireTime;
    public User user;

    /* renamed from: ًًٌٍَُُُُِِِِّّْْْْٖٜٖٜٕٕٕٟٚٞٔ٘ٗٗٔٗٙ٘ٔٓٝ  reason: not valid java name and contains not printable characters */
    private static String m74(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56748));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62839));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18291));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍََُُِّّّْْْْٟٕٜٜٜٖٕٕٝٝٔٙٚٚٞٗٛٗٝٔٓٛٝ  reason: not valid java name and contains not printable characters */
    private static int m75(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 315107942;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m74("\udde5\uf519䜇ﾚ\uddde\uf519䜒ﾓ\uddff\uf512䜀ﾌ\uddc5\uf518䜝\uffdf\uddf7\uf504䜚ﾛ\udd91").intern());
        sb.append(this.sid);
        sb.append(m74("\udd80\uf557䜖ﾇ\udddc\uf51e䜁ﾚ\udde5\uf519䝎").intern());
        sb.append(this.expireIn);
        sb.append(m74("\udd80\uf557䜟ﾐ\uddcb\uf51e䜝ﾫ\uddc5\uf51a䜖ￂ").intern());
        sb.append(this.loginTime);
        sb.append(m74("\udd80\uf557䜒ﾊ\uddd8\uf518䜿ﾐ\uddcb\uf51e䜝ﾫ\uddc3\uf51c䜖ﾑ\udd91").intern());
        sb.append(this.autoLoginToken);
        sb.append(m74("\udd80\uf503䜜ﾏ\udded\uf514䜐ﾚ\udddf\uf504䜧ﾐ\uddc7\uf512䜝ￂ").intern());
        sb.append(this.topAccessToken);
        sb.append(m74("\udd80\uf503䜜ﾏ\udded\uf502䜇ﾗ\uddef\uf518䜗ﾚ\udd91").intern());
        sb.append(this.topAuthCode);
        sb.append(m74("\udd80\uf503䜜ﾏ\udde9\uf50f䜃ﾖ\uddde\uf512䜧ﾖ\uddc1\uf512䝎").intern());
        sb.append(this.topExpireTime);
        sb.append(m74("\udd80\uf504䜀ﾐ\uddf8\uf518䜘ﾚ\uddc2\uf54a").intern());
        sb.append(this.ssoToken);
        sb.append(m74("\udd80\uf51f䜒ﾉ\uddcd\uf519䜒ﾬ\udddf\uf518䜧ﾐ\uddc7\uf512䜝ￂ").intern());
        sb.append(this.havanaSsoToken);
        sb.append(m74("\udd80\uf557䜆ﾌ\uddc9\uf505䝎").intern());
        sb.append(this.user.toString());
        sb.append(m74("\udd80\uf557䜜ﾋ\uddc4\uf512䜁ﾶ\uddc2\uf511䜜ￂ").intern());
        sb.append(this.otherInfo);
        sb.append(m74("\udd80\uf557䜐ﾐ\uddc3\uf51c䜚ﾚ\udddf\uf54a").intern());
        String[] strArr = this.externalCookies;
        if (strArr != null) {
            for (String str : strArr) {
                sb.append(str);
            }
        } else {
            sb.append(m74("\uddc2\uf502䜟ﾓ").intern());
        }
        sb.append(m74("\uddf1").intern());
        return sb.toString();
    }
}
