package com.alipay.security.mobile.module.p019b;

import android.content.Context;
import com.seven.movie.commonsdk.BuildConfig;

/* renamed from: com.alipay.security.mobile.module.b.a */
/* loaded from: classes.dex */
public final class C1086a {

    /* renamed from: a */
    private static C1086a f748a = new C1086a();

    private C1086a() {
    }

    /* renamed from: a */
    public static C1086a m1998a() {
        return f748a;
    }

    /* renamed from: a */
    public static String m1997a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return BuildConfig.INSTALL_EXTENAL_VERSION;
        }
    }
}
