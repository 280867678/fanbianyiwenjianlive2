package com.io.liquidlink.e;

import com.pm.liquidlink.b.b;
import com.pm.liquidlink.b.c;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class l implements Callable {

    /* renamed from: a */
    final /* synthetic */ long f510a;

    /* renamed from: b */
    final /* synthetic */ a f511b;

    public l(a aVar, long j) {
        this.f511b = aVar;
        this.f510a = j;
    }

    /* renamed from: a */
    public b call() {
        if (!this.f511b.d.a(this.f510a)) {
            String c = this.f511b.h.c();
            b bVar = new b(c.ERROR, -12);
            bVar.b("初始化时错误：" + c);
            return bVar;
        }
        String b2 = this.f511b.h.b();
        b bVar2 = new b(c.SUCCESS, 0);
        bVar2.c(b2);
        this.f511b.d(bVar2.e());
        return bVar2;
    }
}
