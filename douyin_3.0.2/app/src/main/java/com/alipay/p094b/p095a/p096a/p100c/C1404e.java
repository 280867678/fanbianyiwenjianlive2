package com.alipay.p094b.p095a.p096a.p100c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* renamed from: com.alipay.b.a.a.c.e */
/* loaded from: classes.dex */
public final class C1404e {
    /* renamed from: a */
    public static String m29024a(Context context, String str, String str2, String str3) {
        return context.getSharedPreferences(str, 0).getString(str2, str3);
    }

    /* renamed from: a */
    public static void m29023a(Context context, String str, Map<String, String> map) {
        SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
        if (edit != null) {
            for (String str2 : map.keySet()) {
                edit.putString(str2, map.get(str2));
            }
            edit.commit();
        }
    }
}
