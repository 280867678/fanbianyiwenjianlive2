package com.huawei.hms.p312b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.huawei.hms.p312b.HwBuildEx;
import com.huawei.hms.support.p344d.HMSLog;
import com.hwangjr.rxbus.Bus;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;

/* renamed from: com.huawei.hms.b.b */
/* loaded from: classes.dex */
public class SystemUtils {
    /* renamed from: a */
    public static boolean m9285a() {
        String e = m9278e();
        if (!TextUtils.isEmpty(e)) {
            return "cn".equalsIgnoreCase(e);
        }
        String f = m9277f();
        if (!TextUtils.isEmpty(f)) {
            return f.toLowerCase(Locale.US).contains("cn");
        }
        String b = m9281b();
        if (!TextUtils.isEmpty(b)) {
            return "cn".equalsIgnoreCase(b);
        }
        return false;
    }

    /* renamed from: e */
    private static String m9278e() {
        return m9282a("ro.product.locale.region", "");
    }

    /* renamed from: f */
    private static String m9277f() {
        return m9282a("ro.product.locale", "");
    }

    /* renamed from: b */
    public static String m9281b() {
        Locale locale = Locale.getDefault();
        if (locale != null) {
            return locale.getCountry();
        }
        return "";
    }

    /* renamed from: a */
    public static String m9282a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            HMSLog.m7975d("SystemUtils", "An exception occurred while reading: getSystemProperties:" + str);
            return str2;
        }
    }

    /* renamed from: a */
    public static String m9284a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) {
            return "";
        }
        return activeNetworkInfo.getTypeName();
    }

    /* renamed from: c */
    public static boolean m9280c() {
        HMSLog.m7977b("SystemUtils", "is Emui :" + HwBuildEx.C3230a.f15394a);
        return HwBuildEx.C3230a.f15394a > 0;
    }

    /* renamed from: a */
    public static boolean m9283a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (PackageManager.NameNotFoundException e) {
            HMSLog.m7975d("SystemUtils", "isSystemApp Exception: " + e);
            packageInfo = null;
        }
        return packageInfo != null && (packageInfo.applicationInfo.flags & 1) > 0;
    }

    /* renamed from: d */
    public static boolean m9279d() {
        return m9282a("ro.build.characteristics", Bus.DEFAULT_IDENTIFIER).equalsIgnoreCase("tv");
    }
}
