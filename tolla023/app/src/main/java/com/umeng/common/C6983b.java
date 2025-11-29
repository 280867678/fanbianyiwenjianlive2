package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* renamed from: com.umeng.common.b */
/* loaded from: classes2.dex */
public final class C6983b {

    /* renamed from: a */
    private static C6983b f28406a = null;

    /* renamed from: b */
    private static Context f28407b = null;

    /* renamed from: c */
    private static String f28408c = null;

    /* renamed from: d */
    private static final String f28409d = "mobclick_agent_user_";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.common.b$a */
    /* loaded from: classes2.dex */
    public static final class C6984a {

        /* renamed from: a */
        private static final C6983b f28410a = new C6983b();

        private C6984a() {
        }
    }

    /* renamed from: a */
    public static synchronized C6983b m3539a(Context context) {
        C6983b c6983b;
        synchronized (C6983b.class) {
            if (f28407b == null && context != null) {
                f28407b = context.getApplicationContext();
            }
            if (f28407b != null) {
                f28408c = context.getPackageName();
            }
            c6983b = C6984a.f28410a;
        }
        return c6983b;
    }

    /* renamed from: a */
    public static String m3537a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null) ? "" : sharedPreferences.getString(str2, "");
    }

    /* renamed from: a */
    public static void m3538a(Context context, String str) {
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences(str, 0).edit();
        edit.remove("debugkey");
        edit.remove(AnalyticsConfig.RTD_PERIOD);
        edit.remove(AnalyticsConfig.RTD_START_TIME);
        edit.clear();
        edit.commit();
    }

    /* renamed from: a */
    public static void m3536a(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.putString(str2, str3);
        edit.commit();
    }

    /* renamed from: e */
    private SharedPreferences m3530e() {
        Context context = f28407b;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f28409d + f28408c, 0);
    }

    /* renamed from: a */
    public void m3540a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28407b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public void m3535a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28407b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m3534a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = m3530e().edit();
        edit.putString("au_p", str);
        edit.putString("au_u", str2);
        edit.commit();
    }

    /* renamed from: a */
    public String[] m3541a() {
        SharedPreferences m3530e = m3530e();
        if (m3530e != null) {
            String string = m3530e.getString("au_p", null);
            String string2 = m3530e.getString("au_u", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return new String[]{string, string2};
            }
            return null;
        }
        return null;
    }

    /* renamed from: b */
    public void m3533b() {
        SharedPreferences m3530e = m3530e();
        if (m3530e != null) {
            m3530e.edit().remove("au_p").remove("au_u").commit();
        }
    }

    /* renamed from: c */
    public String m3532c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28407b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: d */
    public int m3531d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f28407b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }
}
