package e.j.a.a.w0;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: Log.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public static int f10878a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f10879b = true;

    public static void a(String str, String str2) {
        if (f10878a == 0) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2, @Nullable Throwable th) {
        if (!f10879b) {
            d(str, a(str2, th));
        }
        if (f10878a <= 2) {
            Log.w(str, str2, th);
        }
    }

    public static void c(String str, String str2) {
        if (f10878a <= 1) {
            Log.i(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (f10878a <= 2) {
            Log.w(str, str2);
        }
    }

    public static void a(String str, String str2, @Nullable Throwable th) {
        if (!f10879b) {
            b(str, a(str2, th));
        }
        if (f10878a <= 3) {
            Log.e(str, str2, th);
        }
    }

    public static void b(String str, String str2) {
        if (f10878a <= 3) {
            Log.e(str, str2);
        }
    }

    public static String a(String str, @Nullable Throwable th) {
        if (th == null) {
            return str;
        }
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return str;
        }
        return str + " - " + message;
    }
}
