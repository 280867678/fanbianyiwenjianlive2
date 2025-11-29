package cn.jiguang.e;

import android.util.Log;

/* loaded from: classes.dex */
public final class a {
    public static boolean a = true;
    private String b;

    private a() {
        this.b = "";
    }

    public a(String str) {
        this.b = "";
        this.b = "JIGUANG-" + str;
    }

    private static boolean a(int i) {
        return i >= 3;
    }

    public final void a(String str, String str2, Throwable th) {
        if (a && cn.jiguang.d.a.b && a(3)) {
            String str3 = this.b;
            Log.d(str3, "[" + str + "] " + str2, th);
        }
    }

    public final void b(String str, String str2, Throwable th) {
        if (a && cn.jiguang.d.a.b && a(4)) {
            String str3 = this.b;
            Log.i(str3, "[" + str + "] " + str2, th);
        }
    }

    public final void c(String str, String str2, Throwable th) {
        if (a && cn.jiguang.d.a.b && a(5)) {
            String str3 = this.b;
            Log.w(str3, "[" + str + "] " + str2, th);
        }
    }

    public final void d(String str, String str2, Throwable th) {
        if (a && a(6)) {
            String str3 = this.b;
            Log.e(str3, "[" + str + "] " + str2, th);
        }
    }
}
