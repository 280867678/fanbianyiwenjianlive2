package com.pm.liquidlink.c;

import android.util.Log;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f643a;

    public static void a(String str, Object... objArr) {
        if (f643a) {
            Log.i("LiquidLink", String.format(str, objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        if (f643a) {
            Log.d("LiquidLink", String.format(str, objArr));
        }
    }

    public static void c(String str, Object... objArr) {
        if (f643a) {
            Log.w("LiquidLink", String.format(str, objArr));
        }
    }

    public static void d(String str, Object... objArr) {
        if (f643a) {
            Log.e("LiquidLink", String.format(str, objArr));
        }
    }
}
