package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import tencent.p583s1.outline;

/* renamed from: com.umeng.analytics.pro.z */
/* loaded from: classes.dex */
public final class SPHelper {

    /* renamed from: a */
    private static SPHelper f3855a = null;

    /* renamed from: b */
    private static Context f3856b = null;

    /* renamed from: c */
    private static String f3857c = null;

    /* renamed from: d */
    private static final String f3858d = "mobclick_agent_user_";

    /* compiled from: SPHelper.java */
    /* renamed from: com.umeng.analytics.pro.z$a */
    /* loaded from: classes.dex */
    public static final class C0646a {

        /* renamed from: a */
        private static final SPHelper f3859a = new SPHelper();

        private C0646a() {
        }
    }

    /* renamed from: a */
    public static synchronized SPHelper m11036a(Context context) {
        SPHelper zVar;
        synchronized (SPHelper.class) {
            if (f3856b == null && context != null) {
                f3856b = context.getApplicationContext();
            }
            if (f3856b != null) {
                f3857c = context.getPackageName();
            }
            zVar = C0646a.f3859a;
        }
        return zVar;
    }

    /* renamed from: e */
    private SharedPreferences m11030e() {
        Context context = f3856b;
        if (context == null) {
            return null;
        }
        StringBuilder T = outline.m3646T(f3858d);
        T.append(f3857c);
        return context.getSharedPreferences(T.toString(), 0);
    }

    /* renamed from: b */
    public void m11033b() {
        SharedPreferences e = m11030e();
        if (e != null) {
            e.edit().remove("au_p").remove("au_u").commit();
        }
    }

    /* renamed from: c */
    public String m11032c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3856b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: d */
    public int m11031d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3856b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: a */
    public void m11034a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor edit = m11030e().edit();
            edit.putString("au_p", str);
            edit.putString("au_u", str2);
            edit.commit();
        }
    }

    /* renamed from: a */
    public String[] m11038a() {
        SharedPreferences e = m11030e();
        if (e == null) {
            return null;
        }
        String string = e.getString("au_p", null);
        String string2 = e.getString("au_u", null);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return null;
        }
        return new String[]{string, string2};
    }

    /* renamed from: a */
    public void m11035a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3856b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m11037a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3856b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }
}
