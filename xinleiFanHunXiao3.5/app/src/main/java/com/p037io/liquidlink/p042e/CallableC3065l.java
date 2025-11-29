package com.p037io.liquidlink.p042e;

import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import java.util.concurrent.Callable;

/* renamed from: com.io.liquidlink.e.l */
/* loaded from: classes7.dex */
class CallableC3065l implements Callable {

    /* renamed from: a */
    final /* synthetic */ long f1307a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3054a f1308b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3065l(HandlerC3054a aVar, long j) {
        this.f1308b = aVar;
        this.f1307a = j;
    }

    /* renamed from: a */
    public C3572b call() {
        if (!this.f1308b.f1314d.m1525a(this.f1307a)) {
            String c = this.f1308b.f1318h.m1464c();
            C3572b bVar = new C3572b(EnumC3573c.ERROR, -12);
            bVar.m1272b("初始化时错误：" + c);
            return bVar;
        }
        String b = this.f1308b.f1318h.m1466b();
        C3572b bVar2 = new C3572b(EnumC3573c.SUCCESS, 0);
        bVar2.m1270c(b);
        this.f1308b.m1412d(bVar2.m1267e());
        return bVar2;
    }
}
