package com.netease.nis.captcha;

import android.content.Context;
import java.io.File;

/* renamed from: com.netease.nis.captcha.a */
public class C2337a {

    /* renamed from: a */
    private static C2337a f1657a;

    /* renamed from: b */
    private Context f1658b;

    /* renamed from: c */
    private final String f1659c;

    /* renamed from: d */
    private final String f1660d = "mobile.v2.13.5.html";

    /* renamed from: e */
    private final String f1661e;

    private C2337a(Context context) {
        this.f1658b = context.getApplicationContext();
        this.f1659c = this.f1658b.getFilesDir().getAbsolutePath();
        this.f1661e = this.f1659c + File.separator + "captcha.html";
    }

    /* renamed from: a */
    public static C2337a m2013a(Context context) {
        if (f1657a == null) {
            synchronized (C2337a.class) {
                if (f1657a == null) {
                    f1657a = new C2337a(context);
                }
            }
        }
        return f1657a;
    }

    /* renamed from: a */
    public String mo35749a() {
        return "mobile.v2.13.5.html";
    }
}
