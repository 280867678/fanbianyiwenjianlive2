package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: com.umeng.commonsdk.internal.utils.i */
/* loaded from: classes.dex */
public class C6674i {

    /* renamed from: a */
    private static final String f25061a = "um_pri";

    /* renamed from: b */
    private static final String f25062b = "um_common_strength";

    /* renamed from: c */
    private static final String f25063c = "um_common_battery";

    /* renamed from: a */
    public static String m29018a(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f25061a, 0)) == null) {
            return null;
        }
        return sharedPreferences.getString(f25063c, null);
    }

    /* renamed from: a */
    public static void m29019a(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f25061a, 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString(f25063c, str).commit();
    }
}
