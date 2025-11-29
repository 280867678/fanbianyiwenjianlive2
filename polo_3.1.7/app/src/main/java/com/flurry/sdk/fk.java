package com.flurry.sdk;

import android.support.annotation.NonNull;
import com.flurry.sdk.be;
import com.flurry.sdk.fu;
import com.flurry.sdk.fy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class fk extends fr {

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, List<jq>> f2024b = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public List<fu> f2023a = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public be.a f2025d = new be.a();

    public fk(fm fmVar) {
        super("DropModule", fmVar);
        this.f2023a.add(new ft());
        this.f2023a.add(new fs());
        this.f2023a.add(new fv());
        this.f2023a.add(new fw());
    }

    public static /* synthetic */ void b(fk fkVar, jq jqVar) {
        if (f(jqVar)) {
            cy.a(4, "DropModule", "Resetting drop rules");
            for (fu fuVar : fkVar.f2023a) {
                fuVar.a();
            }
            cy.a(4, "DropModule", "Reset start timed event record");
            fkVar.f2024b.clear();
        }
    }

    private List<jq> e(@NonNull jq jqVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<jq>> entry : this.f2024b.entrySet()) {
            for (jq jqVar2 : entry.getValue()) {
                gn gnVar = (gn) jqVar2.f();
                String str = gnVar.f2159a;
                int i2 = gnVar.f2160b;
                long currentTimeMillis = System.currentTimeMillis();
                arrayList.add(gm.a(str, i2, gnVar.f2161c, gnVar.f2162d, currentTimeMillis, currentTimeMillis - gnVar.f2167i));
                this.f2025d.f1614c++;
            }
        }
        arrayList.add(jqVar);
        return arrayList;
    }

    public static boolean f(@NonNull jq jqVar) {
        return jqVar.a().equals(jo.FLUSH_FRAME) && ((ip) jqVar.f()).f2238b.equals(fy.a.REASON_SESSION_FINALIZE.j);
    }

    @Override // com.flurry.sdk.fr
    public final void a(final jq jqVar) {
        runAsync(new eb() { // from class: com.flurry.sdk.fk.1
            @Override // com.flurry.sdk.eb
            public final void a() {
                fk.a(fk.this, fk.a(fk.this, jqVar));
                fk.b(fk.this, jqVar);
            }
        });
    }

    public static void a(@NonNull jq jqVar, @NonNull jq jqVar2) {
        gn gnVar = (gn) jqVar.f();
        gn gnVar2 = (gn) jqVar2.f();
        gnVar2.f2160b = gnVar.f2160b;
        gnVar2.f2165g = gnVar2.f2167i - gnVar.f2167i;
        Map<String, String> map = gnVar.f2161c;
        Map<String, String> map2 = gnVar2.f2161c;
        if (!(map == null || map2 == null)) {
            Map<String, String> map3 = gnVar.f2162d;
            Map<String, String> map4 = gnVar2.f2162d;
            if (map3.get(dz.b("fl.parameter.limit.exceeded")) != null) {
                map4.putAll(map3);
                map2.clear();
                return;
            }
            if (!map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey())) {
                        map2.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map2.size() > 10) {
                map4.put(dz.b("fl.parameter.limit.exceeded.on.endevent"), dz.b(String.valueOf(map2.size())));
                map2.clear();
                map2.putAll(map);
            }
        }
    }

    private void a(fu.a aVar, jq jqVar) {
        be.a aVar2 = this.f2025d;
        aVar2.f1612a++;
        aVar2.f1613b.add(jqVar.a());
        HashMap hashMap = new HashMap();
        hashMap.put("fl.drop.reason", aVar.f2078a.j);
        hashMap.put("fl.drop.frame.type", String.valueOf(jqVar.a()));
        be.a();
        be.a("Flurry.SDKReport.DropFrame", hashMap);
    }

    public final be.a a() {
        return this.f2025d;
    }

    public static /* synthetic */ List a(fk fkVar, jq jqVar) {
        if (jqVar.a().equals(jo.ANALYTICS_EVENT) && ((gn) jqVar.f()).f2163e) {
            ArrayList arrayList = new ArrayList();
            String str = ((gn) jqVar.f()).f2159a;
            List<jq> list = fkVar.f2024b.get(str);
            if (((gn) jqVar.f()).f2164f) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(jqVar);
                fkVar.f2024b.put(str, list);
                arrayList.add(jqVar);
                return arrayList;
            } else if (list == null || list.isEmpty()) {
                fkVar.a(fu.f2073e, jqVar);
                return arrayList;
            } else {
                a(list.remove(0), jqVar);
                arrayList.add(jqVar);
                return arrayList;
            }
        } else if (f(jqVar)) {
            return fkVar.e(jqVar);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(jqVar);
            return arrayList2;
        }
    }

    public static /* synthetic */ void a(fk fkVar, List list) {
        boolean z;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jq jqVar = (jq) it.next();
            Iterator<fu> it2 = fkVar.f2023a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                fu.a a2 = it2.next().a(jqVar);
                if (!a2.f2078a.equals(fu.b.DO_NOT_DROP)) {
                    fkVar.a(a2, jqVar);
                    z = true;
                    break;
                }
                jq jqVar2 = a2.f2079b;
                if (jqVar2 != null) {
                    fkVar.d(jqVar2);
                }
            }
            if (!z) {
                cy.a(4, "DropModule", "Adding Frame:" + jqVar.e());
                fkVar.d(jqVar);
            } else {
                cy.a(4, "DropModule", "Dropping Frame: " + jqVar.a() + ": " + jqVar.e());
            }
        }
    }
}
