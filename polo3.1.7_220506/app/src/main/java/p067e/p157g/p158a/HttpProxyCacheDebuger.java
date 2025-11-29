package p067e.p157g.p158a;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: e.g.a.f */
/* loaded from: classes.dex */
public class HttpProxyCacheDebuger {

    /* renamed from: a */
    public static boolean f13277a = true;

    /* renamed from: a */
    public static void m8961a(String str) {
        if (f13277a && !TextUtils.isEmpty(str)) {
            Log.e("HttpProxyCacheDebuger", str);
        }
    }

    /* renamed from: b */
    public static void m8957b(String str, String str2) {
        if (f13277a && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m8955c(String str, String str2) {
        if (f13277a && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    /* renamed from: a */
    public static void m8959a(String str, String str2) {
        if (f13277a && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    /* renamed from: b */
    public static void m8958b(String str) {
        m8957b("HttpProxyCacheDebuger", str);
    }

    /* renamed from: c */
    public static void m8956c(String str) {
        m8955c("HttpProxyCacheDebuger", str);
    }

    /* renamed from: a */
    public static void m8960a(String str, Exception exc) {
        if (f13277a) {
            if (!TextUtils.isEmpty(str)) {
                Log.e("HttpProxyCacheDebuger", str);
            }
            exc.printStackTrace();
        }
    }
}
