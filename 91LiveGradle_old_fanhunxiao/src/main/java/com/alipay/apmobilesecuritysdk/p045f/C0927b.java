package com.alipay.apmobilesecuritysdk.p045f;

import java.util.LinkedList;

/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
public final class C0927b {

    /* renamed from: a */
    private static C0927b f882a = new C0927b();

    /* renamed from: b */
    private Thread f883b = null;

    /* renamed from: c */
    private LinkedList<Runnable> f884c = new LinkedList<>();

    /* renamed from: a */
    public static C0927b m1035a() {
        return f882a;
    }

    /* renamed from: a */
    public final synchronized void mo12603a(Runnable runnable) {
        this.f884c.add(runnable);
        if (this.f883b == null) {
            this.f883b = new Thread(new RunnableC0928c(this));
            this.f883b.start();
        }
    }
}
