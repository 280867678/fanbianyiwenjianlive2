package com.alipay.apmobilesecuritysdk.p090c;

import android.content.Context;
import android.os.Build;
import com.alipay.p094b.p095a.p096a.p101d.C1406a;
import com.alipay.p094b.p095a.p096a.p101d.C1409d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* loaded from: classes.dex */
public final class C1369a {
    /* renamed from: a */
    public static synchronized void m29205a(Context context, String str, String str2, String str3) {
        synchronized (C1369a.class) {
            C1406a b = m29202b(context, str, str2, str3);
            C1409d.m29016a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    /* renamed from: a */
    public static synchronized void m29204a(String str) {
        synchronized (C1369a.class) {
            C1409d.m29017a(str);
        }
    }

    /* renamed from: a */
    public static synchronized void m29203a(Throwable th) {
        synchronized (C1369a.class) {
            C1409d.m29015a(th);
        }
    }

    /* renamed from: b */
    private static C1406a m29202b(Context context, String str, String str2, String str3) {
        String str4 = "";
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
        }
        return new C1406a(Build.MODEL, str4, "APPSecuritySDK-ALIPAYSDK", "3.4.0.201910161639", str, str2, str3);
    }
}
