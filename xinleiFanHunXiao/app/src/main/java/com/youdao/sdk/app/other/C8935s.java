package com.youdao.sdk.app.other;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.youdao.sdk.app.other.s */
/* loaded from: classes14.dex */
public final class C8935s {
    /* renamed from: a */
    public static SharedPreferences m303a(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* renamed from: b */
    public static String m301b(Context context, String str) {
        return m303a(context, "youdaoSdkCache").getString(str, null);
    }

    /* renamed from: a */
    public static String m302a(Context context, String str, String str2) {
        return m303a(context, "youdaoSdkCache").getString(str, str2);
    }

    /* renamed from: b */
    public static void m300b(Context context, String str, String str2) {
        SharedPreferences.Editor edit = m303a(context, "youdaoSdkCache").edit();
        edit.putString(str, str2);
        edit.commit();
    }
}
