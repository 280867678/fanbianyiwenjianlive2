package com.alipay.apmobilesecuritysdk.p093f;

import java.util.LinkedList;

/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: classes.dex */
public final class C1387b {

    /* renamed from: a */
    private static C1387b f9490a = new C1387b();

    /* renamed from: b */
    private Thread f9491b = null;

    /* renamed from: c */
    private LinkedList<Runnable> f9492c = new LinkedList<>();

    /* renamed from: a */
    public static C1387b m29121a() {
        return f9490a;
    }

    /* renamed from: a */
    public final synchronized void m29119a(Runnable runnable) {
        this.f9492c.add(runnable);
        if (this.f9491b == null) {
            this.f9491b = new Thread(new RunnableC1388c(this));
            this.f9491b.start();
        }
    }
}
