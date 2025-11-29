package com.io.liquidlink.f;

import android.content.Context;

/* loaded from: classes3.dex */
public class d {
    private static d c;
    private static final Object d = new Object();

    /* renamed from: a  reason: collision with root package name */
    private e f521a;

    /* renamed from: b  reason: collision with root package name */
    private e f522b;

    private d(Context context) {
        this.f521a = new b(context);
        this.f522b = new c(context);
    }

    public static d a(Context context) {
        synchronized (d) {
            if (c == null) {
                c = new d(context.getApplicationContext());
            }
        }
        return c;
    }

    public String a(String str) {
        String a2 = this.f521a.a(str);
        if (a2 != null) {
            this.f522b.a(str, a2);
            this.f521a.b(str);
        }
        return this.f522b.a(str);
    }

    public void a(String str, String str2) {
        this.f522b.a(str, str2);
    }

    public void b(String str, String str2) {
        String a2 = a(str);
        if (a2 == null || !a2.equals(str2)) {
            a(str, str2);
        }
    }
}
