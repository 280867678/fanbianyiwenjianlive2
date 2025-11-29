package com.lody.virtual.sandxposed;

import android.content.SharedPreferences;
import com.lody.virtual.client.core.VirtualCore;

/* loaded from: classes2.dex */
public class XposedModuleProfile {
    public static SharedPreferences config = VirtualCore.get().getContext().getSharedPreferences("xposed_config", 0);

    public static void enableModule(String str, boolean z) {
        config.edit().putBoolean(str, z).apply();
    }

    public static void enbaleXposed(boolean z) {
        config.edit().putBoolean("xposed_enable", z).apply();
    }

    public static boolean isModuleEnable(String str) {
        return config.getBoolean(str, true);
    }

    public static boolean isXposedEnable() {
        return config.getBoolean("xposed_enable", true);
    }
}
