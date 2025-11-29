package com.p232b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;

/* compiled from: SpUtil.java */
/* renamed from: com.b.ct */
/* loaded from: classes.dex */
public final class C2611ct {
    /* renamed from: a */
    public static void m12022a(Context context, String str, String str2, int i) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.putInt(str2, i);
            m12018a(edit);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "setPrefsInt");
        }
    }

    /* renamed from: a */
    public static void m12021a(Context context, String str, String str2, long j) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.putLong(str2, j);
            m12018a(edit);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "setPrefsLong");
        }
    }

    /* renamed from: a */
    public static void m12020a(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.putString(str2, str3);
            m12018a(edit);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "setPrefsStr");
        }
    }

    /* renamed from: a */
    public static void m12019a(Context context, String str, String str2, boolean z) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.putBoolean(str2, z);
            m12018a(edit);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "updatePrefsBoolean");
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.b.ct$1] */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m12018a(final SharedPreferences.Editor editor) {
        if (editor != null) {
            if (Build.VERSION.SDK_INT >= 9) {
                editor.apply();
                return;
            }
            try {
                new AsyncTask<Void, Void, Void>() { // from class: com.b.ct.1
                    /* renamed from: a */
                    private Void m12013a() {
                        try {
                            if (editor == null) {
                                return null;
                            }
                            editor.commit();
                            return null;
                        } catch (Throwable th) {
                            C2607cm.m12093a(th, "SpUtil", "commit");
                            return null;
                        }
                    }

                    @Override // android.os.AsyncTask
                    protected final /* synthetic */ Void doInBackground(Void[] voidArr) {
                        return m12013a();
                    }
                }.execute(null, null, null);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "SpUtil", "commit1");
            }
        }
    }

    /* renamed from: b */
    public static int m12017b(Context context, String str, String str2, int i) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "getPrefsInt");
            return i;
        }
    }

    /* renamed from: b */
    public static long m12016b(Context context, String str, String str2, long j) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, j);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "getPrefsLong");
            return j;
        }
    }

    /* renamed from: b */
    public static String m12015b(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "getPrefsInt");
            return str3;
        }
    }

    /* renamed from: b */
    public static boolean m12014b(Context context, String str, String str2, boolean z) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SpUtil", "getPrefsBoolean");
            return z;
        }
    }
}
