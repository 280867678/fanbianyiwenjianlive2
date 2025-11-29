package e.t.a.i.l0.d;

import e.t.a.i.l0.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: RequestNormalPermissions.java */
/* loaded from: classes2.dex */
public class h extends a {
    public h(e eVar) {
        super(eVar);
    }

    @Override // e.t.a.i.l0.d.b
    public void a(List<String> list) {
        HashSet hashSet = new HashSet(this.f14022b.f14033i);
        hashSet.addAll(list);
        this.f14022b.a(hashSet, this);
    }

    @Override // e.t.a.i.l0.d.b
    public void request() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f14022b.f14028d) {
            if (b.a(this.f14022b.f14025a, str)) {
                this.f14022b.f14033i.add(str);
            } else {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            a();
            return;
        }
        e eVar = this.f14022b;
        if (!eVar.f14031g || (eVar.o == null && eVar.p == null)) {
            e eVar2 = this.f14022b;
            eVar2.a(eVar2.f14028d, this);
            return;
        }
        e eVar3 = this.f14022b;
        eVar3.f14031g = false;
        eVar3.j.addAll(arrayList);
        e eVar4 = this.f14022b;
        e.t.a.i.l0.c.b bVar = eVar4.p;
        if (bVar != null) {
            bVar.a(this.f14023c, arrayList, true);
        } else {
            eVar4.o.a(this.f14023c, arrayList);
        }
    }
}
