package com.alipay.apmobilesecuritysdk.p042c;

import android.content.Context;
import android.os.Build;
import com.alipay.security.mobile.module.p050d.C1042a;
import com.alipay.security.mobile.module.p050d.C1045d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
public final class C0909a {
    /* renamed from: a */
    public static synchronized void m951a(Context context, String str, String str2, String str3) {
        synchronized (C0909a.class) {
            C1042a b = m954b(context, str, str2, str3);
            C1045d.m1562a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    /* renamed from: a */
    public static synchronized void m952a(String str) {
        synchronized (C0909a.class) {
            C1045d.m1561a(str);
        }
    }

    /* renamed from: a */
    public static synchronized void m953a(Throwable th) {
        synchronized (C0909a.class) {
            C1045d.m1563a(th);
        }
    }

    /* renamed from: b */
    private static C1042a m954b(Context context, String str, String str2, String str3) {
        String str4;
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
            str4 = "";
        }
        return new C1042a(Build.MODEL, str4, "APPSecuritySDK-ALIPAYSDK", "3.4.0.201910161639", str, str2, str3);
    }
}
