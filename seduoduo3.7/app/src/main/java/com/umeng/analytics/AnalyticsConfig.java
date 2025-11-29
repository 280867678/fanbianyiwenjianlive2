package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.SPHelper;

/* loaded from: classes2.dex */
public class AnalyticsConfig {

    /* renamed from: a */
    public static String f34015a;

    /* renamed from: b */
    public static String f34016b;

    /* renamed from: c */
    public static String f34017c;

    /* renamed from: d */
    public static int f34018d;

    /* renamed from: e */
    public static MobclickAgent.PageMode f34019e = MobclickAgent.PageMode.LEGACY_AUTO;

    /* renamed from: f */
    public static boolean f34020f = false;

    /* renamed from: g */
    public static boolean f34021g = true;

    /* renamed from: h */
    public static long f34022h = 30000;

    /* renamed from: i */
    public static boolean f34023i = false;

    /* renamed from: j */
    public static boolean f34024j = false;

    /* renamed from: k */
    public static double[] f34025k = null;

    /* renamed from: a */
    public static double[] m7390a() {
        return f34025k;
    }

    /* renamed from: b */
    public static int m7388b(Context context) {
        if (f34018d == 0) {
            f34018d = SPHelper.m7180a(context).m7176d();
        }
        return f34018d;
    }

    /* renamed from: a */
    public static String m7389a(Context context) {
        if (TextUtils.isEmpty(f34015a)) {
            f34015a = SPHelper.m7180a(context).m7177c();
        }
        return f34015a;
    }
}
