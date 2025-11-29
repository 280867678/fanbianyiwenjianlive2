package com.coloros.ocs.base.p128a;

import android.content.Context;
import android.content.pm.PackageManager;

/* renamed from: com.coloros.ocs.base.a.d */
/* loaded from: classes2.dex */
public class C4016d {

    /* renamed from: a */
    private static final String f11729a = "d";

    /* renamed from: a */
    public static boolean m57124a(Context context, String str) {
        int i;
        try {
            i = context.getPackageManager().getApplicationInfo(str, 128).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            C4014b.m57130d(f11729a, "OCS not found");
            i = 0;
        }
        return i != 0;
    }
}
