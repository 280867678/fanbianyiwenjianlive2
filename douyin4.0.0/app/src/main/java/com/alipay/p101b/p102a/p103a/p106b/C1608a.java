package com.alipay.p101b.p102a.p103a.p106b;

import android.content.Context;

/* renamed from: com.alipay.b.a.a.b.a */
/* loaded from: classes.dex */
public final class C1608a {

    /* renamed from: a */
    private static C1608a f11040a = new C1608a();

    private C1608a() {
    }

    /* renamed from: a */
    public static C1608a m32938a() {
        return f11040a;
    }

    /* renamed from: a */
    public static String m32937a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
