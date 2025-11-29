package com.tencent.qmsp.sdk.base;

import android.util.Log;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static String f6457a = "2g.outt";

    /* renamed from: b  reason: collision with root package name */
    public static boolean f6458b = false;

    public static void a(String str) {
        if (f6458b) {
            Log.d(f6457a, str);
        }
    }

    public static void a(boolean z) {
        f6458b = z;
    }

    public static void b(String str) {
        if (f6458b) {
            Log.e(f6457a, str);
        }
    }

    public static void c(String str) {
        if (f6458b) {
            Log.i(f6457a, str);
        }
    }
}
