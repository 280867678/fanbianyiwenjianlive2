package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p081c.C2756f;
import com.alipay.sdk.p086g.C2773a;

/* renamed from: com.alipay.sdk.util.k */
/* loaded from: classes2.dex */
public class C2795k {

    /* renamed from: a */
    private static String f5770a;

    /* renamed from: a */
    public static boolean m66552a(Context context, String str) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).contains(str);
        } catch (Throwable th) {
            C2788e.m66577a(th);
            return false;
        }
    }

    /* renamed from: b */
    public static void m66550b(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
        } catch (Throwable th) {
            C2788e.m66577a(th);
        }
    }

    /* renamed from: a */
    public static void m66551a(C2773a aVar, Context context, String str, String str2) {
        try {
            String a = C2756f.m66724a(m66553a(context), str2, str);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                C2728a.m66836a(aVar, C2734c.f5494c, C2734c.f5517z, String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).apply();
        } catch (Throwable th) {
            C2788e.m66577a(th);
        }
    }

    /* renamed from: b */
    public static String m66549b(C2773a aVar, Context context, String str, String str2) {
        String str3 = null;
        try {
            String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
            if (!TextUtils.isEmpty(string)) {
                str3 = C2756f.m66722b(m66553a(context), string, str);
            }
            if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                C2728a.m66836a(aVar, C2734c.f5494c, C2734c.f5516y, String.format("%s,%s", str, string));
            }
        } catch (Exception e) {
            C2788e.m66577a(e);
        }
        return str3;
    }

    /* renamed from: a */
    private static String m66553a(Context context) {
        String str;
        if (TextUtils.isEmpty(f5770a)) {
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C2788e.m66577a(th);
                str = "";
            }
            f5770a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f5770a;
    }
}
