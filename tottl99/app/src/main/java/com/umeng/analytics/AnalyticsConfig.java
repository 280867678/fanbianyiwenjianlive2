package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6545j;
import com.umeng.common.C6614b;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;

    /* renamed from: CHANGE_CATCH_EXCEPTION_NOTALLOW */
    public static boolean f30280xa025b839 = true;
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
    static double[] f23843a = null;

    /* renamed from: b */
    private static String f23844b = null;

    /* renamed from: c */
    private static String f23845c = null;

    /* renamed from: d */
    private static String f23846d = null;

    /* renamed from: e */
    private static int f23847e = 0;
    public static boolean enable = true;

    /* renamed from: f */
    private static Object f23848f = new Object();

    /* renamed from: g */
    private static boolean f23849g = false;

    /* renamed from: h */
    private static String f23850h = "";
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType;
    public static String mWrapperVersion;

    /* renamed from: a */
    public static void m28016a(Context context, int i) {
        f23847e = i;
        C6614b.m28852a(context).mo23922a(f23847e);
    }

    /* renamed from: a */
    public static void m28017a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.m28902aq(C6545j.f24464A, 0, "\\|");
            return;
        }
        f23846d = str;
        C6614b.m28852a(context).mo23923a(f23846d);
    }

    /* renamed from: a */
    static void m28018a(String str) {
        f23845c = str;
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
        return f23843a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f23848f) {
            str = f23850h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f23846d)) {
            f23846d = C6614b.m28852a(context).mo23927c();
        }
        return f23846d;
    }

    public static int getVerticalType(Context context) {
        if (f23847e == 0) {
            f23847e = C6614b.m28852a(context).mo23928d();
        }
        return f23847e;
    }

    public static boolean isRealTimeDebugMode() {
        boolean z;
        synchronized (f23848f) {
            z = f23849g;
        }
        return z;
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f23848f) {
            f23849g = false;
            f23850h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f23848f) {
            f23849g = true;
            if (map != null && map.containsKey("debugkey")) {
                f23850h = map.get("debugkey");
            }
        }
    }
}
