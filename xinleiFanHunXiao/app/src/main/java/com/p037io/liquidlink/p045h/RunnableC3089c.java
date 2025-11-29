package com.p037io.liquidlink.p045h;

import com.p054pm.liquidlink.p056b.C3584b;

/* renamed from: com.io.liquidlink.h.c */
/* loaded from: classes6.dex */
class RunnableC3089c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C3584b f1376a;

    /* renamed from: b */
    final /* synthetic */ RunnableC3088b f1377b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3089c(RunnableC3088b bVar, C3584b bVar2) {
        this.f1377b = bVar;
        this.f1376a = bVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC3087a aVar;
        aVar = this.f1377b.f1373c;
        aVar.mo1461a(this.f1376a);
    }
}
