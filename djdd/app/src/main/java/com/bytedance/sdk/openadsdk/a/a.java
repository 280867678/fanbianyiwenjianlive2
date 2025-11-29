package com.bytedance.sdk.openadsdk.a;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: AppInfo.java */
/* loaded from: classes.dex */
public class a {
    public static String a() {
        return m904("媎邊웪ﾑ媾邔웪ﾈ媒").intern();
    }

    public static String a(Context context) {
        return i.a(context);
    }

    public static String b() {
        return m904("嫐郉울ￎ").intern();
    }

    public static String c() {
        return m904("嫓郔울\uffd1嫔郔욻").intern();
    }

    public static String d() {
        return af.f();
    }

    public static String e() {
        return h.b().e();
    }

    public static String f() {
        return u.f(n.a());
    }

    /* renamed from: ًًًٌٌٍٍَُِِّّّّّْْْْْٟٜٖٖٜٟٖٟٜٗٔٞٔٗٗٙٚٞٝ  reason: not valid java name and contains not printable characters */
    private static int m903(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1497261974);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍٍََُِّّّّْْٖٕٟٜٝٙٓٔٓ٘ٞٙٝٓٝٛٓٚ٘ٛٓ  reason: not valid java name and contains not printable characters */
    private static String m904(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23265));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37114));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50831));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
