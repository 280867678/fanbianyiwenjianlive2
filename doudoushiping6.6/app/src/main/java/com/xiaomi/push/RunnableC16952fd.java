package com.xiaomi.push;

/* renamed from: com.xiaomi.push.fd */
/* loaded from: classes5.dex */
class RunnableC16952fd implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f53340a;

    /* renamed from: b */
    final /* synthetic */ AbstractC16949fa f53341b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16952fd(AbstractC16949fa faVar, String str) {
        this.f53341b = faVar;
        this.f53340a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        C16838by.m21236a().m21230a(this.f53340a, true);
    }
}
