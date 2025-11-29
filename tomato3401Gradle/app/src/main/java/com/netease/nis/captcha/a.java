package com.netease.nis.captcha;

import android.content.Context;
import java.io.File;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static a f601a;

    /* renamed from: b  reason: collision with root package name */
    private Context f602b;
    private final String c;
    private final String d = "mobile.v2.13.5.html";
    private final String e;

    private a(Context context) {
        this.f602b = context.getApplicationContext();
        this.c = this.f602b.getFilesDir().getAbsolutePath();
        this.e = this.c + File.separator + "captcha.html";
    }

    public static a a(Context context) {
        if (f601a == null) {
            synchronized (a.class) {
                if (f601a == null) {
                    f601a = new a(context);
                }
            }
        }
        return f601a;
    }

    public String a() {
        return "mobile.v2.13.5.html";
    }
}
