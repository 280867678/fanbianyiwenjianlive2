package com.alipay.apmobilesecuritysdk.p065f;

import java.util.LinkedList;

/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: classes2.dex */
public final class C2684b {

    /* renamed from: a */
    private static C2684b f5262a = new C2684b();

    /* renamed from: b */
    private Thread f5263b = null;

    /* renamed from: c */
    private LinkedList<Runnable> f5264c = new LinkedList<>();

    /* renamed from: a */
    public static C2684b m67011a() {
        return f5262a;
    }

    /* renamed from: a */
    public final synchronized void m67009a(Runnable runnable) {
        this.f5264c.add(runnable);
        if (this.f5263b == null) {
            this.f5263b = new Thread(new RunnableC2685c(this));
            this.f5263b.start();
        }
    }
}
