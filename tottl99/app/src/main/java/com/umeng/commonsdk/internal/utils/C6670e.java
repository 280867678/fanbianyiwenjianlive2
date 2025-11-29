package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.umeng.commonsdk.internal.utils.e */
/* loaded from: classes.dex */
public class C6670e {

    /* renamed from: a */
    private static final String f25059a = "info";

    /* renamed from: b */
    private static final String f25060b = "ua";

    /* renamed from: a */
    public static String m29011a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f25059a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString(f25060b, null);
        }
        return null;
    }

    /* renamed from: a */
    public static void m29012a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f25059a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(f25060b, str).commit();
        }
    }
}
