package com.google.android.ads.z__;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;

/* renamed from: com.google.android.ads.z__.i */
/* loaded from: classes8.dex */
public class C1062i {
    /* renamed from: a */
    public static boolean m1005a(Context context) {
        if (Build.VERSION.SDK_INT >= 17) {
            return Settings.Global.getInt(context.getContentResolver(), "adb_enabled") == 1;
        }
        if (Build.VERSION.SDK_INT >= 3) {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled") == 1;
        }
        throw new Settings.SettingNotFoundException("adb_enabled");
    }
}
