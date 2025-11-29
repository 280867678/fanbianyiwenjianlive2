package com.netease.nis.captcha;

import android.content.Context;
import java.io.File;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static a f567a;

    /* renamed from: b  reason: collision with root package name */
    private Context f568b;
    private final String c;
    private final String d = "mobile.v2.13.5.html";
    private final String e;

    private a(Context context) {
        this.f568b = context.getApplicationContext();
        this.c = this.f568b.getFilesDir().getAbsolutePath();
        this.e = this.c + File.separator + "captcha.html";
    }

    public static a a(Context context) {
        if (f567a == null) {
            synchronized (a.class) {
                if (f567a == null) {
                    f567a = new a(context);
                }
            }
        }
        return f567a;
    }

    public String a() {
        return "mobile.v2.13.5.html";
    }
}
