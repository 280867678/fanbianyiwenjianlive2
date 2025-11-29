package com.io.liquidlink.e;

import com.io.liquidlink.a;
import com.io.liquidlink.a.c;
import com.io.liquidlink.c.d;
import com.pm.liquidlink.b.b;
import java.util.IdentityHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f534a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(a aVar) {
        this.f534a = aVar;
    }

    private long a(int i) {
        if (i < 3) {
            return 1L;
        }
        return i < 8 ? 5L : 10L;
    }

    @Override // java.lang.Runnable
    public void run() {
        c a2;
        String a3;
        b a4;
        a aVar;
        com.pm.liquidlink.a.a aVar2;
        com.pm.liquidlink.a.a b2 = this.f534a.d.b();
        if (b2 == null) {
            a aVar3 = this.f534a;
            b2 = aVar3.h.a(aVar3.f);
            if (b2 == com.pm.liquidlink.a.a.f631a) {
                b2 = this.f534a.h.a();
                a aVar4 = this.f534a;
                aVar4.h.a(aVar4.f, b2);
            }
        }
        if (b2 == com.pm.liquidlink.a.a.f631a) {
            this.f534a.h.g();
        }
        if (b2 == com.pm.liquidlink.a.a.f631a || b2 == com.pm.liquidlink.a.a.d || b2 == com.pm.liquidlink.a.a.e) {
            this.f534a.d.a(com.pm.liquidlink.a.a.f632b);
            c a5 = this.f534a.j.a();
            this.f534a.j.b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f534a.i.f());
            identityHashMap.put("buildId", this.f534a.i.g());
            identityHashMap.put("buildDisplay", this.f534a.i.h());
            identityHashMap.put("brand", this.f534a.i.i());
            identityHashMap.putAll(this.f534a.i.n());
            boolean a6 = d.a().a(this.f534a.c);
            if (a6 && com.pm.liquidlink.c.c.f643a) {
                com.pm.liquidlink.c.c.b("check device is emulator", new Object[0]);
            }
            identityHashMap.put("simulator", String.valueOf(a6));
            identityHashMap.put("apkInfo", this.f534a.i.a());
            a2 = this.f534a.a(a5);
            if (a2 != null) {
                if (a2.c(2)) {
                    identityHashMap.put("pbHtml", a2.b());
                }
                if (a2.c(1)) {
                    identityHashMap.put("pbText", a2.a());
                }
            }
            int i = 0;
            do {
                com.pm.liquidlink.b.a a7 = com.pm.liquidlink.b.a.a(false);
                a3 = this.f534a.a(false, "init");
                a4 = a7.a(a3, this.f534a.i(), identityHashMap);
                try {
                    if (this.f534a.d.b(a(i)) != null) {
                        i = 0;
                    }
                } catch (InterruptedException unused) {
                }
                i++;
            } while (a4.a() == com.pm.liquidlink.b.c.FAIL);
            this.f534a.d(a4.e());
            if (a4.a() == com.pm.liquidlink.b.c.SUCCESS) {
                this.f534a.h.b(a4.d());
                aVar = this.f534a.d;
                aVar2 = com.pm.liquidlink.a.a.c;
            } else if (a4.a() == com.pm.liquidlink.b.c.ERROR) {
                this.f534a.h.c(a4.c());
                aVar = this.f534a.d;
                aVar2 = com.pm.liquidlink.a.a.e;
            } else {
                if (a4.a() == com.pm.liquidlink.b.c.FAIL) {
                    this.f534a.h.c(a4.c());
                    aVar = this.f534a.d;
                    aVar2 = com.pm.liquidlink.a.a.d;
                }
                this.f534a.d.c();
                a aVar5 = this.f534a;
                aVar5.h.a(aVar5.f, aVar5.d.b());
                return;
            }
            aVar.a(aVar2);
            this.f534a.d.c();
            a aVar52 = this.f534a;
            aVar52.h.a(aVar52.f, aVar52.d.b());
            return;
        }
        this.f534a.e.a(this.f534a.h.d());
        this.f534a.d.a(b2);
        this.f534a.e.i();
    }
}
