package com.alipay.security.mobile.module.d;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ b f426a;

    public c(b bVar) {
        this.f426a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f426a.b();
        } catch (Exception e) {
            d.a(e);
        }
    }
}
