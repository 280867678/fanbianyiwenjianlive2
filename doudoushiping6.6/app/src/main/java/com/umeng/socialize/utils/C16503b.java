package com.umeng.socialize.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.socialize.net.utils.C16443b;

/* renamed from: com.umeng.socialize.utils.b */
/* loaded from: classes5.dex */
public class C16503b {

    /* renamed from: a */
    protected static final String f51700a = "DeviceConfig";

    /* renamed from: b */
    protected static final String f51701b = "Unknown";

    /* renamed from: c */
    public static Context f51702c = null;

    /* renamed from: d */
    private static final String f51703d = "2G/3G";

    /* renamed from: e */
    private static final String f51704e = "Wi-Fi";

    /* renamed from: f */
    private static Object f51705f = new Object();

    /* renamed from: a */
    public static boolean m22593a(String str, Context context) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        synchronized (f51705f) {
            try {
                context.getPackageManager().getPackageInfo(str, 1);
                z = true;
            } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            }
        }
        return z;
    }

    /* renamed from: b */
    public static String m22590b(String str, Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m22594a(Context context, String str) {
        return C16113b.m24025a(context, str);
    }

    /* renamed from: a */
    public static String m22595a(Context context) {
        return C16113b.m24007f(context);
    }

    /* renamed from: a */
    public static String m22596a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String[] m22591b(Context context) {
        return C16113b.m23999m(context);
    }

    /* renamed from: c */
    public static boolean m22588c(Context context) {
        return C16113b.m23997o(context);
    }

    /* renamed from: d */
    public static boolean m22587d(Context context) {
        return context != null && m22594a(context, "android.permission.ACCESS_NETWORK_STATE") && m22588c(context);
    }

    /* renamed from: b */
    public static boolean m22592b() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    /* renamed from: e */
    public static String m22586e(Context context) {
        return context == null ? "" : Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
    }

    /* renamed from: c */
    public static String m22589c() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: f */
    public static String m22585f(Context context) {
        return C16113b.m23993s(context);
    }

    /* renamed from: g */
    public static String m22584g(Context context) {
        return context == null ? "" : context.getPackageName();
    }
}
