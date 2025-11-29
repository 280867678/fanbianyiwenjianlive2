package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.audio.Sonic;

/* renamed from: com.google.android.exoplayer2.util.qa */
/* loaded from: classes6.dex */
public final class C1779qa {
    public static boolean OooO00o = false;
    public static int OooO0O0 = 5;
    public static boolean OooO0OO;

    public static void OooO(String str, String str2) {
        OooO0oO(6, str, str2);
    }

    public static void OooO00o() {
        OooO00o = true;
    }

    public static void OooO0O0(int i) {
        OooO0O0 = i;
    }

    public static void OooO0OO(int i, String str, String str2) {
        OooOOO0(i, str, str2);
    }

    public static void OooO0Oo(int i, String str, String str2, Throwable th) {
        OooOOO0(i, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    public static void OooO0o() {
        OooO00o = false;
    }

    public static void OooO0o0(String str, String str2) {
        OooO0oO(3, str, str2);
    }

    public static void OooO0oO(int i, String str, String str2) {
        if (!OooO00o && OooO0O0 <= i) {
            OooOO0O(i, str, str2);
        }
    }

    public static void OooO0oo(int i, String str, String str2, Throwable th) {
        OooO0oO(i, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    public static void OooOO0(String str, String str2, Throwable th) {
        OooO0oo(6, str, str2, th);
    }

    public static void OooOO0O(int i, String str, String str2) {
        if (!OooO0OO) {
            str = "FlurryAgent";
        }
        int i2 = 0;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        while (i2 < length) {
            int i3 = 4000 > length - i2 ? length : i2 + Sonic.AMDF_FREQUENCY;
            if (Log.println(i, str, str2.substring(i2, i3)) > 0) {
                i2 = i3;
            } else {
                return;
            }
        }
    }

    public static void OooOO0o(String str, String str2) {
        OooO0oO(4, str, str2);
    }

    public static void OooOOO(String str, String str2) {
        OooO0oO(2, str, str2);
    }

    public static void OooOOO0(int i, String str, String str2) {
        if (OooO0OO) {
            OooOO0O(i, str, str2);
        }
    }

    public static void OooOOOO(String str, String str2) {
        OooO0oO(5, str, str2);
    }
}
