package com.io.liquidlink.p070e;

import com.io.liquidlink.C2055a;
import com.io.liquidlink.p066a.C2058c;
import com.io.liquidlink.p068c.C2066d;
import com.pm.liquidlink.p087a.C2706a;
import com.pm.liquidlink.p088b.C2711a;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import com.pm.liquidlink.p089c.C2718c;
import java.util.IdentityHashMap;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.i */
public class RunnableC2080i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ HandlerC2072a f1465a;

    RunnableC2080i(HandlerC2072a aVar) {
        this.f1465a = aVar;
    }

    /* renamed from: a */
    private long m1819a(int i) {
        if (i < 3) {
            return 1;
        }
        return i < 8 ? 5 : 10;
    }

    public void run() {
        C2712b a;
        C2055a aVar;
        C2706a aVar2;
        C2706a b = this.f1465a.f1478d.mo33346b();
        if (b == null) {
            HandlerC2072a aVar3 = this.f1465a;
            b = aVar3.f1482h.mo33386a(aVar3.f1480f);
            if (b == C2706a.f1779a) {
                b = this.f1465a.f1482h.mo33385a();
                HandlerC2072a aVar4 = this.f1465a;
                aVar4.f1482h.mo33389a(aVar4.f1480f, b);
            }
        }
        if (b == C2706a.f1779a) {
            this.f1465a.f1482h.mo33398g();
        }
        if (b == C2706a.f1779a || b == C2706a.f1782d || b == C2706a.f1783e) {
            this.f1465a.f1478d.mo33343a(C2706a.f1780b);
            C2058c a2 = this.f1465a.f1484j.mo33349a();
            this.f1465a.f1484j.mo33351b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f1465a.f1483i.mo33462f());
            identityHashMap.put("buildId", this.f1465a.f1483i.mo33463g());
            identityHashMap.put("buildDisplay", this.f1465a.f1483i.mo33464h());
            identityHashMap.put("brand", this.f1465a.f1483i.mo33465i());
            identityHashMap.putAll(this.f1465a.f1483i.mo33470n());
            boolean a3 = C2066d.m1787a().mo33401a(this.f1465a.f1477c);
            if (a3 && C2718c.f1804a) {
                C2718c.m2092b("check device is emulator", new Object[0]);
            }
            identityHashMap.put("simulator", String.valueOf(a3));
            identityHashMap.put("apkInfo", this.f1465a.f1483i.mo33457a());
            C2058c cVar = this.f1465a.m1803a(a2);
            if (cVar != null) {
                if (cVar.mo33360c(2)) {
                    identityHashMap.put("pbHtml", cVar.mo33356b());
                }
                if (cVar.mo33360c(1)) {
                    identityHashMap.put("pbText", cVar.mo33353a());
                }
            }
            int i = 0;
            do {
                a = C2711a.m2072a(false).mo39765a(this.f1465a.m1807a(false, "init"), this.f1465a.mo33442i(), identityHashMap);
                try {
                    if (this.f1465a.f1478d.mo33347b(m1819a(i)) != null) {
                        i = 0;
                    }
                } catch (InterruptedException unused) {
                }
                i++;
            } while (a.mo39766a() == EnumC2713c.FAIL);
            this.f1465a.mo33438d(a.mo39775e());
            if (a.mo39766a() == EnumC2713c.SUCCESS) {
                this.f1465a.f1482h.mo33392b(a.mo39773d());
                aVar = this.f1465a.f1478d;
                aVar2 = C2706a.f1781c;
            } else if (a.mo39766a() == EnumC2713c.ERROR) {
                this.f1465a.f1482h.mo33394c(a.mo39771c());
                aVar = this.f1465a.f1478d;
                aVar2 = C2706a.f1783e;
            } else {
                if (a.mo39766a() == EnumC2713c.FAIL) {
                    this.f1465a.f1482h.mo33394c(a.mo39771c());
                    aVar = this.f1465a.f1478d;
                    aVar2 = C2706a.f1782d;
                }
                this.f1465a.f1478d.mo33348c();
                HandlerC2072a aVar5 = this.f1465a;
                aVar5.f1482h.mo33389a(aVar5.f1480f, aVar5.f1478d.mo33346b());
                return;
            }
            aVar.mo33343a(aVar2);
            this.f1465a.f1478d.mo33348c();
            HandlerC2072a aVar52 = this.f1465a;
            aVar52.f1482h.mo33389a(aVar52.f1480f, aVar52.f1478d.mo33346b());
            return;
        }
        this.f1465a.f1479e.mo33368a(this.f1465a.f1482h.mo33395d());
        this.f1465a.f1478d.mo33343a(b);
        this.f1465a.f1479e.mo33383i();
    }
}
