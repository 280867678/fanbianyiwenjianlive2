package com.alipay.apmobilesecuritysdk.p184c;

import android.content.Context;
import android.os.Build;
import com.alipay.p188b.p189a.p190a.p195d.C1846a;
import com.alipay.p188b.p189a.p190a.p195d.C1849d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* loaded from: classes.dex */
public final class C1809a {
    /* renamed from: a */
    public static synchronized void m16720a(Context context, String str, String str2, String str3) {
        synchronized (C1809a.class) {
            C1846a b = m16717b(context, str, str2, str3);
            C1849d.m16519a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    /* renamed from: a */
    public static synchronized void m16719a(String str) {
        synchronized (C1809a.class) {
            C1849d.m16520a(str);
        }
    }

    /* renamed from: a */
    public static synchronized void m16718a(Throwable th) {
        synchronized (C1809a.class) {
            C1849d.m16518a(th);
        }
    }

    /* renamed from: b */
    private static C1846a m16717b(Context context, String str, String str2, String str3) {
        String str4 = "";
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
        }
        return new C1846a(Build.MODEL, str4, "APPSecuritySDK-ALIPAY", "3.2.2-20180331", str, str2, str3);
    }
}
