package com.kwad.sdk.api.loader;

import android.content.Context;

/* loaded from: classes6.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private static String f3116a = "kssdk_api_pref";

    public static String a(Context context, String str) {
        return b(context, str, "");
    }

    public static void a(Context context, String str, long j) {
        context.getSharedPreferences(f3116a, 0).edit().putLong(str, j).commit();
    }

    public static void a(Context context, String str, String str2) {
        context.getSharedPreferences(f3116a, 0).edit().putString(str, str2).commit();
    }

    public static void a(Context context, String str, boolean z) {
        context.getSharedPreferences(f3116a, 0).edit().putBoolean(str, z).commit();
    }

    public static String b(Context context, String str, String str2) {
        return context.getSharedPreferences(f3116a, 0).getString(str, str2);
    }

    public static boolean b(Context context, String str) {
        return context.getSharedPreferences(f3116a, 0).getBoolean(str, false);
    }

    public static long c(Context context, String str) {
        return context.getSharedPreferences(f3116a, 0).getLong(str, 0L);
    }
}
