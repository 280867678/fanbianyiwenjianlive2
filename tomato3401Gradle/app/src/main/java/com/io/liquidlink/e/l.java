package com.io.liquidlink.e;

import com.pm.liquidlink.b.b;
import com.pm.liquidlink.b.c;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
class l implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ long f539a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a f540b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(a aVar, long j) {
        this.f540b = aVar;
        this.f539a = j;
    }

    /* renamed from: a */
    public b call() {
        if (!this.f540b.d.a(this.f539a)) {
            String c = this.f540b.h.c();
            b bVar = new b(c.ERROR, -12);
            bVar.b("初始化时错误：" + c);
            return bVar;
        }
        String b2 = this.f540b.h.b();
        b bVar2 = new b(c.SUCCESS, 0);
        bVar2.c(b2);
        this.f540b.d(bVar2.e());
        return bVar2;
    }
}
