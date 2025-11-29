package com.io.liquidlink.h;

import com.pm.liquidlink.b.b;

/* loaded from: classes3.dex */
class c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ b f565a;

    /* renamed from: b */
    final /* synthetic */ b f566b;

    public c(b bVar, b bVar2) {
        this.f566b = bVar;
        this.f565a = bVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar;
        aVar = this.f566b.c;
        aVar.a(this.f565a);
    }
}
