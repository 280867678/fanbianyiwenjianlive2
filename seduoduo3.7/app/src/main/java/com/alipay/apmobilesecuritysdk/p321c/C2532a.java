package com.alipay.apmobilesecuritysdk.p321c;

import android.content.Context;
import android.os.Build;
import com.alipay.security.mobile.module.p329d.C2669a;
import com.alipay.security.mobile.module.p329d.C2672d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* loaded from: classes.dex */
public final class C2532a {
    /* renamed from: a */
    public static synchronized void m35812a(Context context, String str, String str2, String str3) {
        synchronized (C2532a.class) {
            C2669a b = m35809b(context, str, str2, str3);
            C2672d.m35223a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    /* renamed from: a */
    public static synchronized void m35811a(String str) {
        synchronized (C2532a.class) {
            C2672d.m35224a(str);
        }
    }

    /* renamed from: a */
    public static synchronized void m35810a(Throwable th) {
        synchronized (C2532a.class) {
            C2672d.m35222a(th);
        }
    }

    /* renamed from: b */
    public static C2669a m35809b(Context context, String str, String str2, String str3) {
        String str4;
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
            str4 = "";
        }
        return new C2669a(Build.MODEL, str4, "APPSecuritySDK-ALIPAYSDK", "3.4.0.201910161639", str, str2, str3);
    }
}
