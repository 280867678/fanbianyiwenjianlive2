package com.io.liquidlink.p071f;

import android.content.Context;

/* renamed from: com.io.liquidlink.f.d */
public class C2093d {

    /* renamed from: c */
    private static C2093d f1498c;

    /* renamed from: d */
    private static final Object f1499d = new Object();

    /* renamed from: a */
    private AbstractC2094e f1500a;

    /* renamed from: b */
    private AbstractC2094e f1501b;

    private C2093d(Context context) {
        this.f1500a = new C2091b(context);
        this.f1501b = new C2092c(context);
    }

    /* renamed from: a */
    public static C2093d m1864a(Context context) {
        synchronized (f1499d) {
            if (f1498c == null) {
                f1498c = new C2093d(context.getApplicationContext());
            }
        }
        return f1498c;
    }

    /* renamed from: a */
    public String mo33454a(String str) {
        String a = this.f1500a.mo33448a(str);
        if (a != null) {
            this.f1501b.mo33449a(str, a);
            this.f1500a.mo33450b(str);
        }
        return this.f1501b.mo33448a(str);
    }

    /* renamed from: a */
    public void mo33455a(String str, String str2) {
        this.f1501b.mo33449a(str, str2);
    }

    /* renamed from: b */
    public void mo33456b(String str, String str2) {
        String a = mo33454a(str);
        if (a == null || !a.equals(str2)) {
            mo33455a(str, str2);
        }
    }
}
