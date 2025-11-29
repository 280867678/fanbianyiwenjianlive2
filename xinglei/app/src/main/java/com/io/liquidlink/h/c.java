package com.io.liquidlink.h;

import com.pm.liquidlink.b.b;

/* loaded from: classes6.dex */
class c implements Runnable {
    final /* synthetic */ b a;
    final /* synthetic */ b b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar, b bVar2) {
        this.b = bVar;
        this.a = bVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar;
        aVar = this.b.c;
        aVar.a(this.a);
    }
}
