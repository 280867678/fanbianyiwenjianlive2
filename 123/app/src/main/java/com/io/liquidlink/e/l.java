package com.io.liquidlink.e;

import com.pm.liquidlink.b.b;
import com.pm.liquidlink.b.c;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
class l implements Callable {
    final /* synthetic */ long a;
    final /* synthetic */ a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(a aVar, long j) {
        this.b = aVar;
        this.a = j;
    }

    /* renamed from: a */
    public b call() {
        if (!this.b.d.a(this.a)) {
            String c = this.b.h.c();
            b bVar = new b(c.ERROR, -12);
            bVar.b("初始化时错误：" + c);
            return bVar;
        }
        String b = this.b.h.b();
        b bVar2 = new b(c.SUCCESS, 0);
        bVar2.c(b);
        this.b.d(bVar2.e());
        return bVar2;
    }
}
