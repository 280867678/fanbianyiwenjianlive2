package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: com.google.android.exoplayer2.util.ob */
/* loaded from: classes6.dex */
public final class C1708ob {
    public static String OooO00o(Context context) {
        String str;
        PackageInfo OooO0O0 = OooO0O0(context);
        return (OooO0O0 == null || (str = OooO0O0.packageName) == null) ? "" : str;
    }

    public static PackageInfo OooO0O0(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                C1779qa.OooO0o0("ContextUtil", "Cannot find package info for package: " + context.getPackageName());
            }
        }
        return null;
    }
}
