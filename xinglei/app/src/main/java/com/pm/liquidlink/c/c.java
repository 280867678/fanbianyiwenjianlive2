package com.pm.liquidlink.c;

import android.util.Log;

/* loaded from: classes7.dex */
public class c {
    public static boolean a;

    public static void a(String str, Object... objArr) {
        if (a) {
            Log.i("LiquidLink", String.format(str, objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        if (a) {
            Log.d("LiquidLink", String.format(str, objArr));
        }
    }

    public static void c(String str, Object... objArr) {
        if (a) {
            Log.w("LiquidLink", String.format(str, objArr));
        }
    }

    public static void d(String str, Object... objArr) {
        if (a) {
            Log.e("LiquidLink", String.format(str, objArr));
        }
    }
}
