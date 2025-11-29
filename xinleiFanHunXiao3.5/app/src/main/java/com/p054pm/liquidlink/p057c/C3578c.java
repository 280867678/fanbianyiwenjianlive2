package com.p054pm.liquidlink.p057c;

import android.util.Log;

/* renamed from: com.pm.liquidlink.c.c */
/* loaded from: classes8.dex */
public class C3578c {

    /* renamed from: a */
    public static boolean f1495a = false;

    /* renamed from: a */
    public static void m1264a(String str, Object... objArr) {
        if (f1495a) {
            Log.i("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: b */
    public static void m1263b(String str, Object... objArr) {
        if (f1495a) {
            Log.d("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: c */
    public static void m1262c(String str, Object... objArr) {
        if (f1495a) {
            Log.w("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m1261d(String str, Object... objArr) {
        if (f1495a) {
            Log.e("LiquidLink", String.format(str, objArr));
        }
    }
}
