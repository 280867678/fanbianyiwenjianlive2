package com.google.android.exoplayer2.util;

import android.content.SharedPreferences;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.dc */
/* loaded from: classes6.dex */
public final class C1318dc {
    public static void OooO00o(String str) {
        C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit().remove(str).apply();
    }

    public static void OooO0O0(String str, int i) {
        SharedPreferences.Editor edit = C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
        edit.apply();
    }

    public static void OooO0OO(String str, long j) {
        SharedPreferences.Editor edit = C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
        edit.apply();
    }

    public static void OooO0Oo(String str, String str2) {
        SharedPreferences.Editor edit = C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
        edit.apply();
    }

    public static long OooO0o(String str, long j) {
        return C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
    }

    public static int OooO0o0(String str, int i) {
        return C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
    }

    public static String OooO0oO(String str, String str2) {
        return C1742p9.OooO00o().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
    }
}
