package com.alipay.security.mobile.module.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f426a;

    /* JADX INFO: Access modifiers changed from: package-private */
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
