package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.encrypt.C1014f;
import com.alipay.sdk.sys.C1031a;

/* renamed from: com.alipay.sdk.util.j */
/* loaded from: classes.dex */
public class C1048j {

    /* renamed from: a */
    private static String f655a;

    /* renamed from: a */
    public static boolean m2130a(Context context, String str) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).contains(str);
        } catch (Throwable th) {
            C1040c.m2158a(th);
            return false;
        }
    }

    /* renamed from: b */
    public static void m2128b(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
        } catch (Throwable th) {
            C1040c.m2158a(th);
        }
    }

    /* renamed from: a */
    public static void m2129a(C1031a aVar, Context context, String str, String str2) {
        try {
            String a = C1014f.m2281a(m2131a(context), str2, str);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                C0994a.m2374a(aVar, C1000c.f374c, C1000c.f397z, String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).apply();
        } catch (Throwable th) {
            C1040c.m2158a(th);
        }
    }

    /* renamed from: b */
    public static String m2127b(C1031a aVar, Context context, String str, String str2) {
        String str3 = null;
        try {
            String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
            if (!TextUtils.isEmpty(string)) {
                str3 = C1014f.m2279b(m2131a(context), string, str);
            }
            if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                C0994a.m2374a(aVar, C1000c.f374c, C1000c.f396y, String.format("%s,%s", str, string));
            }
        } catch (Exception e) {
            C1040c.m2158a(e);
        }
        return str3;
    }

    /* renamed from: a */
    private static String m2131a(Context context) {
        String str;
        if (TextUtils.isEmpty(f655a)) {
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C1040c.m2158a(th);
                str = "";
            }
            f655a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f655a;
    }
}
