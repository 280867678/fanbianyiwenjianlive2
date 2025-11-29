package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* renamed from: com.umeng.common.b */
/* loaded from: classes.dex */
public final class C6641b {

    /* renamed from: a */
    private static C6641b f27648a = null;

    /* renamed from: b */
    private static Context f27649b = null;

    /* renamed from: c */
    private static String f27650c = null;

    /* renamed from: d */
    private static final String f27651d = "mobclick_agent_user_";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.common.b$a */
    /* loaded from: classes.dex */
    public static final class C6642a {

        /* renamed from: a */
        private static final C6641b f27652a = new C6641b();

        private C6642a() {
        }
    }

    /* renamed from: a */
    public static synchronized C6641b m3410a(Context context) {
        C6641b c6641b;
        synchronized (C6641b.class) {
            if (f27649b == null && context != null) {
                f27649b = context.getApplicationContext();
            }
            if (f27649b != null) {
                f27650c = context.getPackageName();
            }
            c6641b = C6642a.f27652a;
        }
        return c6641b;
    }

    /* renamed from: a */
    public static String m3408a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null) ? "" : sharedPreferences.getString(str2, "");
    }

    /* renamed from: a */
    public static void m3409a(Context context, String str) {
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences(str, 0).edit();
        edit.remove("debugkey");
        edit.remove(AnalyticsConfig.RTD_PERIOD);
        edit.remove(AnalyticsConfig.RTD_START_TIME);
        edit.clear();
        edit.commit();
    }

    /* renamed from: a */
    public static void m3407a(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.putString(str2, str3);
        edit.commit();
    }

    /* renamed from: e */
    private SharedPreferences m3401e() {
        Context context = f27649b;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f27651d + f27650c, 0);
    }

    /* renamed from: a */
    public void m3411a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27649b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public void m3406a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27649b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m3405a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = m3401e().edit();
        edit.putString("au_p", str);
        edit.putString("au_u", str2);
        edit.commit();
    }

    /* renamed from: a */
    public String[] m3412a() {
        SharedPreferences m3401e = m3401e();
        if (m3401e != null) {
            String string = m3401e.getString("au_p", null);
            String string2 = m3401e.getString("au_u", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return new String[]{string, string2};
            }
            return null;
        }
        return null;
    }

    /* renamed from: b */
    public void m3404b() {
        SharedPreferences m3401e = m3401e();
        if (m3401e != null) {
            m3401e.edit().remove("au_p").remove("au_u").commit();
        }
    }

    /* renamed from: c */
    public String m3403c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27649b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: d */
    public int m3402d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27649b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }
}
