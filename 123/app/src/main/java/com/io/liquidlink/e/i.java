package com.io.liquidlink.e;

import com.io.liquidlink.a;
import com.io.liquidlink.a.c;
import com.io.liquidlink.c.d;
import com.pm.liquidlink.b.b;
import java.util.IdentityHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class i implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(a aVar) {
        this.a = aVar;
    }

    private long a(int i) {
        if (i < 3) {
            return 1L;
        }
        return i < 8 ? 5L : 10L;
    }

    @Override // java.lang.Runnable
    public void run() {
        c a;
        String a2;
        b a3;
        a aVar;
        com.pm.liquidlink.a.a aVar2;
        com.pm.liquidlink.a.a b = this.a.d.b();
        if (b == null) {
            a aVar3 = this.a;
            b = aVar3.h.a(aVar3.f);
            if (b == com.pm.liquidlink.a.a.a) {
                b = this.a.h.a();
                a aVar4 = this.a;
                aVar4.h.a(aVar4.f, b);
            }
        }
        if (b == com.pm.liquidlink.a.a.a) {
            this.a.h.g();
        }
        if (b == com.pm.liquidlink.a.a.a || b == com.pm.liquidlink.a.a.d || b == com.pm.liquidlink.a.a.e) {
            this.a.d.a(com.pm.liquidlink.a.a.b);
            c a4 = this.a.j.a();
            this.a.j.b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.a.i.f());
            identityHashMap.put("buildId", this.a.i.g());
            identityHashMap.put("buildDisplay", this.a.i.h());
            identityHashMap.put("brand", this.a.i.i());
            identityHashMap.putAll(this.a.i.n());
            boolean a5 = d.a().a(this.a.c);
            if (a5 && com.pm.liquidlink.c.c.a) {
                com.pm.liquidlink.c.c.b("check device is emulator", new Object[0]);
            }
            identityHashMap.put("simulator", String.valueOf(a5));
            identityHashMap.put("apkInfo", this.a.i.a());
            a = this.a.a(a4);
            if (a != null) {
                if (a.c(2)) {
                    identityHashMap.put("pbHtml", a.b());
                }
                if (a.c(1)) {
                    identityHashMap.put("pbText", a.a());
                }
            }
            int i = 0;
            do {
                com.pm.liquidlink.b.a a6 = com.pm.liquidlink.b.a.a(false);
                a2 = this.a.a(false, "init");
                a3 = a6.a(a2, this.a.i(), identityHashMap);
                try {
                    if (this.a.d.b(a(i)) != null) {
                        i = 0;
                    }
                } catch (InterruptedException unused) {
                }
                i++;
            } while (a3.a() == com.pm.liquidlink.b.c.FAIL);
            this.a.d(a3.e());
            if (a3.a() == com.pm.liquidlink.b.c.SUCCESS) {
                this.a.h.b(a3.d());
                aVar = this.a.d;
                aVar2 = com.pm.liquidlink.a.a.c;
            } else if (a3.a() == com.pm.liquidlink.b.c.ERROR) {
                this.a.h.c(a3.c());
                aVar = this.a.d;
                aVar2 = com.pm.liquidlink.a.a.e;
            } else {
                if (a3.a() == com.pm.liquidlink.b.c.FAIL) {
                    this.a.h.c(a3.c());
                    aVar = this.a.d;
                    aVar2 = com.pm.liquidlink.a.a.d;
                }
                this.a.d.c();
                a aVar5 = this.a;
                aVar5.h.a(aVar5.f, aVar5.d.b());
                return;
            }
            aVar.a(aVar2);
            this.a.d.c();
            a aVar52 = this.a;
            aVar52.h.a(aVar52.f, aVar52.d.b());
            return;
        }
        this.a.e.a(this.a.h.d());
        this.a.d.a(b);
        this.a.e.i();
    }
}
