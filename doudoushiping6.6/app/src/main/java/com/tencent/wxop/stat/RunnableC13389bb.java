package com.tencent.wxop.stat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.bb */
/* loaded from: classes5.dex */
public class RunnableC13389bb implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f46835a;

    /* renamed from: b */
    final /* synthetic */ C13381au f46836b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13389bb(C13381au auVar, int i) {
        this.f46836b = auVar;
        this.f46835a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f46836b.m26307b(this.f46835a, true);
        this.f46836b.m26307b(this.f46835a, false);
    }
}
