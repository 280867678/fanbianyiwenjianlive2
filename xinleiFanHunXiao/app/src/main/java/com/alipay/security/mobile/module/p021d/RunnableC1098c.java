package com.alipay.security.mobile.module.p021d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.security.mobile.module.d.c */
/* loaded from: classes.dex */
public final class RunnableC1098c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1097b f761a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1098c(C1097b bVar) {
        this.f761a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f761a.m1922b();
        } catch (Exception e) {
            C1099d.m1919a(e);
        }
    }
}
