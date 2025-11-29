package com.io.liquidlink.f;

import android.content.Context;

/* loaded from: classes6.dex */
public class d {
    private static d c;
    private static final Object d = new Object();
    private e a;
    private e b;

    private d(Context context) {
        this.a = new b(context);
        this.b = new c(context);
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
        String a = this.a.a(str);
        if (a != null) {
            this.b.a(str, a);
            this.a.b(str);
        }
        return this.b.a(str);
    }

    public void a(String str, String str2) {
        this.b.a(str, str2);
    }

    public void b(String str, String str2) {
        String a = a(str);
        if (a == null || !a.equals(str2)) {
            a(str, str2);
        }
    }
}
