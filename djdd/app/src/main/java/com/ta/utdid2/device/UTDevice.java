package com.ta.utdid2.device;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.ta.utdid2.a.a.g;

/* loaded from: classes.dex */
public class UTDevice {
    private static String d(Context context) {
        a b2 = b.b(context);
        return (b2 == null || g.m5181a(b2.f())) ? m5206("\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ").intern() : b2.f();
    }

    private static String e(Context context) {
        String h2 = c.a(context).h();
        return (h2 == null || g.m5181a(h2)) ? m5206("\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ\u0d04⧛寊ﾙ").intern() : h2;
    }

    @Deprecated
    public static String getUtdid(Context context) {
        return d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return e(context);
    }

    /* renamed from: ٌٌٍٍٍٍَََُُُُُِّْْٕٟٜٜٜٖٛٝ٘ٓٗٗٚٙٛٝ٘ٔٙٗٗٗ  reason: not valid java name and contains not printable characters */
    private static int m5205(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-247262099);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٍٍَُُُِْْٜٕٟٖٖٖٜٟٖٝ٘٘ٙٙٓٚٔٛٞٛٛٓٝٚٗ  reason: not valid java name and contains not printable characters */
    private static String m5206(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3426));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10685));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23468));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
