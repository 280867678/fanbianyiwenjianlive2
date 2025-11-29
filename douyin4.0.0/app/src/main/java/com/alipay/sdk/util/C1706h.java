package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p116c.C1668e;
import com.alipay.sdk.p121g.C1685a;

/* renamed from: com.alipay.sdk.util.h */
/* loaded from: classes.dex */
public class C1706h {

    /* renamed from: a */
    private static String f11542a;

    /* renamed from: a */
    public static synchronized boolean m32507a(Context context, String str) {
        boolean z;
        synchronized (C1706h.class) {
            z = false;
            try {
                z = PreferenceManager.getDefaultSharedPreferences(context).contains(str);
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized void m32505b(Context context, String str) {
        synchronized (C1706h.class) {
            try {
                PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m32506a(C1685a aVar, Context context, String str, String str2) {
        synchronized (C1706h.class) {
            try {
                String a = C1668e.m32676a(m32508a(context), str2, str);
                if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                    C1648a.m32786a(aVar, C1654b.f11266c, C1654b.f11218A, String.format("%s,%s", str, str2));
                }
                PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).apply();
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m32504b(C1685a aVar, Context context, String str, String str2) {
        String str3;
        synchronized (C1706h.class) {
            str3 = null;
            try {
                String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
                if (!TextUtils.isEmpty(string)) {
                    str3 = C1668e.m32674b(m32508a(context), string, str);
                }
                if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                    C1648a.m32786a(aVar, C1654b.f11266c, C1654b.f11289z, String.format("%s,%s", str, string));
                }
            } catch (Exception e) {
                C1699e.m32533a(e);
            }
        }
        return str3;
    }

    /* renamed from: a */
    private static String m32508a(Context context) {
        if (TextUtils.isEmpty(f11542a)) {
            String str = "";
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
            f11542a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f11542a;
    }
}
