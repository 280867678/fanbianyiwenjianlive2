package com.alipay.sdk.p210j;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p203d.C1901e;

/* renamed from: com.alipay.sdk.j.h */
/* loaded from: classes.dex */
public final class C1927h {

    /* renamed from: a */
    private static String f8331a;

    /* renamed from: a */
    public static void m16371a(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m16370a(Context context, String str, String str2) {
        try {
            String a = C1901e.m16440a(m16372a(context), str2);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                C1869a.m16487a("cp", "TriDesDecryptError", String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static String m16369b(Context context, String str, String str2) {
        String str3 = null;
        try {
            String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
            if (!TextUtils.isEmpty(string)) {
                str3 = C1901e.m16438b(m16372a(context), string);
            }
            if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                C1869a.m16487a("cp", "TriDesEncryptError", String.format("%s,%s", str, string));
            }
        } catch (Exception unused) {
        }
        return str3;
    }

    /* renamed from: a */
    private static String m16372a(Context context) {
        if (TextUtils.isEmpty(f8331a)) {
            String str = "";
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable unused) {
            }
            f8331a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f8331a;
    }
}
