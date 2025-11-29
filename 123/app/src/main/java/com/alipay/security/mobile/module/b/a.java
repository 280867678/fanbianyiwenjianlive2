package com.alipay.security.mobile.module.b;

import android.content.Context;
import com.seven.movie.commonsdk.BuildConfig;

/* loaded from: classes.dex */
public final class a {
    private static a a = new a();

    private a() {
    }

    public static a a() {
        return a;
    }

    public static String a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return BuildConfig.INSTALL_EXTENAL_VERSION;
        }
    }
}
