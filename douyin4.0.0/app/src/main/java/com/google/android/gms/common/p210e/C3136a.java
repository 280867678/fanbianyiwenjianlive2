package com.google.android.gms.common.p210e;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C3335v;

@KeepForSdk
/* renamed from: com.google.android.gms.common.e.a */
/* loaded from: classes.dex */
public class C3136a {

    /* renamed from: a */
    private static Context f21349a;

    /* renamed from: b */
    private static Boolean f21350b;

    @KeepForSdk
    /* renamed from: a */
    public static synchronized boolean m21767a(Context context) {
        synchronized (C3136a.class) {
            Context applicationContext = context.getApplicationContext();
            if (f21349a == null || f21350b == null || f21349a != applicationContext) {
                f21350b = null;
                if (C3335v.m20981n()) {
                    f21350b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        f21350b = true;
                    } catch (ClassNotFoundException unused) {
                        f21350b = false;
                    }
                }
                f21349a = applicationContext;
                return f21350b.booleanValue();
            }
            return f21350b.booleanValue();
        }
    }
}
