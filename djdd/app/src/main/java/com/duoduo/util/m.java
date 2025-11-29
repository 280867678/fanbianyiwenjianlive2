package com.duoduo.util;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: EmojiTools.java */
/* loaded from: classes.dex */
public class m {
    private static boolean a(int i2) {
        return !(i2 == 0 || i2 == 9 || i2 == 10 || i2 == 13 || ((i2 >= 32 && i2 <= 55295) || ((i2 >= 57344 && i2 <= 65533) || i2 >= 65536))) || i2 == 169 || i2 == 174 || i2 == 8482 || i2 == 12336 || (i2 >= 9654 && i2 <= 10175) || i2 == 9000 || ((i2 >= 9193 && i2 <= 9210) || (i2 >= 126976 && i2 <= 131071));
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (a(str.codePointAt(i2))) {
                return true;
            }
        }
        return false;
    }

    public static String b(String str) {
        if (!a(str)) {
            return str;
        }
        StringBuilder sb = null;
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (!a(charAt)) {
                if (sb == null) {
                    sb = new StringBuilder(str.length());
                }
                sb.append(charAt);
            }
        }
        return sb == null ? "" : sb.toString();
    }

    /* renamed from: ًٌٍٍََََُُُِِّْْْْٖٟٟٖٜٔ٘ٗٗٝٓٙٚٝ٘ٝٓٝٙٗٚٗ  reason: not valid java name and contains not printable characters */
    private static String m3967(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22286));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18727));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3002));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَِِّّّّْْْٕٖٖٕٟٖٕٕٜٜٟٖٟٜٜٙٓٓٔٓٞٛٙٙٚٙٞ  reason: not valid java name and contains not printable characters */
    private static int m3968(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2040863352);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
