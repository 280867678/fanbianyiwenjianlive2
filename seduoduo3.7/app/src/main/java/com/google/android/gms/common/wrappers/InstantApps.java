package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;

@KeepForSdk
/* loaded from: classes.dex */
public class InstantApps {

    /* renamed from: a */
    public static Context f20113a;

    /* renamed from: b */
    public static Boolean f20114b;

    @KeepForSdk
    /* renamed from: a */
    public static synchronized boolean m24722a(Context context) {
        synchronized (InstantApps.class) {
            Context applicationContext = context.getApplicationContext();
            if (f20113a == null || f20114b == null || f20113a != applicationContext) {
                f20114b = null;
                if (PlatformVersion.m24739g()) {
                    f20114b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        f20114b = true;
                    } catch (ClassNotFoundException unused) {
                        f20114b = false;
                    }
                }
                f20113a = applicationContext;
                return f20114b.booleanValue();
            }
            return f20114b.booleanValue();
        }
    }
}
