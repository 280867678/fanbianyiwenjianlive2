package com.ta.utdid2.a.a;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class h {
    public static String get(String str, String str2) {
        try {
            Class<?> cls = Class.forName(m5182("᭳\ue816糍ﾍ\u1b7d\ue811糍\uffd1\u1b7d\ue80b粇ﾬ᭫\ue80b糝ﾚ\u1b7f\ue828糛ﾐ᭢\ue81d糛ﾋ᭻\ue81d糚").intern());
            return (String) cls.getMethod(m5182("᭵\ue81d糝").intern(), String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: ًٌٌَُِِّّْٟٜٜٕٖٖٖٕٓٛٓٔ٘ٛٛ٘ٛٙٞٛ٘ٞٙٚٚٝٛٙٝٗ  reason: not valid java name and contains not printable characters */
    private static String m5182(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6930));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59512));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31913));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌُِِِّّٕٕٟٟٕٗٞٙٙٓ٘ٗٚٗٝٚٞٗٗٗٓٚٗ٘٘ٓٚ٘ٚٛ  reason: not valid java name and contains not printable characters */
    private static int m5183(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1170918283;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
