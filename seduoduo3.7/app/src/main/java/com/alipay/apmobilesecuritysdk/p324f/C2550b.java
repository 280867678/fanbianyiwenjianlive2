package com.alipay.apmobilesecuritysdk.p324f;

import java.util.LinkedList;

/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: classes.dex */
public final class C2550b {

    /* renamed from: a */
    public static C2550b f8733a = new C2550b();

    /* renamed from: b */
    public Thread f8734b = null;

    /* renamed from: c */
    public LinkedList<Runnable> f8735c = new LinkedList<>();

    /* renamed from: a */
    public static C2550b m35728a() {
        return f8733a;
    }

    /* renamed from: a */
    public final synchronized void m35726a(Runnable runnable) {
        this.f8735c.add(runnable);
        if (this.f8734b == null) {
            this.f8734b = new Thread(new RunnableC2551c(this));
            this.f8734b.start();
        }
    }
}
