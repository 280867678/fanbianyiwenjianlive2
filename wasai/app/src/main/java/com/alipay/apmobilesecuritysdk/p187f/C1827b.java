package com.alipay.apmobilesecuritysdk.p187f;

import java.util.LinkedList;

/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: classes.dex */
public final class C1827b {

    /* renamed from: a */
    private static C1827b f8084a = new C1827b();

    /* renamed from: b */
    private Thread f8085b = null;

    /* renamed from: c */
    private LinkedList<Runnable> f8086c = new LinkedList<>();

    /* renamed from: a */
    public static C1827b m16628a() {
        return f8084a;
    }

    /* renamed from: a */
    public final synchronized void m16626a(Runnable runnable) {
        this.f8086c.add(runnable);
        if (this.f8085b == null) {
            this.f8085b = new Thread(new RunnableC1828c(this));
            this.f8085b.start();
        }
    }
}
