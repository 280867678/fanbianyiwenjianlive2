package com.alipay.p066b.p067a.p068a.p071b;

import android.content.Context;

/* renamed from: com.alipay.b.a.a.b.a */
/* loaded from: classes2.dex */
public final class C2693a {

    /* renamed from: a */
    private static C2693a f5282a = new C2693a();

    private C2693a() {
    }

    /* renamed from: a */
    public static C2693a m66984a() {
        return f5282a;
    }

    /* renamed from: a */
    public static String m66983a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
