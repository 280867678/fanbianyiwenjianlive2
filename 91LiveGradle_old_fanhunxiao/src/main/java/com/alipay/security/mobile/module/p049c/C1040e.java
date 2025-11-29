package com.alipay.security.mobile.module.p049c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* renamed from: com.alipay.security.mobile.module.c.e */
public final class C1040e {
    /* renamed from: a */
    public static String m1554a(Context context, String str, String str2, String str3) {
        return context.getSharedPreferences(str, 0).getString(str2, str3);
    }

    /* renamed from: a */
    public static void m1555a(Context context, String str, Map<String, String> map) {
        SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
        if (edit != null) {
            for (String str2 : map.keySet()) {
                edit.putString(str2, map.get(str2));
            }
            edit.commit();
        }
    }
}
