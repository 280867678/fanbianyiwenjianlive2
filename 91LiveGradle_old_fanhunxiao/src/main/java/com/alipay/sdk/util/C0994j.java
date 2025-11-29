package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.encrypt.C0962f;
import com.alipay.sdk.sys.C0978a;

/* renamed from: com.alipay.sdk.util.j */
public class C0994j {

    /* renamed from: a */
    private static String f1080a;

    /* renamed from: a */
    public static void m1345a(C0978a aVar, Context context, String str, String str2) {
        try {
            String a = C0962f.m1196a(m1344a(context), str2, str);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                C0944a.m1107a(aVar, "cp", "TriDesDecryptError", String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).apply();
        } catch (Throwable th) {
            C0986c.m1317a(th);
        }
    }

    /* renamed from: b */
    public static String m1346b(C0978a aVar, Context context, String str, String str2) {
        String str3 = null;
        try {
            String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
            if (!TextUtils.isEmpty(string)) {
                str3 = C0962f.m1198b(m1344a(context), string, str);
            }
            if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                C0944a.m1107a(aVar, "cp", "TriDesEncryptError", String.format("%s,%s", str, string));
            }
        } catch (Exception e) {
            C0986c.m1317a(e);
        }
        return str3;
    }

    /* renamed from: a */
    private static String m1344a(Context context) {
        String str;
        if (TextUtils.isEmpty(f1080a)) {
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C0986c.m1317a(th);
                str = "";
            }
            f1080a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f1080a;
    }
}
