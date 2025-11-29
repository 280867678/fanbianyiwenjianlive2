package com.bytedance.sdk.openadsdk;

import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class TTSecAbs {
    /* renamed from: ًًٌٌٍٍََُِِِِِّْْٟٕٖٕٖٟٖٗٚٚٝٚٞٞ٘ٛٓٔ٘ٞٔٛٚ  reason: not valid java name and contains not printable characters */
    private static String m897(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28573));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12596));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53575));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍَََُِِّّْْٜٜٟٕٜٕٞٚ٘ٝٝٙٛٛٙٝٞٛ٘ٗٓٝٞٙٗٝ  reason: not valid java name and contains not printable characters */
    private static int m898(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1627552137;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String NM_getAppKey() {
        return m897("濹ㅒ텾\uffc8澤ㅗ턣ﾝ澰\u3104텲ﾞ澪ㄙ텳ￋ澥ㅗ텪ﾝ濸ㅗ턢ￒ澤ㄆ턣ￊ澭\u3104텲ﾞ澬ㄆ텳\uffc8").intern();
    }

    public Map<String, Object> NM_getCustomInfo() {
        if (h.b().d() == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(m897("濼ㅄ턷ﾠ濴ㅐ").intern(), h.b().d());
        return hashMap;
    }

    public String NM_getDeviceId() {
        return i.a(n.a());
    }

    public String NM_getInstallId() {
        return null;
    }

    public abstract String NM_pullSg();

    public abstract String NM_pullVer(String str);

    public abstract void NM_reportNow(String str);

    public abstract void NM_setParams(String str);
}
