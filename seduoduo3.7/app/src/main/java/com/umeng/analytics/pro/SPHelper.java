package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* renamed from: com.umeng.analytics.pro.z */
/* loaded from: classes2.dex */
public final class SPHelper {

    /* renamed from: a */
    public static Context f34257a;

    /* renamed from: b */
    public static String f34258b;

    /* compiled from: SPHelper.java */
    /* renamed from: com.umeng.analytics.pro.z$a */
    /* loaded from: classes2.dex */
    private static final class C4981a {

        /* renamed from: a */
        public static final SPHelper f34259a = new SPHelper();
    }

    /* renamed from: a */
    public static synchronized SPHelper m7180a(Context context) {
        SPHelper zVar;
        synchronized (SPHelper.class) {
            if (f34257a == null && context != null) {
                f34257a = context.getApplicationContext();
            }
            if (f34257a != null) {
                f34258b = context.getPackageName();
            }
            zVar = C4981a.f34259a;
        }
        return zVar;
    }

    /* renamed from: b */
    public void m7178b() {
        SharedPreferences e = m7175e();
        if (e != null) {
            e.edit().remove("au_p").remove("au_u").commit();
        }
    }

    /* renamed from: c */
    public String m7177c() {
        SharedPreferences a = PreferenceWrapper.m6519a(f34257a);
        if (a != null) {
            return a.getString("st", null);
        }
        return null;
    }

    /* renamed from: d */
    public int m7176d() {
        SharedPreferences a = PreferenceWrapper.m6519a(f34257a);
        if (a != null) {
            return a.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: e */
    public final SharedPreferences m7175e() {
        Context context = f34257a;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("mobclick_agent_user_" + f34258b, 0);
    }

    /* renamed from: a */
    public void m7179a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor edit = m7175e().edit();
            edit.putString("au_p", str);
            edit.putString("au_u", str2);
            edit.commit();
        }
    }

    /* renamed from: a */
    public String[] m7181a() {
        SharedPreferences e = m7175e();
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
}
