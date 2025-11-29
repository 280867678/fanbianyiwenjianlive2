package com.p037io.liquidlink.p045h;

import com.p054pm.liquidlink.p056b.C3572b;

/* renamed from: com.io.liquidlink.h.c */
/* loaded from: classes7.dex */
class RunnableC3087c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C3572b f1376a;

    /* renamed from: b */
    final /* synthetic */ RunnableC3086b f1377b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3087c(RunnableC3086b bVar, C3572b bVar2) {
        this.f1377b = bVar;
        this.f1376a = bVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC3085a aVar;
        aVar = this.f1377b.f1373c;
        aVar.mo1334a(this.f1376a);
    }
}
