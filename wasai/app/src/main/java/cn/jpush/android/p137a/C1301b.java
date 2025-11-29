package cn.jpush.android.p137a;

import android.content.Context;

/* renamed from: cn.jpush.android.a.b */
/* loaded from: classes.dex */
public final class C1301b extends AbstractC1300a {
    /* renamed from: a */
    public static void m18788a(String str) {
        m18792a("key_token", str);
    }

    /* renamed from: b */
    public static String m18787b(Context context) {
        m18793a(context);
        return m18790b("key_token", "");
    }

    /* renamed from: c */
    public static boolean m18786c(Context context) {
        m18793a(context);
        return m18789b("first_request", true).booleanValue();
    }

    /* renamed from: d */
    public static void m18785d(Context context) {
        m18793a(context);
        m18791a("first_request", false);
    }
}
