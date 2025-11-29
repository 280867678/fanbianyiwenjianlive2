package com.duoduo.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: SettingsUtil.java */
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private static SharedPreferences f4815a = null;

    /* renamed from: b  reason: collision with root package name */
    private static SharedPreferences.Editor f4816b = null;

    /* renamed from: c  reason: collision with root package name */
    private static Context f4817c = App.d();

    /* renamed from: d  reason: collision with root package name */
    private static boolean f4818d = a(m3935("谧藓ꒀﾌ谵藕꒺ﾠ谰藂꒫ﾞ").intern(), true);

    public static String a(String str, String str2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        return f4815a.getString(str, str2);
    }

    public static String b(String str) {
        return a(str, (String) null);
    }

    public static void c() {
        String format = SimpleDateFormat.getDateInstance().format(new Date(System.currentTimeMillis()));
        b(format, a(format, 0) + 1);
    }

    /* renamed from: ًٌََََُِْْٜٕٜٜٖٟٕٜٔٝٛٝٚٙٛٚٚٙٛٚٚٞٔ٘٘ٞ٘ٓٝٔ  reason: not valid java name and contains not printable characters */
    private static String m3935(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35924));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34211));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42207));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍََََُُُِِِِْْْٜٟٟٕٖٕٕٙٔٞٓٝٞٞٝٞٝٙٔٛ  reason: not valid java name and contains not printable characters */
    private static int m3936(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 71680121;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void b(String str, String str2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        if (f4816b == null) {
            f4816b = f4815a.edit();
        }
        f4816b.putString(str, str2);
        f4816b.apply();
    }

    public static int a(String str, int i2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        return f4815a.getInt(str, i2);
    }

    public static long a(String str, long j2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        return f4815a.getLong(str, j2);
    }

    public static void b(String str, int i2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        if (f4816b == null) {
            f4816b = f4815a.edit();
        }
        f4816b.putInt(str, i2);
        f4816b.apply();
    }

    public static float a(String str, float f2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        return f4815a.getFloat(str, f2);
    }

    public static boolean a(String str, boolean z) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        return f4815a.getBoolean(str, z);
    }

    public static void b(String str, long j2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        if (f4816b == null) {
            f4816b = f4815a.edit();
        }
        f4816b.putLong(str, j2);
        f4816b.apply();
    }

    public static void a(String str) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        if (f4816b == null) {
            f4816b = f4815a.edit();
        }
        f4816b.remove(str);
        f4816b.apply();
    }

    public static void b(String str, float f2) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        if (f4816b == null) {
            f4816b = f4815a.edit();
        }
        f4816b.putFloat(str, f2);
        f4816b.apply();
    }

    public static void a(boolean z) {
        f4818d = z;
    }

    public static int a() {
        return a(SimpleDateFormat.getDateInstance().format(new Date(System.currentTimeMillis())), 0);
    }

    public static void b(String str, boolean z) {
        if (f4815a == null) {
            f4815a = PreferenceManager.getDefaultSharedPreferences(f4817c);
        }
        if (f4816b == null) {
            f4816b = f4815a.edit();
        }
        f4816b.putBoolean(str, z);
        f4816b.apply();
    }

    public static boolean b() {
        return f4818d;
    }
}
