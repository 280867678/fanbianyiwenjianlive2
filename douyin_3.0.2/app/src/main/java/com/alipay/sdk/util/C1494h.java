package com.alipay.sdk.util;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p109c.C1456e;
import com.alipay.sdk.p114g.C1473a;

/* renamed from: com.alipay.sdk.util.h */
/* loaded from: classes.dex */
public class C1494h {

    /* renamed from: a */
    private static String f10012a;

    /* renamed from: a */
    public static synchronized boolean m28663a(Context context, String str) {
        boolean z;
        synchronized (C1494h.class) {
            z = false;
            try {
                z = PreferenceManager.getDefaultSharedPreferences(context).contains(str);
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized void m28661b(Context context, String str) {
        synchronized (C1494h.class) {
            try {
                PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m28662a(C1473a aVar, Context context, String str, String str2) {
        synchronized (C1494h.class) {
            try {
                String a = C1456e.m28832a(m28664a(context), str2, str);
                if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a)) {
                    C1436a.m28942a(aVar, C1442b.f9736c, C1442b.f9688A, String.format("%s,%s", str, str2));
                }
                PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a).apply();
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m28660b(C1473a aVar, Context context, String str, String str2) {
        String str3;
        synchronized (C1494h.class) {
            str3 = null;
            try {
                String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
                if (!TextUtils.isEmpty(string)) {
                    str3 = C1456e.m28830b(m28664a(context), string, str);
                }
                if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(str3)) {
                    C1436a.m28942a(aVar, C1442b.f9736c, C1442b.f9759z, String.format("%s,%s", str, string));
                }
            } catch (Exception e) {
                C1487e.m28689a(e);
            }
        }
        return str3;
    }

    /* renamed from: a */
    private static String m28664a(Context context) {
        if (TextUtils.isEmpty(f10012a)) {
            String str = "";
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
            f10012a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return f10012a;
    }
}
