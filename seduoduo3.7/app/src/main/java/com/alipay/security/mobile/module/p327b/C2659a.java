package com.alipay.security.mobile.module.p327b;

import android.content.Context;

/* renamed from: com.alipay.security.mobile.module.b.a */
/* loaded from: classes.dex */
public final class C2659a {

    /* renamed from: a */
    public static C2659a f9035a = new C2659a();

    /* renamed from: a */
    public static C2659a m35301a() {
        return f9035a;
    }

    /* renamed from: a */
    public static String m35300a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
