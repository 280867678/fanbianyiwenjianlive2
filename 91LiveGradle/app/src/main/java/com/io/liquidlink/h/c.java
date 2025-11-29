package com.io.liquidlink.h;

import com.pm.liquidlink.b.b;

/* loaded from: classes3.dex */
class c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ b f536a;

    /* renamed from: b */
    final /* synthetic */ b f537b;

    public c(b bVar, b bVar2) {
        this.f537b = bVar;
        this.f536a = bVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar;
        aVar = this.f537b.c;
        aVar.a(this.f536a);
    }
}
