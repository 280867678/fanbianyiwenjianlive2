package p063c.p099g.p100a;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: c.g.a.f */
/* loaded from: classes.dex */
public class C1509f {

    /* renamed from: a */
    static boolean f6926a = true;

    /* renamed from: a */
    public static void m21597a(String str) {
        if (!f6926a || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e("HttpProxyCacheDebuger", str);
    }

    /* renamed from: b */
    public static void m21596b(String str, Exception exc) {
        if (f6926a) {
            if (!TextUtils.isEmpty(str)) {
                Log.e("HttpProxyCacheDebuger", str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m21595c(String str, String str2) {
        if (!f6926a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, str2);
    }

    /* renamed from: d */
    public static void m21594d(String str) {
        m21593e("HttpProxyCacheDebuger", str);
    }

    /* renamed from: e */
    public static void m21593e(String str, String str2) {
        if (!f6926a || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2);
    }

    /* renamed from: f */
    public static void m21592f(String str) {
        m21591g("HttpProxyCacheDebuger", str);
    }

    /* renamed from: g */
    public static void m21591g(String str, String str2) {
        if (!f6926a || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, str2);
    }
}
