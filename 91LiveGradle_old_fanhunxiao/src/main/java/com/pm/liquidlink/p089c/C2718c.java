package com.pm.liquidlink.p089c;

import android.util.Log;

/* renamed from: com.pm.liquidlink.c.c */
public class C2718c {

    /* renamed from: a */
    public static boolean f1804a;

    /* renamed from: a */
    public static void m2091a(String str, Object... objArr) {
        if (f1804a) {
            Log.i("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: b */
    public static void m2092b(String str, Object... objArr) {
        if (f1804a) {
            Log.d("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: c */
    public static void m2093c(String str, Object... objArr) {
        if (f1804a) {
            Log.w("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m2094d(String str, Object... objArr) {
        if (f1804a) {
            Log.e("LiquidLink", String.format(str, objArr));
        }
    }
}
