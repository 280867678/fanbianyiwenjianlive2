package com.youdao.sdk.app.other;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.youdao.sdk.app.other.s */
/* loaded from: classes5.dex */
public final class C17352s {
    /* renamed from: a */
    public static SharedPreferences m18654a(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* renamed from: b */
    public static String m18652b(Context context, String str) {
        return m18654a(context, "youdaoSdkCache").getString(str, null);
    }

    /* renamed from: a */
    public static String m18653a(Context context, String str, String str2) {
        return m18654a(context, "youdaoSdkCache").getString(str, str2);
    }

    /* renamed from: b */
    public static void m18651b(Context context, String str, String str2) {
        SharedPreferences.Editor edit = m18654a(context, "youdaoSdkCache").edit();
        edit.putString(str, str2);
        edit.commit();
    }
}
