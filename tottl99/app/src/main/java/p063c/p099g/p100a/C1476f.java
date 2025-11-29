package p063c.p099g.p100a;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: c.g.a.f */
/* loaded from: classes.dex */
public class C1476f {

    /* renamed from: a */
    static boolean f6915a = true;

    /* renamed from: a */
    public static void m7484a(String str) {
        if (!f6915a || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e("HttpProxyCacheDebuger", str);
    }

    /* renamed from: b */
    public static void m7485b(String str, Exception exc) {
        if (f6915a) {
            if (!TextUtils.isEmpty(str)) {
                Log.e("HttpProxyCacheDebuger", str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m7486c(String str, String str2) {
        if (!f6915a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, str2);
    }

    /* renamed from: d */
    public static void m7487d(String str) {
        m7488e("HttpProxyCacheDebuger", str);
    }

    /* renamed from: e */
    public static void m7488e(String str, String str2) {
        if (!f6915a || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2);
    }

    /* renamed from: f */
    public static void m7489f(String str) {
        m7490g("HttpProxyCacheDebuger", str);
    }

    /* renamed from: g */
    public static void m7490g(String str, String str2) {
        if (!f6915a || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, str2);
    }
}
