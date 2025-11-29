package com.kuaishou.weapon.p0;

import android.content.Context;

/* renamed from: com.kuaishou.weapon.p0.ʽˑ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0143 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile C0143 f215;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f216;

    /* renamed from: com.kuaishou.weapon.p0.ʽˑ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class RunnableC0144 implements Runnable {
        public RunnableC0144() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0145 m1703 = C0145.m1703(C0143.this.f216);
                if (m1703.m1706(C0145.f218, 0) != 1) {
                    return;
                }
                long m1732 = m1703.m1732(C0145.f274);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - m1732 < m1703.m1706(C0145.f289, 2) * C0215.f623) {
                    return;
                }
                try {
                    String m1595 = new C0106(C0143.this.f216).m1595(C0102.f80);
                    int intValue = Integer.valueOf(C0102.f80).intValue();
                    if (m1595 != null && m1595.length() > 10) {
                        new C0182(C0143.this.f216, m1595, intValue).m1900("1000");
                    }
                } catch (Throwable unused) {
                }
                m1703.m1726(C0145.f274, currentTimeMillis);
            } catch (Throwable unused2) {
            }
        }
    }

    public C0143(Context context) {
        this.f216 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0143 m1701(Context context) {
        if (f215 == null) {
            synchronized (C0143.class) {
                if (f215 == null) {
                    f215 = new C0143(context);
                }
            }
        }
        return f215;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1702() {
        C0129.m1680().m1681(new RunnableC0144());
    }
}
