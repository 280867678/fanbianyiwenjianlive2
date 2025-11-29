package com.alipay.security.mobile.module.p048b;

import android.content.Context;

/* renamed from: com.alipay.security.mobile.module.b.a */
public final class C1032a {

    /* renamed from: a */
    private static C1032a f1134a = new C1032a();

    private C1032a() {
    }

    /* renamed from: a */
    public static C1032a m1484a() {
        return f1134a;
    }

    /* renamed from: a */
    public static String m1485a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
