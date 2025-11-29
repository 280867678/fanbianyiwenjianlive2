package com.huawei.hms.p329g;

import android.content.Context;

/* renamed from: com.huawei.hms.g.aq */
/* loaded from: classes.dex */
public final class C3345aq {

    /* renamed from: a */
    private static final String[] f15823a = {"ABTesting", "_default_config_tag", "_openness_config_tag", "_hms_config_tag"};

    /* renamed from: b */
    private static C3345aq f15824b = null;

    /* renamed from: c */
    private static final Object f15825c = new Object();

    /* renamed from: d */
    private Context f15826d;

    private C3345aq() {
    }

    /* renamed from: a */
    public static C3345aq m8659a() {
        if (f15824b == null) {
            m8656b();
        }
        return f15824b;
    }

    /* renamed from: b */
    private static synchronized void m8656b() {
        synchronized (C3345aq.class) {
            if (f15824b == null) {
                f15824b = new C3345aq();
            }
        }
    }

    /* renamed from: a */
    public void m8658a(Context context) {
        synchronized (f15825c) {
            if (this.f15826d != null) {
                C3385g.m8413c("HiAnalyticsDataManager", "DataManager already initialized.");
                return;
            }
            this.f15826d = context;
            C3368bi.m8567a().m8563c().m8516a(this.f15826d);
            C3368bi.m8567a().m8563c().m8503g(context.getPackageName());
            C3335ai.m8702a().m8701a(context);
        }
    }

    /* renamed from: a */
    public void m8657a(String str) {
        C3385g.m8415b("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context = this.f15826d;
        if (context == null) {
            C3385g.m8413c("hmsSdk", "sdk is not init");
            return;
        }
        C3368bi.m8567a().m8563c().m8501h(C3327aa.m8738a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName()));
    }
}
