package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.umeng.commonsdk.internal.utils.e */
/* loaded from: classes2.dex */
public class C7039e {

    /* renamed from: a */
    private static final String f28666a = "info";

    /* renamed from: b */
    private static final String f28667b = "ua";

    /* renamed from: a */
    public static String m3384a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f28666a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString(f28667b, null);
        }
        return null;
    }

    /* renamed from: a */
    public static void m3383a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f28666a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(f28667b, str).commit();
        }
    }
}
