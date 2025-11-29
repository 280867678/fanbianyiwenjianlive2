package com.umeng.commonsdk.statistics;

import com.umeng.commonsdk.statistics.common.ULog;

/* loaded from: classes2.dex */
public class AnalyticsConstants {

    /* renamed from: a */
    public static boolean f34722a = true;

    /* renamed from: b */
    public static boolean f34723b;

    /* renamed from: c */
    public static String[] f34724c = {UMServerURL.f34728a, UMServerURL.f34729b};

    /* renamed from: d */
    public static final boolean f34725d = ULog.f34781a;

    /* renamed from: e */
    public static int f34726e = 1;

    /* renamed from: a */
    public static void m6711a(int i) {
        f34726e = i;
    }

    /* renamed from: a */
    public static synchronized int m6712a() {
        int i;
        synchronized (AnalyticsConstants.class) {
            i = f34726e;
        }
        return i;
    }
}
