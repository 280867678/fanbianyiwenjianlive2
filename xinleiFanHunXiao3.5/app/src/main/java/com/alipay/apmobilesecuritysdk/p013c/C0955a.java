package com.alipay.apmobilesecuritysdk.p013c;

import android.content.Context;
import android.os.Build;
import com.alipay.security.mobile.module.p021d.C1096a;
import com.alipay.security.mobile.module.p021d.C1099d;
import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* loaded from: classes.dex */
public final class C0955a {
    /* renamed from: a */
    public static synchronized void m2401a(Context context, String str, String str2, String str3) {
        synchronized (C0955a.class) {
            C1096a b = m2398b(context, str, str2, str3);
            C1099d.m1793a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_9).format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    /* renamed from: a */
    public static synchronized void m2400a(String str) {
        synchronized (C0955a.class) {
            C1099d.m1794a(str);
        }
    }

    /* renamed from: a */
    public static synchronized void m2399a(Throwable th) {
        synchronized (C0955a.class) {
            C1099d.m1792a(th);
        }
    }

    /* renamed from: b */
    private static C1096a m2398b(Context context, String str, String str2, String str3) {
        String str4;
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
            str4 = "";
        }
        return new C1096a(Build.MODEL, str4, "APPSecuritySDK-ALIPAYSDK", "3.4.0.201910161639", str, str2, str3);
    }
}
