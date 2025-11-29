package com.p037io.liquidlink.p043f;

import android.content.Context;

/* renamed from: com.io.liquidlink.f.d */
/* loaded from: classes7.dex */
public class C3075d {

    /* renamed from: c */
    private static C3075d f1336c;

    /* renamed from: d */
    private static final Object f1337d = new Object();

    /* renamed from: a */
    private AbstractC3076e f1338a;

    /* renamed from: b */
    private AbstractC3076e f1339b;

    private C3075d(Context context) {
        this.f1338a = new C3073b(context);
        this.f1339b = new C3074c(context);
    }

    /* renamed from: a */
    public static C3075d m1388a(Context context) {
        synchronized (f1337d) {
            if (f1336c == null) {
                f1336c = new C3075d(context.getApplicationContext());
            }
        }
        return f1336c;
    }

    /* renamed from: a */
    public String m1387a(String str) {
        String a = this.f1338a.mo1384a(str);
        if (a != null) {
            this.f1339b.mo1383a(str, a);
            this.f1338a.mo1382b(str);
        }
        return this.f1339b.mo1384a(str);
    }

    /* renamed from: a */
    public void m1386a(String str, String str2) {
        this.f1339b.mo1383a(str, str2);
    }

    /* renamed from: b */
    public void m1385b(String str, String str2) {
        String a = m1387a(str);
        if (a == null || !a.equals(str2)) {
            m1386a(str, str2);
        }
    }
}
