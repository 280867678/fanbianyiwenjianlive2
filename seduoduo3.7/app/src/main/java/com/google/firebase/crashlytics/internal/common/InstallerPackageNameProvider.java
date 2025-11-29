package com.google.firebase.crashlytics.internal.common;

import android.content.Context;

/* loaded from: classes2.dex */
public class InstallerPackageNameProvider {

    /* renamed from: a */
    public String f27040a;

    /* renamed from: b */
    public static String m16269b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    /* renamed from: a */
    public synchronized String m16270a(Context context) {
        if (this.f27040a == null) {
            this.f27040a = m16269b(context);
        }
        return "".equals(this.f27040a) ? null : this.f27040a;
    }
}
