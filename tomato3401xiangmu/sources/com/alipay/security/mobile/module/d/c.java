package com.alipay.security.mobile.module.d;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ b f442a;

    public c(b bVar) {
        this.f442a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f442a.b();
        } catch (Exception e) {
            d.a(e);
        }
    }
}
