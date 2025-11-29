package com.xiaomi.push;

import android.content.Context;
import android.preference.PreferenceManager;
import java.util.Map;

/* renamed from: com.xiaomi.push.iw */
/* loaded from: classes3.dex */
public abstract class AbstractC17066iw {
    /* renamed from: a */
    public static void m19696a(Context context) {
    }

    /* renamed from: a */
    public static void m19694a(Map<String, String> map, String str, String str2) {
        if (map != null && str != null && str2 != null) {
            map.put(str, str2);
        }
    }

    /* renamed from: a */
    public static boolean m19695a(Context context, String str, boolean z) {
        m19696a(context);
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z);
    }

    /* renamed from: b */
    public static void m19693b(Context context, String str, boolean z) {
        m19696a(context);
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean(str, z).commit();
    }
}
