package com.huawei.updatesdk.service.p377f;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import java.io.File;
import java.lang.reflect.Field;
import java.util.regex.Pattern;

/* renamed from: com.huawei.updatesdk.service.f.c */
/* loaded from: classes.dex */
public class C3554c {

    /* renamed from: a */
    private static Integer f16600a = null;

    /* renamed from: b */
    private static boolean f16601b = false;

    /* renamed from: c */
    private static boolean f16602c = false;

    /* renamed from: d */
    private static Field f16603d;

    /* renamed from: com.huawei.updatesdk.service.f.c$a */
    /* loaded from: classes.dex */
    public enum EnumC3555a {
        NOT_INSTALLED,
        INSTALLED,
        INSTALLED_LOWCODE
    }

    /* renamed from: a */
    public static PackageInfo m7466a(String str, Context context) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64);
        } catch (Exception unused) {
            C3484a.m7777d("PackageUtils", "not found: " + str);
            return null;
        }
    }

    /* renamed from: a */
    public static EnumC3555a m7469a(Context context) {
        EnumC3555a aVar = EnumC3555a.NOT_INSTALLED;
        if (context == null) {
            return aVar;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.appmarket", 0);
            if (packageInfo == null) {
                return aVar;
            }
            Log.i("PackageUtils", "appmarket info,versioncode = " + packageInfo.versionCode + "versionName = " + packageInfo.versionName);
            return packageInfo.versionCode < 70203000 ? EnumC3555a.INSTALLED_LOWCODE : EnumC3555a.INSTALLED;
        } catch (Exception e) {
            C3484a.m7779b("PackageUtils", "isInstallByPackage Exception:" + e.toString());
            return aVar;
        }
    }

    /* renamed from: a */
    public static Integer m7470a() {
        String str;
        String str2;
        StringBuilder sb;
        String str3;
        if (f16601b) {
            return f16600a;
        }
        try {
            Class<?> cls = Class.forName("android.content.pm.PackageParser");
            f16600a = Integer.valueOf(cls.getDeclaredField("PARSE_IS_REMOVABLE_PREINSTALLED_APK").getInt(cls));
        } catch (ClassNotFoundException e) {
            str = "PackageUtils";
            sb = new StringBuilder();
            sb.append("isDelApp error ClassNotFoundException:");
            str3 = e.toString();
            sb.append(str3);
            str2 = sb.toString();
            C3484a.m7781a(str, str2);
            f16601b = true;
            return f16600a;
        } catch (IllegalAccessException e2) {
            str = "PackageUtils";
            sb = new StringBuilder();
            sb.append("isDelApp error IllegalAccessException:");
            str3 = e2.toString();
            sb.append(str3);
            str2 = sb.toString();
            C3484a.m7781a(str, str2);
            f16601b = true;
            return f16600a;
        } catch (IllegalArgumentException e3) {
            str = "PackageUtils";
            sb = new StringBuilder();
            sb.append("isDelApp error IllegalArgumentException:");
            str3 = e3.toString();
            sb.append(str3);
            str2 = sb.toString();
            C3484a.m7781a(str, str2);
            f16601b = true;
            return f16600a;
        } catch (NoSuchFieldException e4) {
            str = "PackageUtils";
            sb = new StringBuilder();
            sb.append("isDelApp error NoSuchFieldException:");
            str3 = e4.toString();
            sb.append(str3);
            str2 = sb.toString();
            C3484a.m7781a(str, str2);
            f16601b = true;
            return f16600a;
        } catch (Exception e5) {
            str = "PackageUtils";
            str2 = e5.toString();
            C3484a.m7781a(str, str2);
            f16601b = true;
            return f16600a;
        }
        f16601b = true;
        return f16600a;
    }

    /* renamed from: a */
    public static boolean m7468a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0) != null;
            } catch (Exception e) {
                C3484a.m7779b("PackageUtils", "isAppInstalled NameNotFoundException:" + e.toString());
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m7467a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!Pattern.compile("(\\.)+[\\\\/]+").matcher(str).find()) {
            return new File(str).delete();
        }
        C3484a.m7781a("PackageUtils", "remov APK fail. the apk path is not valid");
        return false;
    }

    /* renamed from: b */
    public static int m7463b(String str) {
        try {
            PackageInfo packageInfo = C3504a.m7692a().m7690b().getPackageManager().getPackageInfo(str, 128);
            return (packageInfo == null || packageInfo.applicationInfo == null || packageInfo.applicationInfo.metaData == null || !packageInfo.applicationInfo.metaData.containsKey("com.huawei.maple.flag")) ? 0 : 1;
        } catch (Exception unused) {
            C3484a.m7777d("PackageUtils", "getMapleStatus not found: " + str);
            return 0;
        }
    }

    /* renamed from: b */
    public static Field m7465b() {
        if (f16602c) {
            return f16603d;
        }
        try {
            f16603d = ApplicationInfo.class.getField("hwFlags");
        } catch (NoSuchFieldException unused) {
            C3484a.m7781a("PackageUtils", "can not find hwFlags");
        }
        f16602c = true;
        return f16603d;
    }

    /* renamed from: b */
    public static boolean m7464b(Context context) {
        return m7460d(context) > 90000000;
    }

    /* renamed from: c */
    public static boolean m7462c() {
        return Build.VERSION.SDK_INT >= 23 && new ContextWrapper(C3504a.m7692a().m7690b()).checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* renamed from: c */
    public static boolean m7461c(Context context) {
        return m7460d(context) > 100200000;
    }

    /* renamed from: d */
    private static int m7460d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.huawei.appmarket", 0).versionCode;
        } catch (Exception e) {
            C3484a.m7779b("PackageUtils", "isInstallByPackage Exception:" + e.toString());
            return 0;
        }
    }
}
