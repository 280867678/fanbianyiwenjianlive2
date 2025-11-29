package com.p037io.liquidlink.p042e;

import com.p037io.liquidlink.C3037a;
import com.p037io.liquidlink.p038a.C3040c;
import com.p037io.liquidlink.p040c.C3048d;
import com.p054pm.liquidlink.p055a.C3566a;
import com.p054pm.liquidlink.p056b.C3571a;
import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import com.p054pm.liquidlink.p057c.C3578c;
import java.util.IdentityHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.i */
/* loaded from: classes7.dex */
public class RunnableC3062i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ HandlerC3054a f1301a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3062i(HandlerC3054a aVar) {
        this.f1301a = aVar;
    }

    /* renamed from: a */
    private long m1422a(int i) {
        if (i < 3) {
            return 1L;
        }
        return i < 8 ? 5L : 10L;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3040c a;
        String a2;
        C3572b a3;
        C3037a aVar;
        C3566a aVar2;
        C3566a b = this.f1301a.f1314d.m1523b();
        if (b == null) {
            HandlerC3054a aVar3 = this.f1301a;
            b = aVar3.f1318h.m1469a(aVar3.f1316f);
            if (b == C3566a.f1467a) {
                b = this.f1301a.f1318h.m1472a();
                HandlerC3054a aVar4 = this.f1301a;
                aVar4.f1318h.m1468a(aVar4.f1316f, b);
            }
        }
        if (b == C3566a.f1467a) {
            this.f1301a.f1318h.m1459g();
        }
        if (b == C3566a.f1467a || b == C3566a.f1470d || b == C3566a.f1471e) {
            this.f1301a.f1314d.m1524a(C3566a.f1468b);
            C3040c a4 = this.f1301a.f1320j.m1520a();
            this.f1301a.f1320j.m1514b();
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put("model", this.f1301a.f1319i.m1375f());
            identityHashMap.put("buildId", this.f1301a.f1319i.m1374g());
            identityHashMap.put("buildDisplay", this.f1301a.f1319i.m1373h());
            identityHashMap.put("brand", this.f1301a.f1319i.m1372i());
            identityHashMap.putAll(this.f1301a.f1319i.m1367n());
            boolean a5 = C3048d.m1453a().m1452a(this.f1301a.f1313c);
            if (a5 && C3578c.f1495a) {
                C3578c.m1263b("check device is emulator", new Object[0]);
            }
            identityHashMap.put("simulator", String.valueOf(a5));
            identityHashMap.put("apkInfo", this.f1301a.f1319i.m1381a());
            a = this.f1301a.m1435a(a4);
            if (a != null) {
                if (a.m1504c(2)) {
                    identityHashMap.put("pbHtml", a.m1508b());
                }
                if (a.m1504c(1)) {
                    identityHashMap.put("pbText", a.m1512a());
                }
            }
            int i = 0;
            do {
                C3571a a6 = C3571a.m1278a(false);
                a2 = this.f1301a.m1431a(false, "init");
                a3 = a6.m1281a(a2, this.f1301a.m1407i(), identityHashMap);
                try {
                    if (this.f1301a.f1314d.m1522b(m1422a(i)) != null) {
                        i = 0;
                    }
                } catch (InterruptedException unused) {
                }
                i++;
            } while (a3.m1277a() == EnumC3573c.FAIL);
            this.f1301a.m1412d(a3.m1267e());
            if (a3.m1277a() == EnumC3573c.SUCCESS) {
                this.f1301a.f1318h.m1465b(a3.m1269d());
                aVar = this.f1301a.f1314d;
                aVar2 = C3566a.f1469c;
            } else if (a3.m1277a() == EnumC3573c.ERROR) {
                this.f1301a.f1318h.m1463c(a3.m1271c());
                aVar = this.f1301a.f1314d;
                aVar2 = C3566a.f1471e;
            } else {
                if (a3.m1277a() == EnumC3573c.FAIL) {
                    this.f1301a.f1318h.m1463c(a3.m1271c());
                    aVar = this.f1301a.f1314d;
                    aVar2 = C3566a.f1470d;
                }
                this.f1301a.f1314d.m1521c();
                HandlerC3054a aVar5 = this.f1301a;
                aVar5.f1318h.m1468a(aVar5.f1316f, aVar5.f1314d.m1523b());
                return;
            }
            aVar.m1524a(aVar2);
            this.f1301a.f1314d.m1521c();
            HandlerC3054a aVar52 = this.f1301a;
            aVar52.f1318h.m1468a(aVar52.f1316f, aVar52.f1314d.m1523b());
            return;
        }
        this.f1301a.f1315e.m1488a(this.f1301a.f1318h.m1462d());
        this.f1301a.f1314d.m1524a(b);
        this.f1301a.f1315e.m1473i();
    }
}
