package com.tencent.qmsp.sdk.base;

import android.util.Log;

/* renamed from: com.tencent.qmsp.sdk.base.c */
/* loaded from: classes2.dex */
public class C3503c {

    /* renamed from: a */
    public static String f10439a = "2g.outt";

    /* renamed from: b */
    public static boolean f10440b = false;

    /* renamed from: a */
    public static void m12337a(String str) {
        if (f10440b) {
            Log.d(f10439a, str);
        }
    }

    /* renamed from: a */
    public static void m12336a(boolean z) {
        f10440b = z;
    }

    /* renamed from: b */
    public static void m12335b(String str) {
        if (f10440b) {
            Log.e(f10439a, str);
        }
    }

    /* renamed from: c */
    public static void m12334c(String str) {
        if (f10440b) {
            Log.i(f10439a, str);
        }
    }
}
