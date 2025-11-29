package com.duoduo.dynamicdex;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;

/* loaded from: classes.dex */
public class DexHistory {
    public static HashMap<String, String> mHistory;

    static {
        mHistory = new HashMap<>();
        mHistory = new HashMap<>();
        mHistory.put(m2836("遊醋︱\uffd1遍").intern(), m2836("싚샀냋騚쥎\uf6c4").intern());
        mHistory.put(m2836("遊醋︱\uffd1遂").intern(), m2836("싚샀ꁾ諊`").intern());
        mHistory.put(m2836("遊醋︱\uffd1遃").intern(), m2836("\uf68e\uf415衿ꅙ选釁﹪ￊ達醔").intern());
        mHistory.put(m2836("遊醋︰\uffd1遊").intern(), m2836("쎬ﰭ냋騚쥎\uf6c4").intern());
        mHistory.put(m2836("遊醋︰\uffd1運").intern(), m2836("\ue604켃꾄肑逐釄ﹳ곺\uf68e얨").intern());
        mHistory.put(m2836("遊醋︰\uffd1遈").intern(), m2836("싚샀ꁾ諊`采﹠ﾑ途釀ﹳ").intern());
        mHistory.put(m2836("遊醋︰\uffd1遉").intern(), m2836("쌽\uef02ꁾ轆`釖﹥ﾔᆉ醑\ufe2fￍ遂醋︸ￏ遈溩鬮鳾逘釄\ufe6fﾑ速釗č걠\ue565溩ꄁꎰ").intern());
        mHistory.put(m2836("遈醋︱\uffd1遊").intern(), m2836("쌽\uef02鰑ﾞ逛釗").intern());
        mHistory.put(m2836("遈醋︱\uffd1運").intern(), m2836("쌽\uef02ꁾ轆`釶﹅ﾴᆉ醑\ufe2fￇ遊醋︸ￊ遊").intern());
    }

    public static String getDes(String str) {
        return mHistory.containsKey(str) ? mHistory.get(str) : m2836("ﳛ\uf6ac镥趷\uf756").intern();
    }

    public static String showHistory() {
        return mHistory.toString();
    }

    /* renamed from: ٌٌٌٍٍٍٍٍَََُُُِِّّّٕٟٓٚٓٙٗٛٞ٘٘ٗٛٙٗٔٛٝٞٗٛ  reason: not valid java name and contains not printable characters */
    private static int m2835(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2122666396;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍٍٍَََُِِِِّّْْٖٕٖٕٜٟٟٟٕ٘ٝٚٙٓٓٚ٘ٗٞ  reason: not valid java name and contains not printable characters */
    private static String m2836(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36986));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37285));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65025));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
