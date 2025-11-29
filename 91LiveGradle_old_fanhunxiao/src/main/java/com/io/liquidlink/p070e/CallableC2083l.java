package com.io.liquidlink.p070e;

import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.l */
public class CallableC2083l implements Callable {

    /* renamed from: a */
    final /* synthetic */ long f1471a;

    /* renamed from: b */
    final /* synthetic */ HandlerC2072a f1472b;

    CallableC2083l(HandlerC2072a aVar, long j) {
        this.f1472b = aVar;
        this.f1471a = j;
    }

    /* renamed from: a */
    public C2712b call() {
        if (!this.f1472b.f1478d.mo33345a(this.f1471a)) {
            String c = this.f1472b.f1482h.mo33393c();
            C2712b bVar = new C2712b(EnumC2713c.ERROR, -12);
            bVar.mo39770b("初始化时错误：" + c);
            return bVar;
        }
        String b = this.f1472b.f1482h.mo33391b();
        C2712b bVar2 = new C2712b(EnumC2713c.SUCCESS, 0);
        bVar2.mo39772c(b);
        this.f1472b.mo33438d(bVar2.mo39775e());
        return bVar2;
    }
}
