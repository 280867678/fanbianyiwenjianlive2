package com.coloros.ocs.base.p026a;

import android.content.Context;
import android.content.pm.PackageManager;

/* renamed from: com.coloros.ocs.base.a.d */
/* loaded from: classes6.dex */
public class C1606d {

    /* renamed from: a */
    private static final String f931a = "d";

    /* renamed from: a */
    public static boolean m1863a(Context context, String str) {
        int i;
        try {
            i = context.getPackageManager().getApplicationInfo(str, 128).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            C1604b.m1868d(f931a, "OCS not found");
            i = 0;
        }
        return i != 0;
    }
}
