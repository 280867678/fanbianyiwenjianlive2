package com.pgl.sys.ces.a;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Environment;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class a {
    @SuppressLint({"PrivateApi"})
    public static Application a() {
        try {
            return (Application) Class.forName(m4585("屮\ueae2\uee30ﾍ免\ueae5\uee30\uffd1屮\ueafc\uee24\uffd1靖\ueaef\uee20ﾖ飼\ueae5\uee20ﾆ降\ueae4\uee26ﾚ屮\ueae8").intern()).getMethod(m4585("慨\ueaf9\uee26ﾍ器\ueae2\uee20ﾾ鶴\ueafc\uee38ﾖ慨\ueaed\uee20ﾖ免\ueae2").intern(), new Class[0]).invoke(null, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(Context context) {
        String str;
        try {
            str = context.getPackageName();
        } catch (Throwable unused) {
            str = "";
        }
        return str == null ? "" : str.trim();
    }

    public static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String b() {
        String str;
        try {
            str = Environment.getExternalStorageDirectory().getAbsolutePath();
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.trim();
    }

    public static String c() {
        String str;
        try {
            str = Environment.getDataDirectory().getPath();
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.trim();
    }

    public static String c(Context context) {
        String str;
        try {
            str = context.getFilesDir().getAbsolutePath();
        } catch (Throwable unused) {
            str = "";
        }
        return str == null ? "" : str.trim();
    }

    public static String d(Context context) {
        String str;
        try {
            str = context.getApplicationInfo().sourceDir;
        } catch (Throwable unused) {
            str = "";
        }
        return str == null ? "" : str.trim();
    }

    /* renamed from: ًًًٌٍٍٍَُُِّْْٟٟٜٕٟٜٕٖٙٚٗٓٞٔٞٙٓٚٓٗٔٚٔٗٚٓ  reason: not valid java name and contains not printable characters */
    private static String m4585(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64093));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60044));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61012));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍََََِّْْْٖٟٟٕٕٟٖٖٜٜٛٞٔٝٛ٘ٛٚٗٞٝٝٝٛٝٝٗ  reason: not valid java name and contains not printable characters */
    private static int m4586(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-915037624);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
