package com.alipay.p188b.p189a.p190a.p193b;

import android.content.Context;

/* renamed from: com.alipay.b.a.a.b.a */
/* loaded from: classes.dex */
public final class C1836a {

    /* renamed from: a */
    private static C1836a f8104a = new C1836a();

    private C1836a() {
    }

    /* renamed from: a */
    public static C1836a m16599a() {
        return f8104a;
    }

    /* renamed from: a */
    public static String m16598a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
