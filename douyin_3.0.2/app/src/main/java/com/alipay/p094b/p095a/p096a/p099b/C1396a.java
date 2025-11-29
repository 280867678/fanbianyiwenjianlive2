package com.alipay.p094b.p095a.p096a.p099b;

import android.content.Context;

/* renamed from: com.alipay.b.a.a.b.a */
/* loaded from: classes.dex */
public final class C1396a {

    /* renamed from: a */
    private static C1396a f9510a = new C1396a();

    private C1396a() {
    }

    /* renamed from: a */
    public static C1396a m29094a() {
        return f9510a;
    }

    /* renamed from: a */
    public static String m29093a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
