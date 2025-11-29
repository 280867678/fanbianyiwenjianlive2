package com.youdao.sdk.app.other;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.youdao.sdk.app.other.s */
public final class C4832s {
    /* renamed from: a */
    public static SharedPreferences m3197a(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* renamed from: b */
    public static void m3198b(Context context, String str, String str2) {
        SharedPreferences.Editor edit = m3197a(context, "youdaoSdkCache").edit();
        edit.putString(str, str2);
        edit.commit();
    }
}
