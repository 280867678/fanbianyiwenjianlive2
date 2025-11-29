package com.bytedance.sdk.openadsdk.utils;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: Logger.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f3535a = false;

    /* renamed from: b  reason: collision with root package name */
    private static int f3536b = 4;

    public static void a(int i2) {
        f3536b = i2;
    }

    public static void b() {
        f3535a = true;
        a(3);
    }

    public static boolean c() {
        return f3535a;
    }

    public static void d(String str, String str2) {
        if (c() && str2 != null && f3536b <= 5) {
            Log.w(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (c() && str2 != null && f3536b <= 6) {
            Log.e(str, str2);
        }
    }

    /* renamed from: ٍٍَََََُُِّْْْْٕٟٟٟٜٖٓٛٛٛ٘ٛٙٙٙٞٔٙٛ٘ٚٚٓٛٔ  reason: not valid java name and contains not printable characters */
    private static int m2515(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1526174409);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٌٍٍََُُِّّّّّٟٖٜٜٟٟٜٝٙٓٚٓٞٓٙٙٓٙٞٞ٘٘ٔٓ  reason: not valid java name and contains not printable characters */
    private static String m2516(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54755));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35535));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17778));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean a() {
        return f3536b <= 3;
    }

    public static void c(String str, String str2) {
        if (c() && str2 != null && f3536b <= 4) {
            Log.i(str, str2);
        }
    }

    public static void a(String str, String str2) {
        if (c() && str2 != null && f3536b <= 2) {
            Log.v(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (c() && str2 != null && f3536b <= 3) {
            Log.d(str, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (c()) {
            if (!(str2 == null && th == null) && f3536b <= 6) {
                Log.e(str, str2, th);
            }
        }
    }

    public static void a(String str) {
        if (c()) {
            b(m2516("햯誠䔕ﾘ햆誽").intern(), str);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (c()) {
            if (!(str2 == null && th == null) && f3536b <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (c()) {
            if (!(str2 == null && th == null) && f3536b <= 3) {
                Log.d(str, str2, th);
            }
        }
    }

    public static void b(String str) {
        if (c()) {
            e(m2516("햯誠䔕ﾘ햆誽").intern(), str);
        }
    }
}
