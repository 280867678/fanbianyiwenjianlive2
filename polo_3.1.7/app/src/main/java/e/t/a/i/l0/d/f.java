package e.t.a.i.l0.d;

import e.t.a.i.l0.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RequestBackgroundLocationPermission.java */
/* loaded from: classes2.dex */
public class f extends a {
    public f(e eVar) {
        super(eVar);
    }

    @Override // e.t.a.i.l0.d.b
    public void a(List<String> list) {
        this.f14022b.a(this);
    }

    @Override // e.t.a.i.l0.d.b
    public void request() {
        e eVar = this.f14022b;
        if (eVar.f14030f) {
            boolean a2 = b.a(eVar.f14025a, "android.permission.ACCESS_FINE_LOCATION");
            boolean a3 = b.a(this.f14022b.f14025a, "android.permission.ACCESS_COARSE_LOCATION");
            if (a2 || a3) {
                e eVar2 = this.f14022b;
                if (eVar2.o == null && eVar2.p == null) {
                    a(null);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                e eVar3 = this.f14022b;
                e.t.a.i.l0.c.b bVar = eVar3.p;
                if (bVar != null) {
                    bVar.a(this.f14023c, arrayList, true);
                    return;
                } else {
                    eVar3.o.a(this.f14023c, arrayList);
                    return;
                }
            }
        }
        a();
    }
}
