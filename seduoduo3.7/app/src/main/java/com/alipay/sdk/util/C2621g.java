package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.encrypt.C2588e;
import com.alipay.sdk.sys.C2605a;

/* renamed from: com.alipay.sdk.util.g */
/* loaded from: classes.dex */
public class C2621g {

    /* renamed from: a */
    public static String f8970a;

    /* renamed from: a */
    public static synchronized void m35437a(C2605a aVar, Context context, String str, String str2) {
        synchronized (C2621g.class) {
            try {
                String a = C2588e.m35572a(m35438a(context), str2, str);
                if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                    C2568a.m35665a(aVar, "cp", "TriDesDecryptError", String.format("%s,%s", str, str2));
                }
                PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).apply();
            } catch (Throwable th) {
                C2613c.m35466a(th);
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m35436b(C2605a aVar, Context context, String str, String str2) {
        String str3;
        synchronized (C2621g.class) {
            str3 = null;
            try {
                String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
                if (!TextUtils.isEmpty(string)) {
                    str3 = C2588e.m35570b(m35438a(context), string, str);
                }
                if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                    C2568a.m35665a(aVar, "cp", "TriDesEncryptError", String.format("%s,%s", str, string));
                }
            } catch (Exception e) {
                C2613c.m35466a(e);
            }
        }
        return str3;
    }

    /* renamed from: a */
    public static String m35438a(Context context) {
        String str;
        if (TextUtils.isEmpty(f8970a)) {
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C2613c.m35466a(th);
                str = "";
            }
            f8970a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f8970a;
    }
}
