package com.coloros.ocs.base.p129b;

import java.util.concurrent.Callable;

/* renamed from: com.coloros.ocs.base.b.l */
/* loaded from: classes2.dex */
final class RunnableC4041l implements Runnable {

    /* renamed from: a */
    private Callable f11760a;

    /* renamed from: b */
    private C4036j f11761b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4041l(C4036j jVar, Callable callable) {
        this.f11761b = jVar;
        this.f11760a = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f11761b.m57096a((C4036j) this.f11760a.call());
        } catch (Exception e) {
            this.f11761b.m57097a(e);
        }
    }
}
