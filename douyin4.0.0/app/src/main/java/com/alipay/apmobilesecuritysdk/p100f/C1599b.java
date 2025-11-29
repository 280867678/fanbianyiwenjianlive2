package com.alipay.apmobilesecuritysdk.p100f;

import java.util.LinkedList;

/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: classes.dex */
public final class C1599b {

    /* renamed from: a */
    private static C1599b f11020a = new C1599b();

    /* renamed from: b */
    private Thread f11021b = null;

    /* renamed from: c */
    private LinkedList<Runnable> f11022c = new LinkedList<>();

    /* renamed from: a */
    public static C1599b m32965a() {
        return f11020a;
    }

    /* renamed from: a */
    public final synchronized void m32963a(Runnable runnable) {
        this.f11022c.add(runnable);
        if (this.f11021b == null) {
            this.f11021b = new Thread(new RunnableC1600c(this));
            this.f11021b.start();
        }
    }
}
