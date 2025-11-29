package com.wasai.apk.p430e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* renamed from: com.wasai.apk.e.a */
/* loaded from: classes2.dex */
public class ConfigerManagner {

    /* renamed from: a */
    private static ConfigerManagner f22318a;

    /* renamed from: b */
    private static Context f22319b;

    private ConfigerManagner(Context context) {
        f22319b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static ConfigerManagner m4185a(Context context) {
        if (f22318a == null) {
            f22318a = new ConfigerManagner(context);
        }
        return f22318a;
    }

    /* renamed from: a */
    private SharedPreferences m4186a() {
        return PreferenceManager.getDefaultSharedPreferences(f22319b);
    }

    /* renamed from: a */
    public boolean m4183a(String str, String str2) {
        return m4186a().edit().putString(str, str2).commit();
    }

    /* renamed from: a */
    public String m4184a(String str) {
        return m4186a().getString(str, "");
    }
}
