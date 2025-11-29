package com.amap.api.p213a.p214a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;

/* compiled from: SpUtil.java */
/* renamed from: com.amap.api.a.a.ld */
/* loaded from: classes.dex */
public final class C2185ld {
    /* renamed from: a */
    public static int m14118a(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, 200);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "SpUtil", "getPrefsInt");
            return 200;
        }
    }

    /* renamed from: a */
    public static String m14120a(Context context) {
        return context == null ? "00:00:00:00:00:00" : m14114b(context, "pref", "smac", "00:00:00:00:00:00");
    }

    /* renamed from: a */
    public static void m14119a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            m14117a(context, "pref", "smac", str);
        }
    }

    /* renamed from: a */
    private static void m14117a(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.putString(str2, str3);
            m14116a(edit);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "SpUtil", "setPrefsStr");
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static void m14116a(SharedPreferences.Editor editor) {
        if (editor != null) {
            if (Build.VERSION.SDK_INT >= 9) {
                editor.apply();
            } else {
                m14113b(editor);
            }
        }
    }

    /* renamed from: b */
    private static String m14114b(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "SpUtil", "getPrefsInt");
            return str3;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.amap.api.a.a.ld$1] */
    /* renamed from: b */
    private static void m14113b(final SharedPreferences.Editor editor) {
        try {
            new AsyncTask<Void, Void, Void>() { // from class: com.amap.api.a.a.ld.1
                /* renamed from: a */
                private Void m14112a() {
                    try {
                        if (editor == null) {
                            return null;
                        }
                        editor.commit();
                        return null;
                    } catch (Throwable th) {
                        C2184lb.m14130a(th, "SpUtil", "commit");
                        return null;
                    }
                }

                @Override // android.os.AsyncTask
                protected final /* synthetic */ Void doInBackground(Void[] voidArr) {
                    return m14112a();
                }
            }.execute(null, null, null);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "SpUtil", "commit1");
        }
    }

    /* renamed from: b */
    public static boolean m14115b(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, true);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "SpUtil", "getPrefsBoolean");
            return true;
        }
    }
}
