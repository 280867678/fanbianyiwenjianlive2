package p063c.p099g.p100a;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: c.g.a.f */
/* loaded from: classes.dex */
public class C1494f {

    /* renamed from: a */
    static boolean f6921a = true;

    /* renamed from: a */
    public static void m20567a(String str) {
        if (!f6921a || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e("HttpProxyCacheDebuger", str);
    }

    /* renamed from: b */
    public static void m20566b(String str, Exception exc) {
        if (f6921a) {
            if (!TextUtils.isEmpty(str)) {
                Log.e("HttpProxyCacheDebuger", str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m20565c(String str, String str2) {
        if (!f6921a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, str2);
    }

    /* renamed from: d */
    public static void m20564d(String str) {
        m20563e("HttpProxyCacheDebuger", str);
    }

    /* renamed from: e */
    public static void m20563e(String str, String str2) {
        if (!f6921a || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2);
    }

    /* renamed from: f */
    public static void m20562f(String str) {
        m20561g("HttpProxyCacheDebuger", str);
    }

    /* renamed from: g */
    public static void m20561g(String str, String str2) {
        if (!f6921a || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, str2);
    }
}
