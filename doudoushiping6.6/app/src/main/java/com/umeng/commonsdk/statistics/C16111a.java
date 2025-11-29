package com.umeng.commonsdk.statistics;

import com.umeng.commonsdk.statistics.p407a.C16138j;

/* renamed from: com.umeng.commonsdk.statistics.a */
/* loaded from: classes3.dex */
public class C16111a {

    /* renamed from: a */
    public static final String f50120a = "Android";

    /* renamed from: b */
    public static final String f50121b = "Android";

    /* renamed from: c */
    public static final String f50122c = "MobclickAgent";

    /* renamed from: d */
    public static boolean f50123d = true;

    /* renamed from: e */
    public static String[] f50124e = {C16164c.f50289a, C16164c.f50290b};

    /* renamed from: f */
    public static final boolean f50125f = C16138j.f50188a;

    /* renamed from: g */
    private static int f50126g = 1;

    /* renamed from: a */
    public static void m24048a(int i) {
        f50126g = i;
    }

    /* renamed from: a */
    public static synchronized int m24049a() {
        int i;
        synchronized (C16111a.class) {
            i = f50126g;
        }
        return i;
    }
}
