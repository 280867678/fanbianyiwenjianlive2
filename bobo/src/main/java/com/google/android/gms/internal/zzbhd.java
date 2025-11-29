package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.common.util.zzq;

public final class zzbhd {
    private static Context zzgfe;
    private static Boolean zzgff;

    public static synchronized boolean zzcz(Context context) {
        boolean z;
        synchronized (zzbhd.class) {
            Context applicationContext = context.getApplicationContext();
            if (zzgfe == null || zzgff == null || zzgfe != applicationContext) {
                zzgff = null;
                if (zzq.isAtLeastO()) {
                    z = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        zzgff = true;
                    } catch (ClassNotFoundException unused) {
                        z = false;
                    }
                    zzgfe = applicationContext;
                    return zzgff.booleanValue();
                }
                zzgff = z;
                zzgfe = applicationContext;
                return zzgff.booleanValue();
            }
            return zzgff.booleanValue();
        }
    }
}
