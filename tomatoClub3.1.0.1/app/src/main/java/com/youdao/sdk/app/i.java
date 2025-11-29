package com.youdao.sdk.app;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class i {
    private static i a = null;
    public static String b = null;
    private static boolean c = false;
    private static Context d;

    static {
        System.loadLibrary("dict-parser");
    }

    private i(Context context, String str) {
        d = context.getApplicationContext();
        b = str;
        if (!e.a.equals("oppo")) {
            b();
        }
    }

    public static void a(Context context, String str) {
        if (a == null || d == null || TextUtils.isEmpty(str)) {
            a = new i(context, str);
        }
    }

    private void b() {
        f.a(d);
        f.a();
        a.b(d);
    }

    public static boolean c() {
        return c;
    }

    public static Context a() {
        return d;
    }
}
