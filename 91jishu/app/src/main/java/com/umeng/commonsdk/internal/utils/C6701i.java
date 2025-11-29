package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: com.umeng.commonsdk.internal.utils.i */
/* loaded from: classes.dex */
public class C6701i {

    /* renamed from: a */
    private static final String f27910a = "um_pri";

    /* renamed from: b */
    private static final String f27911b = "um_common_strength";

    /* renamed from: c */
    private static final String f27912c = "um_common_battery";

    /* renamed from: a */
    public static String m3248a(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f27910a, 0)) == null) {
            return null;
        }
        return sharedPreferences.getString(f27912c, null);
    }

    /* renamed from: a */
    public static void m3247a(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f27910a, 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString(f27912c, str).commit();
    }
}
