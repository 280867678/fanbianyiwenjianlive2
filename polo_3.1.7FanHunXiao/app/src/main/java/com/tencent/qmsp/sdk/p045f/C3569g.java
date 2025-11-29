package com.tencent.qmsp.sdk.p045f;

import android.util.Log;

/* renamed from: com.tencent.qmsp.sdk.f.g */
/* loaded from: classes2.dex */
public class C3569g {

    /* renamed from: a */
    public static String f10629a = "Qp.Log";

    /* renamed from: b */
    public static boolean f10630b = false;

    /* renamed from: a */
    public static void m12123a(String str, int i, String str2) {
        if (f10630b) {
            Log.d(str, str2);
        }
    }

    /* renamed from: a */
    public static void m12122a(boolean z) {
        f10630b = true;
    }

    /* renamed from: b */
    public static void m12121b(String str, int i, String str2) {
        if (f10630b) {
            Log.e(str, str2);
        }
    }

    /* renamed from: c */
    public static void m12120c(String str, int i, String str2) {
        if (f10630b) {
            Log.v(str, str2);
        }
    }

    /* renamed from: d */
    public static void m12119d(String str, int i, String str2) {
        if (f10630b) {
            Log.w(str, str2);
        }
    }
}
