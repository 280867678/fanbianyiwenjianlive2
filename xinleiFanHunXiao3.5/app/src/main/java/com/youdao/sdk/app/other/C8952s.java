package com.youdao.sdk.app.other;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.youdao.sdk.app.other.s */
/* loaded from: classes10.dex */
public final class C8952s {
    /* renamed from: a */
    public static SharedPreferences m176a(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* renamed from: b */
    public static String m174b(Context context, String str) {
        return m176a(context, "youdaoSdkCache").getString(str, null);
    }

    /* renamed from: a */
    public static String m175a(Context context, String str, String str2) {
        return m176a(context, "youdaoSdkCache").getString(str, str2);
    }

    /* renamed from: b */
    public static void m173b(Context context, String str, String str2) {
        SharedPreferences.Editor edit = m176a(context, "youdaoSdkCache").edit();
        edit.putString(str, str2);
        edit.commit();
    }
}
