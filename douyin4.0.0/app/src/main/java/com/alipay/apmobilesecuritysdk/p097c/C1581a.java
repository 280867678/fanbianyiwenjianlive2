package com.alipay.apmobilesecuritysdk.p097c;

import android.content.Context;
import android.os.Build;
import com.alipay.p101b.p102a.p103a.p108d.C1618a;
import com.alipay.p101b.p102a.p103a.p108d.C1621d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* loaded from: classes.dex */
public final class C1581a {
    /* renamed from: a */
    public static synchronized void m33049a(Context context, String str, String str2, String str3) {
        synchronized (C1581a.class) {
            C1618a b = m33046b(context, str, str2, str3);
            C1621d.m32860a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    /* renamed from: a */
    public static synchronized void m33048a(String str) {
        synchronized (C1581a.class) {
            C1621d.m32861a(str);
        }
    }

    /* renamed from: a */
    public static synchronized void m33047a(Throwable th) {
        synchronized (C1581a.class) {
            C1621d.m32859a(th);
        }
    }

    /* renamed from: b */
    private static C1618a m33046b(Context context, String str, String str2, String str3) {
        String str4 = "";
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
        }
        return new C1618a(Build.MODEL, str4, "APPSecuritySDK-ALIPAYSDK", "3.4.0.201910161639", str, str2, str3);
    }
}
