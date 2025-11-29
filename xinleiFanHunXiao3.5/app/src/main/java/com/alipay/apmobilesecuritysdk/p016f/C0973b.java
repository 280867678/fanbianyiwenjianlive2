package com.alipay.apmobilesecuritysdk.p016f;

import java.util.LinkedList;

/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: classes.dex */
public final class C0973b {

    /* renamed from: a */
    private static C0973b f215a = new C0973b();

    /* renamed from: b */
    private Thread f216b = null;

    /* renamed from: c */
    private LinkedList<Runnable> f217c = new LinkedList<>();

    /* renamed from: a */
    public static C0973b m2317a() {
        return f215a;
    }

    /* renamed from: a */
    public final synchronized void m2315a(Runnable runnable) {
        this.f217c.add(runnable);
        if (this.f216b == null) {
            this.f216b = new Thread(new RunnableC0974c(this));
            this.f216b.start();
        }
    }
}
