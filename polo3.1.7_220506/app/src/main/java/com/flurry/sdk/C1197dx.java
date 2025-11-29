package com.flurry.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: com.flurry.sdk.dx */
/* loaded from: classes.dex */
public final class C1197dx {
    /* renamed from: a */
    public static String m19522a(Context context) {
        String str;
        PackageInfo b = m19521b(context);
        return (b == null || (str = b.packageName) == null) ? "" : str;
    }

    /* renamed from: b */
    public static PackageInfo m19521b(Context context) {
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                C1150cy.m19607a("ContextUtil", "Cannot find package info for package: " + context.getPackageName());
            }
        }
        return null;
    }
}
