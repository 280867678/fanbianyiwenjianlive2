package com.p037io.liquidlink.p043f;

import android.content.Context;

/* renamed from: com.io.liquidlink.f.d */
/* loaded from: classes6.dex */
public class C3077d {

    /* renamed from: c */
    private static C3077d f1336c;

    /* renamed from: d */
    private static final Object f1337d = new Object();

    /* renamed from: a */
    private AbstractC3078e f1338a;

    /* renamed from: b */
    private AbstractC3078e f1339b;

    private C3077d(Context context) {
        this.f1338a = new C3075b(context);
        this.f1339b = new C3076c(context);
    }

    /* renamed from: a */
    public static C3077d m1515a(Context context) {
        synchronized (f1337d) {
            if (f1336c == null) {
                f1336c = new C3077d(context.getApplicationContext());
            }
        }
        return f1336c;
    }

    /* renamed from: a */
    public String m1514a(String str) {
        String a = this.f1338a.mo1511a(str);
        if (a != null) {
            this.f1339b.mo1510a(str, a);
            this.f1338a.mo1509b(str);
        }
        return this.f1339b.mo1511a(str);
    }

    /* renamed from: a */
    public void m1513a(String str, String str2) {
        this.f1339b.mo1510a(str, str2);
    }

    /* renamed from: b */
    public void m1512b(String str, String str2) {
        String a = m1514a(str);
        if (a == null || !a.equals(str2)) {
            m1513a(str, str2);
        }
    }
}
