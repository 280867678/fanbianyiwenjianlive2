package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: InfoPreference.java */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5188a = "info";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5189b = "ua";

    public static void a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f5188a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(f5189b, str).commit();
        }
    }

    public static String a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f5188a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString(f5189b, null);
        }
        return null;
    }
}
