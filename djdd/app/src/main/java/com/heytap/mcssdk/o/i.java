package com.heytap.mcssdk.o;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final int f5387a = 26;

    public static int a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Exception e2) {
            e.a(m4408("杫綢䤅ﾩ杩綵䤂ﾖ杣綩䤲ﾐ杨綢䥜ￒ杉綿䤒ﾚ杼綳䤘ﾐ杢緽").intern() + e2.getMessage());
            return 0;
        }
    }

    public static int a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e2) {
                e.b(m4408("杼綦䤃ﾌ杩綎䤟ﾋ朡緪䤿ﾊ条綥䤔ﾍ杊綨䤃ﾒ杭綳䤴ﾇ杯綢䤁ﾋ来綨䤟").intern() + e2.getMessage());
            }
        }
        return -1;
    }

    public static String a(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (Exception e2) {
            e.a(e2);
            return m4408("杭綷䤁").intern();
        }
    }

    public static String a(String str, String str2) {
        try {
            Class<?> cls = Class.forName(m4408("杭綩䤕ﾍ杣綮䤕\uffd1杣綴䥟ﾬ杵綴䤅ﾚ条綗䤃ﾐ杼綢䤃ﾋ来綢䤂").intern());
            return (String) cls.getMethod(m4408("杫綢䤅").intern(), String.class, String.class).invoke(cls, str, str2);
        } catch (IllegalArgumentException e2) {
            throw e2;
        } catch (Exception unused) {
            return str2;
        }
    }

    public static String a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 : iArr) {
            sb.append((char) i2);
        }
        return sb.toString();
    }

    public static boolean a(Context context, String str, String str2) {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(str, b.FILTER_TYPE_DUPLICATE_MERGE);
        } catch (PackageManager.NameNotFoundException e2) {
            e.b(m4408("来綴䤢ﾊ杼綷䤞ﾍ杸綗䤄ﾌ杤緧䤿ﾞ条綢䤿ﾐ杸綁䤞ﾊ杢綣䤴ﾇ杯綢䤁ﾋ来綨䤟ￅ").intern() + e2.getMessage());
            applicationInfo = null;
        }
        return applicationInfo != null && applicationInfo.metaData.getBoolean(str2, false);
    }

    public static String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e2) {
            e.a(e2);
            return m4408("朼").intern();
        }
    }

    public static String b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception e2) {
            e.a(m4408("杫綢䤅ﾩ杩綵䤂ﾖ杣綩䤿ﾞ条綢䥜ￒ杉綿䤒ﾚ杼綳䤘ﾐ杢緽").intern() + e2.getMessage());
            return null;
        }
    }

    public static int c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static boolean c(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e2) {
            e.b(m4408("来綴䤴ﾇ来綴䤅ﾯ杭綤䤚ﾞ杫綢䥑ﾱ杭綪䤔ﾱ杣綳䤷ﾐ杹綩䤕ﾺ杴綤䤔ﾏ杸綮䤞ﾑ朶").intern() + e2.getMessage());
            return false;
        }
    }

    public static String d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return m4408("朼").intern();
        }
    }

    /* renamed from: ًًٍٍََُُِِِِّّّّٖٟٟٖٟٕٜٜٟٜ٘ٚٛٔٞٗٛٔٓٚٞٞٚٛ  reason: not valid java name and contains not printable characters */
    private static int m4407(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1004483097);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍََُُُِِّْٜٖٕٕٖٜٟٜٟٕٜٕٕٙٛٗٙٗٓٗ٘ٞ٘ٚٓٗٞ  reason: not valid java name and contains not printable characters */
    private static String m4408(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26380));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32199));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18801));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
