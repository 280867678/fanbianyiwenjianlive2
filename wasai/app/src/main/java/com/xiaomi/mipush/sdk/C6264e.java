package com.xiaomi.mipush.sdk;

import android.content.Context;

/* renamed from: com.xiaomi.mipush.sdk.e */
/* loaded from: classes2.dex */
public class C6264e {

    /* renamed from: a */
    private static boolean f23907a = false;

    /* renamed from: a */
    public static synchronized void m2873a(Context context) {
        synchronized (C6264e.class) {
            context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_connect_time", System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: a */
    public static boolean m2874a() {
        return f23907a;
    }

    /* renamed from: b */
    public static synchronized boolean m2872b(Context context) {
        boolean z;
        synchronized (C6264e.class) {
            z = false;
            if (Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_connect_time", -1L)) > 5000) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    public static void m2871c(Context context) {
        AbstractC6216a c = C6237as.m2930a(context).m2920c(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI);
        if (c != null) {
            c.mo2931a();
        }
    }
}
