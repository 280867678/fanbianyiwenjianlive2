package e.g.a;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: HttpProxyCacheDebuger.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8796a = true;

    public static void a(String str) {
        if (f8796a && !TextUtils.isEmpty(str)) {
            Log.e("HttpProxyCacheDebuger", str);
        }
    }

    public static void b(String str, String str2) {
        if (f8796a && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.i(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f8796a && str2 != null && !TextUtils.isEmpty(str2)) {
            Log.w(str, str2);
        }
    }

    public static void a(String str, String str2) {
        if (f8796a && !TextUtils.isEmpty(str2)) {
            Log.e(str, str2);
        }
    }

    public static void b(String str) {
        b("HttpProxyCacheDebuger", str);
    }

    public static void c(String str) {
        c("HttpProxyCacheDebuger", str);
    }

    public static void a(String str, Exception exc) {
        if (f8796a) {
            if (!TextUtils.isEmpty(str)) {
                Log.e("HttpProxyCacheDebuger", str);
            }
            exc.printStackTrace();
        }
    }
}
