package com.kwad.sdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* loaded from: classes6.dex */
public final class ar {

    /* renamed from: a  reason: collision with root package name */
    private static String f3725a = "plugin.signature";

    public static String a(Context context) {
        try {
            Signature[] b2 = b(context);
            if (b2 != null && b2.length > 0) {
                return z.a(b2[0].toByteArray());
            }
            return "";
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(f3725a, e);
            return "";
        }
    }

    private static Signature[] b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.signatures;
        } catch (PackageManager.NameNotFoundException e) {
            String str = f3725a;
            com.kwad.sdk.core.d.b.d(str, "Can not get signature, error = " + e.getLocalizedMessage());
            com.kwad.sdk.core.d.b.a(f3725a, e);
            return null;
        }
    }
}
