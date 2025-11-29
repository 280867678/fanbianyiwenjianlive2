package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* renamed from: com.umeng.common.b */
/* loaded from: classes.dex */
public final class C6614b {

    /* renamed from: a */
    private static C6614b f24802a = null;

    /* renamed from: b */
    private static Context f24803b = null;

    /* renamed from: c */
    private static String f24804c = null;

    /* renamed from: d */
    private static final String f24805d = "mobclick_agent_user_";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.common.b$a */
    /* loaded from: classes.dex */
    public static final class C6615a {

        /* renamed from: a */
        private static final C6614b f24806a = new C6614b();

        private C6615a() {
        }
    }

    /* renamed from: a */
    public static synchronized C6614b m28852a(Context context) {
        C6614b c6614b;
        synchronized (C6614b.class) {
            if (f24803b == null && context != null) {
                f24803b = context.getApplicationContext();
            }
            if (f24803b != null) {
                f24804c = context.getPackageName();
            }
            c6614b = C6615a.f24806a;
        }
        return c6614b;
    }

    /* renamed from: a */
    public static String m28853a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null) ? "" : sharedPreferences.getString(str2, "");
    }

    /* renamed from: a */
    public static void m28854a(Context context, String str) {
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences(str, 0).edit();
        edit.remove("debugkey");
        edit.remove(AnalyticsConfig.RTD_PERIOD);
        edit.remove(AnalyticsConfig.RTD_START_TIME);
        edit.clear();
        edit.commit();
    }

    /* renamed from: a */
    public static void m28855a(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.putString(str2, str3);
        edit.commit();
    }

    /* renamed from: e */
    private SharedPreferences m28856e() {
        Context context = f24803b;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f24805d + f24804c, 0);
    }

    /* renamed from: a */
    public void mo23922a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24803b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public void mo23923a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24803b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void mo23924a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = m28856e().edit();
        edit.putString("au_p", str);
        edit.putString("au_u", str2);
        edit.commit();
    }

    /* renamed from: a */
    public String[] mo23925a() {
        SharedPreferences m28856e = m28856e();
        if (m28856e != null) {
            String string = m28856e.getString("au_p", null);
            String string2 = m28856e.getString("au_u", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return new String[]{string, string2};
            }
            return null;
        }
        return null;
    }

    /* renamed from: b */
    public void mo23926b() {
        SharedPreferences m28856e = m28856e();
        if (m28856e != null) {
            m28856e.edit().remove("au_p").remove("au_u").commit();
        }
    }

    /* renamed from: c */
    public String mo23927c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24803b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: d */
    public int mo23928d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24803b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }
}
