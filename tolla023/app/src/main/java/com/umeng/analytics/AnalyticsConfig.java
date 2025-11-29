package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6914j;
import com.umeng.common.C6983b;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;

    /* renamed from: CHANGE_CATCH_EXCEPTION_NOTALLOW */
    public static boolean f26761xa025b839 = true;
    public static boolean CLEAR_EKV_BL = false;
    public static boolean CLEAR_EKV_WL = false;
    public static final String DEBUG_KEY = "debugkey";
    public static final String DEBUG_MODE_PERIOD = "sendaging";
    public static String GPU_RENDERER = "";
    public static String GPU_VENDER = "";
    public static final String RTD_PERIOD = "period";
    public static final String RTD_SP_FILE = "um_rtd_conf";
    public static final String RTD_START_TIME = "startTime";

    /* renamed from: a */
    static double[] f26762a = null;

    /* renamed from: b */
    private static String f26763b = null;

    /* renamed from: c */
    private static String f26764c = null;

    /* renamed from: d */
    private static String f26765d = null;

    /* renamed from: e */
    private static int f26766e = 0;
    public static boolean enable = true;

    /* renamed from: f */
    private static Object f26767f = new Object();

    /* renamed from: g */
    private static boolean f26768g = false;

    /* renamed from: h */
    private static String f26769h = "";
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType;
    public static String mWrapperVersion;

    /* renamed from: a */
    public static void m4217a(Context context, int i) {
        f26766e = i;
        C6983b.m3539a(context).m3540a(f26766e);
    }

    /* renamed from: a */
    public static void m4216a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.m3494aq(C6914j.f27383A, 0, "\\|");
            return;
        }
        f26765d = str;
        C6983b.m3539a(context).m3535a(f26765d);
    }

    /* renamed from: a */
    static void m4215a(String str) {
        f26764c = str;
    }

    public static String getAppkey(Context context) {
        return UMUtils.getAppkey(context);
    }

    public static String getChannel(Context context) {
        return UMUtils.getChannel(context);
    }

    public static String getGameSdkVersion(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.analytics.game.GameSdkVersion");
            return (String) cls.getDeclaredField("SDK_VERSION").get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static double[] getLocation() {
        return f26762a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f26767f) {
            str = f26769h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f26765d)) {
            f26765d = C6983b.m3539a(context).m3532c();
        }
        return f26765d;
    }

    public static int getVerticalType(Context context) {
        if (f26766e == 0) {
            f26766e = C6983b.m3539a(context).m3531d();
        }
        return f26766e;
    }

    public static boolean isRealTimeDebugMode() {
        boolean z;
        synchronized (f26767f) {
            z = f26768g;
        }
        return z;
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f26767f) {
            f26768g = false;
            f26769h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f26767f) {
            f26768g = true;
            if (map != null && map.containsKey("debugkey")) {
                f26769h = map.get("debugkey");
            }
        }
    }
}
