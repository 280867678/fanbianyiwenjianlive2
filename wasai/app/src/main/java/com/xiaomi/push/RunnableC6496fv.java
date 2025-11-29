package com.xiaomi.push;

/* renamed from: com.xiaomi.push.fv */
/* loaded from: classes2.dex */
class RunnableC6496fv implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AbstractC6493fs f24670a;

    /* renamed from: a */
    final /* synthetic */ String f24671a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6496fv(AbstractC6493fs fsVar, String str) {
        this.f24670a = fsVar;
        this.f24671a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6386cs.m2360a().m2348a(this.f24671a, true);
    }
}
