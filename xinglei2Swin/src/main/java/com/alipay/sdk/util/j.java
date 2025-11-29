package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.encrypt.f;
import com.alipay.sdk.sys.a;

public class j {
    private static String a;

    public static boolean a(Context context, String str) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).contains(str);
        } catch (Throwable th) {
            c.a(th);
            return null;
        }
    }

    public static void b(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static void a(a aVar, Context context, String str, String str2) {
        try {
            Object a = f.a(a(context), str2, str);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                com.alipay.sdk.app.statistic.a.a(aVar, c.c, c.z, String.format("%s,%s", new Object[]{str, str2}));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).apply();
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static String b(a aVar, Context context, String str, String str2) {
        String str3 = null;
        try {
            str2 = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
            if (!TextUtils.isEmpty(str2)) {
                str3 = f.b(a(context), str2, str);
            }
            if (TextUtils.isEmpty(str2) == null && TextUtils.isEmpty(r0) != null) {
                com.alipay.sdk.app.statistic.a.a(aVar, c.c, c.y, String.format("%s,%s", new Object[]{str, str2}));
            }
        } catch (Throwable e) {
            c.a(e);
        }
        return str3;
    }

    private static String a(Context context) {
        if (TextUtils.isEmpty(a)) {
            try {
                context = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                c.a(th);
                context = "";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(context);
            stringBuilder.append("0000000000000000000000000000");
            a = stringBuilder.toString().substring(0, 24);
        }
        return a;
    }
}
