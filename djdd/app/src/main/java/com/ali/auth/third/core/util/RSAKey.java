package com.ali.auth.third.core.util;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class RSAKey {

    /* renamed from: a  reason: collision with root package name */
    private static String f1023a;

    public static String getRsaPubkey() {
        if (TextUtils.isEmpty(f1023a)) {
            f1023a = m223("灛㕽䖯ﾙ灛㕵䗘ﾸ灕㕧䖙ﾸ灅㕽䖊ￌ灒㕥䖭ﾽ灗㕥䖽ﾾ灗㔀䖯ﾱ灗㕰䖫ﾽ灿㕥䖣ﾽ灱㕥䖫ￇ灞㔂䖯ﾏ瀡㕬䖸\uffc9灃㕂䖭ﾮ灬㕂䖽ﾘ灑㕚䖜ￆ灸㕤䖰ￋ灳㕌䖆ￎ灷㕺䖄ﾒ灳㕍䖄ﾐ灛㕘䗞ﾘ瀤㕆䖭ﾘ灱㕑䖼ﾱ灛㕄䗟ﾶ瀥㕝䖤ﾯ灬㕥䖬ﾝ灢㔂䖑ﾚ灲㕷䖚ﾊ瀯㔃䗙ﾙ灲㕁䖋ﾴ灵㔆䖬ﾘ灐㔛䖑ￍ灕㕗䖟ﾾ灲㕅䖉ﾴ灲㕌䖅ￏ灲㕧䖡ￍ灌㕇䗜ﾮ灚㕺䖱ﾝ灝㕃䖿ﾵ瀠㔁䖟ﾔ灱㕡䖀ￇ瀽㕠䖢ﾽ灸㕟䗃ﾯ灑㕠䖏ﾐ灮㕮䗚ﾈ灬㕂䖀ﾵ灯㕦䖯ﾕ灑㕜䖛ﾹ灠㕸䖅ﾥ災㕡䖱ﾯ灆㕌䖩ﾯ灅㕺䖎ﾕ灔㔇䗃\uffd0瀢㕃䖡ﾻ灗㕥䖩ﾽ").intern();
        }
        return f1023a;
    }

    /* renamed from: ًًًًٍُُُُِِّّّْْٕٟٟٖٓٔٝٞٞٔٔٔٗٔٞٗٙٓٚٙٞٛٛٚ  reason: not valid java name and contains not printable characters */
    private static int m222(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1562906202;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌَََََُُُِّْٜٕٜٜٕٖٜٜٕٟٜٚٚٓٗٔٞٔ٘ٗٚ٘ٛٙٔ  reason: not valid java name and contains not printable characters */
    private static String m223(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28694));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13620));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17896));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
