package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6572j;
import com.umeng.common.C6641b;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;

    /* renamed from: CHANGE_CATCH_EXCEPTION_NOTALLOW */
    public static boolean f26003xa025b839 = true;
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
    static double[] f26004a = null;

    /* renamed from: b */
    private static String f26005b = null;

    /* renamed from: c */
    private static String f26006c = null;

    /* renamed from: d */
    private static String f26007d = null;

    /* renamed from: e */
    private static int f26008e = 0;
    public static boolean enable = true;

    /* renamed from: f */
    private static Object f26009f = new Object();

    /* renamed from: g */
    private static boolean f26010g = false;

    /* renamed from: h */
    private static String f26011h = "";
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType;
    public static String mWrapperVersion;

    /* renamed from: a */
    public static void m4088a(Context context, int i) {
        f26008e = i;
        C6641b.m3410a(context).m3411a(f26008e);
    }

    /* renamed from: a */
    public static void m4087a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.m3365aq(C6572j.f26625A, 0, "\\|");
            return;
        }
        f26007d = str;
        C6641b.m3410a(context).m3406a(f26007d);
    }

    /* renamed from: a */
    static void m4086a(String str) {
        f26006c = str;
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
        return f26004a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f26009f) {
            str = f26011h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f26007d)) {
            f26007d = C6641b.m3410a(context).m3403c();
        }
        return f26007d;
    }

    public static int getVerticalType(Context context) {
        if (f26008e == 0) {
            f26008e = C6641b.m3410a(context).m3402d();
        }
        return f26008e;
    }

    public static boolean isRealTimeDebugMode() {
        boolean z;
        synchronized (f26009f) {
            z = f26010g;
        }
        return z;
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f26009f) {
            f26010g = false;
            f26011h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f26009f) {
            f26010g = true;
            if (map != null && map.containsKey("debugkey")) {
                f26011h = map.get("debugkey");
            }
        }
    }
}
