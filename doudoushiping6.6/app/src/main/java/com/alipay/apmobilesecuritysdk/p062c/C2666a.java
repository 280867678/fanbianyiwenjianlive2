package com.alipay.apmobilesecuritysdk.p062c;

import android.content.Context;
import android.os.Build;
import com.alipay.p066b.p067a.p068a.p073d.C2703a;
import com.alipay.p066b.p067a.p068a.p073d.C2706d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* loaded from: classes2.dex */
public final class C2666a {
    /* renamed from: a */
    public static synchronized void m67095a(Context context, String str, String str2, String str3) {
        synchronized (C2666a.class) {
            C2703a b = m67092b(context, str, str2, str3);
            C2706d.m66906a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    /* renamed from: a */
    public static synchronized void m67094a(String str) {
        synchronized (C2666a.class) {
            C2706d.m66907a(str);
        }
    }

    /* renamed from: a */
    public static synchronized void m67093a(Throwable th) {
        synchronized (C2666a.class) {
            C2706d.m66905a(th);
        }
    }

    /* renamed from: b */
    private static C2703a m67092b(Context context, String str, String str2, String str3) {
        String str4;
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
            str4 = "";
        }
        return new C2703a(Build.MODEL, str4, "APPSecuritySDK-ALIPAYSDK", "3.4.0.201910161639", str, str2, str3);
    }
}
