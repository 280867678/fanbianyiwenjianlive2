package com.umeng.socialize.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p418c.C16310c;

/* renamed from: com.umeng.socialize.utils.d */
/* loaded from: classes5.dex */
public class C16505d {
    /* renamed from: g */
    private static SharedPreferences m22546g(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(C16310c.f50887a, 0);
    }

    /* renamed from: a */
    public static String m22561a(Context context) {
        SharedPreferences g = m22546g(context);
        if (g != null) {
            return g.getString("uid", null);
        }
        return null;
    }

    /* renamed from: b */
    public static long m22557b(Context context) {
        SharedPreferences g = m22546g(context);
        if (g != null) {
            return g.getLong(C16310c.f50910x, 0L);
        }
        return 0L;
    }

    /* renamed from: c */
    public static String m22554c(Context context) {
        SharedPreferences g = m22546g(context);
        if (g != null) {
            return g.getString(C16443b.f51504p, null);
        }
        return null;
    }

    /* renamed from: d */
    public static String m22552d(Context context) {
        SharedPreferences g = m22546g(context);
        if (g != null) {
            return g.getString(C16443b.f51494f, null);
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m22560a(Context context, String str) {
        SharedPreferences g = m22546g(context);
        if (g == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return g.edit().putString("uid", str).commit();
    }

    /* renamed from: b */
    public static boolean m22556b(Context context, String str) {
        SharedPreferences g = m22546g(context);
        if (g == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return g.edit().putString(C16443b.f51504p, str).commit();
    }

    /* renamed from: e */
    public static boolean m22550e(Context context) {
        SharedPreferences g = m22546g(context);
        return g != null && g.edit().putLong(C16310c.f50910x, System.currentTimeMillis()).commit();
    }

    /* renamed from: c */
    public static boolean m22553c(Context context, String str) {
        SharedPreferences g = m22546g(context);
        if (g == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return g.edit().putString(C16443b.f51494f, str).commit();
    }

    /* renamed from: d */
    public static String m22551d(Context context, String str) {
        return m22546g(context).getString(str, "");
    }

    /* renamed from: a */
    public static void m22558a(Context context, String str, String str2) {
        m22546g(context).edit().putString(str, str2).commit();
    }

    /* renamed from: a */
    public static int m22559a(Context context, String str, int i) {
        return m22546g(context).getInt(str, i);
    }

    /* renamed from: b */
    public static void m22555b(Context context, String str, int i) {
        m22546g(context).edit().putInt(str, i).commit();
    }

    /* renamed from: e */
    public static void m22549e(Context context, String str) {
        m22546g(context).edit().remove(str).commit();
    }

    /* renamed from: f */
    public static synchronized boolean m22547f(Context context, String str) {
        synchronized (C16505d.class) {
            SharedPreferences g = m22546g(context);
            if (g == null) {
                return false;
            }
            return g.edit().putString("shareboardconfig", str).commit();
        }
    }

    /* renamed from: f */
    public static synchronized String m22548f(Context context) {
        synchronized (C16505d.class) {
            SharedPreferences g = m22546g(context);
            if (g == null) {
                return null;
            }
            return g.getString("shareboardconfig", null);
        }
    }
}
