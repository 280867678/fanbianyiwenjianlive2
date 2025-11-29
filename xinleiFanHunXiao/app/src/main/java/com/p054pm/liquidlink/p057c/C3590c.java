package com.p054pm.liquidlink.p057c;

import android.util.Log;

/* renamed from: com.pm.liquidlink.c.c */
/* loaded from: classes7.dex */
public class C3590c {

    /* renamed from: a */
    public static boolean f1496a;

    /* renamed from: a */
    public static void m1391a(String str, Object... objArr) {
        if (f1496a) {
            Log.i("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: b */
    public static void m1390b(String str, Object... objArr) {
        if (f1496a) {
            Log.d("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: c */
    public static void m1389c(String str, Object... objArr) {
        if (f1496a) {
            Log.w("LiquidLink", String.format(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m1388d(String str, Object... objArr) {
        if (f1496a) {
            Log.e("LiquidLink", String.format(str, objArr));
        }
    }
}
