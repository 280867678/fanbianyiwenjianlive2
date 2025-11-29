package com.p037io.liquidlink.p042e;

import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.l */
/* loaded from: classes6.dex */
public class CallableC3067l implements Callable {

    /* renamed from: a */
    final /* synthetic */ long f1307a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3056a f1308b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3067l(HandlerC3056a aVar, long j) {
        this.f1308b = aVar;
        this.f1307a = j;
    }

    /* renamed from: a */
    public C3584b call() {
        if (!this.f1308b.f1314d.m1652a(this.f1307a)) {
            String c = this.f1308b.f1318h.m1591c();
            C3584b bVar = new C3584b(EnumC3585c.ERROR, -12);
            bVar.m1399b("初始化时错误：" + c);
            return bVar;
        }
        String b = this.f1308b.f1318h.m1593b();
        C3584b bVar2 = new C3584b(EnumC3585c.SUCCESS, 0);
        bVar2.m1397c(b);
        this.f1308b.m1539d(bVar2.m1394e());
        return bVar2;
    }
}
