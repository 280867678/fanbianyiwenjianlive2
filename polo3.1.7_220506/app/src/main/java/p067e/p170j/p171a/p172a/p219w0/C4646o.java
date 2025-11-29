package p067e.p170j.p171a.p172a.p219w0;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: Log.java */
/* renamed from: e.j.a.a.w0.o */
/* loaded from: classes.dex */
public final class C4646o {

    /* renamed from: a */
    public static int f16442a = 0;

    /* renamed from: b */
    public static boolean f16443b = true;

    /* renamed from: a */
    public static void m6188a(String str, String str2) {
        if (f16442a == 0) {
            Log.d(str, str2);
        }
    }

    /* renamed from: b */
    public static void m6184b(String str, String str2, @Nullable Throwable th) {
        if (!f16443b) {
            m6182d(str, m6186a(str2, th));
        }
        if (f16442a <= 2) {
            Log.w(str, str2, th);
        }
    }

    /* renamed from: c */
    public static void m6183c(String str, String str2) {
        if (f16442a <= 1) {
            Log.i(str, str2);
        }
    }

    /* renamed from: d */
    public static void m6182d(String str, String str2) {
        if (f16442a <= 2) {
            Log.w(str, str2);
        }
    }

    /* renamed from: a */
    public static void m6187a(String str, String str2, @Nullable Throwable th) {
        if (!f16443b) {
            m6185b(str, m6186a(str2, th));
        }
        if (f16442a <= 3) {
            Log.e(str, str2, th);
        }
    }

    /* renamed from: b */
    public static void m6185b(String str, String str2) {
        if (f16442a <= 3) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static String m6186a(String str, @Nullable Throwable th) {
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
