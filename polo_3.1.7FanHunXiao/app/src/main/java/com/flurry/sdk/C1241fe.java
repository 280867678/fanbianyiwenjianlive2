package com.flurry.sdk;

import android.content.SharedPreferences;
import java.util.Locale;

/* renamed from: com.flurry.sdk.fe */
/* loaded from: classes.dex */
public final class C1241fe {
    /* renamed from: a */
    public static void m19453a(String str, long j) {
        SharedPreferences.Editor edit = C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
        edit.apply();
    }

    /* renamed from: b */
    public static String m19449b(String str, String str2) {
        return C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
    }

    /* renamed from: b */
    public static long m19450b(String str, long j) {
        return C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
    }

    /* renamed from: a */
    public static void m19452a(String str, String str2) {
        SharedPreferences.Editor edit = C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
        edit.apply();
    }

    /* renamed from: b */
    public static int m19451b(String str, int i) {
        return C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
    }

    /* renamed from: a */
    public static void m19454a(String str, int i) {
        SharedPreferences.Editor edit = C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
        edit.apply();
    }

    /* renamed from: a */
    public static void m19455a(String str) {
        C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit().remove(str).apply();
    }
}
