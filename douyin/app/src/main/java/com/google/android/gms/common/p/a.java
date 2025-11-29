package com.google.android.gms.common.p;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.v;

@KeepForSdk
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static Context f6059a;

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f6060b;

    @KeepForSdk
    public static synchronized boolean a(Context context) {
        synchronized (a.class) {
            Context applicationContext = context.getApplicationContext();
            if (f6059a == null || f6060b == null || f6059a != applicationContext) {
                f6060b = null;
                if (v.n()) {
                    f6060b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        f6060b = true;
                    } catch (ClassNotFoundException unused) {
                        f6060b = false;
                    }
                }
                f6059a = applicationContext;
                return f6060b.booleanValue();
            }
            return f6060b.booleanValue();
        }
    }
}
