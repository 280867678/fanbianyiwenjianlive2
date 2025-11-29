package cn.jiguang.p132v;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p135y.C1286e;

/* renamed from: cn.jiguang.v.a */
/* loaded from: classes.dex */
public class C1270a {

    /* renamed from: a */
    private static SharedPreferences f6390a;

    /* renamed from: a */
    public static String m18960a(Context context) {
        return m18952b(context, "number_version", "1.3.0");
    }

    /* renamed from: a */
    public static String m18959a(Context context, int i) {
        if (i < 0 || i >= 3) {
            return C1286e.f6431a;
        }
        return m18952b(context, "number_url" + i, C1286e.f6431a);
    }

    /* renamed from: a */
    public static void m18958a(Context context, int i, String str) {
        if (i >= 0 && i < 3) {
            m18956a(context, "number_url" + i, str);
        }
    }

    /* renamed from: a */
    public static void m18957a(Context context, String str) {
        m18956a(context, "number_version", str);
    }

    /* renamed from: a */
    public static void m18956a(Context context, String str, String str2) {
        m18944h(context).edit().putString(str, C1232d.m19089g(str2)).apply();
    }

    /* renamed from: a */
    public static void m18955a(Context context, boolean z) {
        m18944h(context).edit().putBoolean("nb_upload", z).apply();
    }

    /* renamed from: b */
    public static String m18954b(Context context) {
        return m18952b(context, "number_appid", "7");
    }

    /* renamed from: b */
    public static String m18952b(Context context, String str, String str2) {
        String string = m18944h(context).getString(str, "");
        if (C1189g.m19424a(string)) {
            return str2;
        }
        String h = C1232d.m19086h(string);
        return !TextUtils.isEmpty(h) ? h : str2;
    }

    /* renamed from: b */
    public static void m18953b(Context context, String str) {
        m18956a(context, "number_appid", str);
    }

    /* renamed from: c */
    public static String m18951c(Context context) {
        return m18952b(context, "number_appsecret", "2b90de0f1f88eaf49593f1d827b19c63");
    }

    /* renamed from: c */
    public static void m18950c(Context context, String str) {
        m18956a(context, "number_appsecret", str);
    }

    /* renamed from: d */
    public static String m18949d(Context context) {
        String a = C1286e.m18871a(context);
        if (C1189g.m19424a(a)) {
            a = "number_num";
        }
        return m18952b(context, a, "");
    }

    /* renamed from: d */
    public static void m18948d(Context context, String str) {
        String a = C1286e.m18871a(context);
        if (C1189g.m19424a(a)) {
            a = "number_num";
        }
        m18956a(context, a, str);
    }

    /* renamed from: e */
    public static boolean m18947e(Context context) {
        return m18944h(context).getBoolean("nb_upload", false);
    }

    /* renamed from: f */
    public static void m18946f(Context context) {
        m18944h(context).edit().putLong("nb_lasttime", System.currentTimeMillis()).apply();
    }

    /* renamed from: g */
    private static void m18945g(Context context) {
        f6390a = context.getSharedPreferences("cn.jiguang.common.pn", 0);
    }

    /* renamed from: h */
    private static SharedPreferences m18944h(Context context) {
        if (f6390a == null) {
            m18945g(context);
        }
        return f6390a;
    }
}
