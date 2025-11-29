package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.umeng.commonsdk.internal.utils.e */
/* loaded from: classes.dex */
public class C6697e {

    /* renamed from: a */
    private static final String f27908a = "info";

    /* renamed from: b */
    private static final String f27909b = "ua";

    /* renamed from: a */
    public static String m3255a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f27908a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString(f27909b, null);
        }
        return null;
    }

    /* renamed from: a */
    public static void m3254a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f27908a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(f27909b, str).commit();
        }
    }
}
