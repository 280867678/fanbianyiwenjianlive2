package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ResourceHelp.java */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    private static String f3548a;

    /* renamed from: b  reason: collision with root package name */
    private static Resources f3549b;

    private static String a(Context context) {
        if (f3548a == null) {
            f3548a = context.getPackageName();
        }
        return f3548a;
    }

    public static int b(Context context, String str) {
        return a(context, str, m2535("偒栱襌ﾖ偏栢").intern());
    }

    public static Drawable c(Context context, String str) {
        return context.getResources().getDrawable(d(context, str));
    }

    public static int d(Context context, String str) {
        return a(context, str, m2535("偅样襟ﾈ偀栧襒ﾚ").intern());
    }

    public static int e(Context context, String str) {
        return a(context, str, m2535("偈校").intern());
    }

    public static int f(Context context, String str) {
        return a(context, str, m2535("偍栤襇ﾐ偔栱").intern());
    }

    public static int g(Context context, String str) {
        return a(context, str, m2535("偒栱襇ﾓ偄").intern());
    }

    public static int h(Context context, String str) {
        return a(context, str, m2535("偅栬襓ﾚ偏").intern());
    }

    public static int i(Context context, String str) {
        return context.getResources().getColor(j(context, str));
    }

    public static int j(Context context, String str) {
        return a(context, str, m2535("偂株襒ﾐ偓").intern());
    }

    public static int k(Context context, String str) {
        return a(context, str, m2535("偈栫襊ﾚ偆栠襌").intern());
    }

    public static int l(Context context, String str) {
        return context.getResources().getInteger(k(context, str));
    }

    /* renamed from: ًًٌٌٌَََُُُِّّْْْْٖٖٟٖٖٜٕٟٗٗٙ٘ٙٙٛٝٔٚٔٝٞٚ  reason: not valid java name and contains not printable characters */
    private static String m2535(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20513));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26693));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35134));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌَِِِِّْْْْٜٟٖٕٕٟٖٟٜٖٜٟٝٓ٘ٞ٘ٓٓٓٗٗٛٙٚ  reason: not valid java name and contains not printable characters */
    private static int m2536(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-493053499);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static int a(Context context, String str, String str2) {
        if (f3549b == null) {
            f3549b = context.getResources();
        }
        return f3549b.getIdentifier(str, str2, a(context));
    }

    public static String a(Context context, String str) {
        return context.getResources().getString(b(context, str));
    }
}
