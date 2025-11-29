package com.xiaomi.push;

import android.content.Context;
import android.preference.PreferenceManager;
import java.util.Map;

/* renamed from: com.xiaomi.push.n */
/* loaded from: classes2.dex */
public abstract class AbstractC6615n {
    /* renamed from: a */
    public static void m923a(Context context) {
    }

    /* renamed from: a */
    public static void m922a(Context context, String str, boolean z) {
        m923a(context);
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean(str, z).commit();
    }

    /* renamed from: a */
    public static void m920a(Map<String, String> map, String str, String str2) {
        if (map != null && str != null && str2 != null) {
            map.put(str, str2);
        }
    }

    /* renamed from: a */
    public static boolean m921a(Context context, String str, boolean z) {
        m923a(context);
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z);
    }
}
