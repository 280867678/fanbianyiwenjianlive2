package com.tencent.qmsp.sdk.f;

import android.util.Log;

/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static String f6612a = "Qp.Log";

    /* renamed from: b  reason: collision with root package name */
    public static boolean f6613b = false;

    public static void a(String str, int i2, String str2) {
        if (f6613b) {
            Log.d(str, str2);
        }
    }

    public static void a(boolean z) {
        f6613b = true;
    }

    public static void b(String str, int i2, String str2) {
        if (f6613b) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, int i2, String str2) {
        if (f6613b) {
            Log.v(str, str2);
        }
    }

    public static void d(String str, int i2, String str2) {
        if (f6613b) {
            Log.w(str, str2);
        }
    }
}
