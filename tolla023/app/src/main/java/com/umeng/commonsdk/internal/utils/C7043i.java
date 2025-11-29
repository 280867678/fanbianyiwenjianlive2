package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: com.umeng.commonsdk.internal.utils.i */
/* loaded from: classes2.dex */
public class C7043i {

    /* renamed from: a */
    private static final String f28668a = "um_pri";

    /* renamed from: b */
    private static final String f28669b = "um_common_strength";

    /* renamed from: c */
    private static final String f28670c = "um_common_battery";

    /* renamed from: a */
    public static String m3377a(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f28668a, 0)) == null) {
            return null;
        }
        return sharedPreferences.getString(f28670c, null);
    }

    /* renamed from: a */
    public static void m3376a(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f28668a, 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString(f28670c, str).commit();
    }
}
