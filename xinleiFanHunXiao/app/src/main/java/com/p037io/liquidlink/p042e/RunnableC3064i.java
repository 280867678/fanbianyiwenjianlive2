package com.p037io.liquidlink.p042e;

import com.p037io.liquidlink.C3039a;
import com.p037io.liquidlink.p038a.C3042c;
import com.p037io.liquidlink.p040c.C3050d;
import com.p054pm.liquidlink.p055a.C3578a;
import com.p054pm.liquidlink.p056b.C3583a;
import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import com.p054pm.liquidlink.p057c.C3590c;
import java.util.IdentityHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.i */
/* loaded from: classes6.dex */
public class RunnableC3064i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ HandlerC3056a f1301a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3064i(HandlerC3056a aVar) {
        this.f1301a = aVar;
    }

    /* renamed from: a */
    private long m1549a(int i) {
        if (i < 3) {
            return 1L;
        }
        return i < 8 ? 5L : 10L;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3042c a;
        String a2;
        C3584b a3;
        C3039a aVar;
        C3578a aVar2;
        C3578a b = this.f1301a.f1314d.m1650b();
        if (b == null) {
            HandlerC3056a aVar3 = this.f1301a;
            b = aVar3.f1318h.m1596a(aVar3.f1316f);
            if (b == C3578a.f1468a) {
                b = this.f1301a.f1318h.m1599a();
                HandlerC3056a aVar4 = this.f1301a;
                aVar4.f1318h.m1595a(aVar4.f1316f, b);
            }
        }
        if (b == C3578a.f1468a) {
            this.f1301a.f1318h.m1586g();
        }
        if (b == C3578a.f1468a || b == C3578a.f1471d || b == C3578a.f1472e) {
            this.f1301a.f1314d.m1651a(C3578a.f1469b);
            C3042c a4 = this.f1301a.f1320j.m1647a();
            this.f1301a.f1320j.m1641b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f1301a.f1319i.m1502f());
            identityHashMap.put("buildId", this.f1301a.f1319i.m1501g());
            identityHashMap.put("buildDisplay", this.f1301a.f1319i.m1500h());
            identityHashMap.put("brand", this.f1301a.f1319i.m1499i());
            identityHashMap.putAll(this.f1301a.f1319i.m1494n());
            boolean a5 = C3050d.m1580a().m1579a(this.f1301a.f1313c);
            if (a5 && C3590c.f1496a) {
                C3590c.m1390b("check device is emulator", new Object[0]);
            }
            identityHashMap.put("simulator", String.valueOf(a5));
            identityHashMap.put("apkInfo", this.f1301a.f1319i.m1508a());
            a = this.f1301a.m1562a(a4);
            if (a != null) {
                if (a.m1631c(2)) {
                    identityHashMap.put("pbHtml", a.m1635b());
                }
                if (a.m1631c(1)) {
                    identityHashMap.put("pbText", a.m1639a());
                }
            }
            int i = 0;
            do {
                C3583a a6 = C3583a.m1405a(false);
                a2 = this.f1301a.m1558a(false, "init");
                a3 = a6.m1408a(a2, this.f1301a.m1534i(), identityHashMap);
                try {
                    if (this.f1301a.f1314d.m1649b(m1549a(i)) != null) {
                        i = 0;
                    }
                } catch (InterruptedException unused) {
                }
                i++;
            } while (a3.m1404a() == EnumC3585c.FAIL);
            this.f1301a.m1539d(a3.m1394e());
            if (a3.m1404a() == EnumC3585c.SUCCESS) {
                this.f1301a.f1318h.m1592b(a3.m1396d());
                aVar = this.f1301a.f1314d;
                aVar2 = C3578a.f1470c;
            } else if (a3.m1404a() == EnumC3585c.ERROR) {
                this.f1301a.f1318h.m1590c(a3.m1398c());
                aVar = this.f1301a.f1314d;
                aVar2 = C3578a.f1472e;
            } else {
                if (a3.m1404a() == EnumC3585c.FAIL) {
                    this.f1301a.f1318h.m1590c(a3.m1398c());
                    aVar = this.f1301a.f1314d;
                    aVar2 = C3578a.f1471d;
                }
                this.f1301a.f1314d.m1648c();
                HandlerC3056a aVar5 = this.f1301a;
                aVar5.f1318h.m1595a(aVar5.f1316f, aVar5.f1314d.m1650b());
                return;
            }
            aVar.m1651a(aVar2);
            this.f1301a.f1314d.m1648c();
            HandlerC3056a aVar52 = this.f1301a;
            aVar52.f1318h.m1595a(aVar52.f1316f, aVar52.f1314d.m1650b());
            return;
        }
        this.f1301a.f1315e.m1615a(this.f1301a.f1318h.m1589d());
        this.f1301a.f1314d.m1651a(b);
        this.f1301a.f1315e.m1600i();
    }
}
