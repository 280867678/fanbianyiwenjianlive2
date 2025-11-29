package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.SPHelper;
import com.umeng.analytics.pro.UMLogAnalytics;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import com.umeng.commonsdk.utils.UMUtils;

/* loaded from: classes.dex */
public class AnalyticsConfig {
    public static String GPU_RENDERER = "";
    public static String GPU_VENDER = "";

    /* renamed from: b */
    private static String f3407b;

    /* renamed from: c */
    private static String f3408c;

    /* renamed from: d */
    private static String f3409d;

    /* renamed from: e */
    private static int f3410e;
    public static String mWrapperType;
    public static String mWrapperVersion;
    public static MobclickAgent.PageMode AUTO_ACTIVITY_PAGE_COLLECTION = MobclickAgent.PageMode.LEGACY_AUTO;
    public static boolean CHANGE_CATCH_EXCEPTION_NOTALLOW = false;
    public static boolean CATCH_EXCEPTION = true;
    public static long kContinueSessionMillis = UMSysLocationCache.f4302d;
    public static boolean CLEAR_EKV_BL = false;
    public static boolean CLEAR_EKV_WL = false;

    /* renamed from: a */
    public static double[] f3406a = null;

    /* renamed from: a */
    public static void m11309a(String str) {
        f3408c = str;
    }

    public static String getAppkey(Context context) {
        return UMUtils.getAppkey(context);
    }

    public static String getChannel(Context context) {
        return UMUtils.getChannel(context);
    }

    public static double[] getLocation() {
        return f3406a;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f3409d)) {
            f3409d = SPHelper.m11036a(context).m11032c();
        }
        return f3409d;
    }

    public static int getVerticalType(Context context) {
        if (f3410e == 0) {
            f3410e = SPHelper.m11036a(context).m11031d();
        }
        return f3410e;
    }

    /* renamed from: a */
    public static void m11310a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            f3409d = str;
            SPHelper.m11036a(context).m11035a(f3409d);
            return;
        }
        UMLog.m10994aq(UMLogAnalytics.f3646A, 0, "\\|");
    }

    /* renamed from: a */
    public static void m11311a(Context context, int i) {
        f3410e = i;
        SPHelper.m11036a(context).m11037a(f3410e);
    }
}
