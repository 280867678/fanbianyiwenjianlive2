package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: Predicate.java */
/* loaded from: classes.dex */
public class w {
    public static void a(Object obj, String str) {
        if (obj == null) {
            b(str);
        }
    }

    private static void b(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: ًًٍََََََِّْْْْْٟٟٜٕٖٕٟٗٚٓ٘ٛٞٛٛٞٛٝٓ٘ٔٗٓ٘  reason: not valid java name and contains not printable characters */
    private static int m2529(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2146073350;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٌٍٍََُِّّْٟٖٟٟٙٙٔٚٛٝٝٝٙٞٗٔٚ٘ٝ٘ٚٓٙٙ  reason: not valid java name and contains not printable characters */
    private static String m2530(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38081));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29380));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14811));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            b(str2);
        }
    }

    public static void a(boolean z, String str) {
        if (!z) {
            b(str);
        }
    }

    public static void a(String str) {
        b(str);
    }

    public static void a(Context context, String str) {
        if (!(context instanceof Activity)) {
            b(str);
        }
    }
}
