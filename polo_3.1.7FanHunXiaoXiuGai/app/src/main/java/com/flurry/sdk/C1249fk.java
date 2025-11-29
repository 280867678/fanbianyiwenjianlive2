package com.flurry.sdk;

import android.support.annotation.NonNull;
import com.flurry.sdk.AbstractC1272fu;
import com.flurry.sdk.AbstractC1278fy;
import com.flurry.sdk.C1050be;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.flurry.sdk.fk */
/* loaded from: classes.dex */
public final class C1249fk extends AbstractC1264fr {

    /* renamed from: b */
    public final Map<String, List<AbstractC1397jq>> f2826b = new HashMap();

    /* renamed from: a */
    public List<AbstractC1272fu> f2825a = new ArrayList();

    /* renamed from: d */
    public C1050be.C1051a f2827d = new C1050be.C1051a();

    public C1249fk(AbstractC1254fm fmVar) {
        super("DropModule", fmVar);
        this.f2825a.add(new C1271ft());
        this.f2825a.add(new C1270fs());
        this.f2825a.add(new C1275fv());
        this.f2825a.add(new C1276fw());
    }

    /* renamed from: b */
    public static /* synthetic */ void m19434b(C1249fk fkVar, AbstractC1397jq jqVar) {
        if (m19432f(jqVar)) {
            C1150cy.m19609a(4, "DropModule", "Resetting drop rules");
            for (AbstractC1272fu fuVar : fkVar.f2825a) {
                fuVar.mo19403a();
            }
            C1150cy.m19609a(4, "DropModule", "Reset start timed event record");
            fkVar.f2826b.clear();
        }
    }

    /* renamed from: e */
    private List<AbstractC1397jq> m19433e(@NonNull AbstractC1397jq jqVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<AbstractC1397jq>> entry : this.f2826b.entrySet()) {
            for (AbstractC1397jq jqVar2 : entry.getValue()) {
                C1306gn gnVar = (C1306gn) jqVar2.mo19321f();
                String str = gnVar.f2978a;
                int i = gnVar.f2979b;
                long currentTimeMillis = System.currentTimeMillis();
                arrayList.add(C1304gm.m19362a(str, i, gnVar.f2980c, gnVar.f2981d, currentTimeMillis, currentTimeMillis - gnVar.f2986i));
                this.f2827d.f2382c++;
            }
        }
        arrayList.add(jqVar);
        return arrayList;
    }

    /* renamed from: f */
    public static boolean m19432f(@NonNull AbstractC1397jq jqVar) {
        return jqVar.mo19325a().equals(EnumC1395jo.FLUSH_FRAME) && ((C1368ip) jqVar.mo19321f()).f3065b.equals(AbstractC1278fy.EnumC1279a.REASON_SESSION_FINALIZE.f2909j);
    }

    @Override // com.flurry.sdk.AbstractC1264fr
    /* renamed from: a */
    public final void mo19415a(final AbstractC1397jq jqVar) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fk.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1249fk.m19437a(C1249fk.this, C1249fk.m19438a(C1249fk.this, jqVar));
                C1249fk.m19434b(C1249fk.this, jqVar);
            }
        });
    }

    /* renamed from: a */
    public static void m19435a(@NonNull AbstractC1397jq jqVar, @NonNull AbstractC1397jq jqVar2) {
        C1306gn gnVar = (C1306gn) jqVar.mo19321f();
        C1306gn gnVar2 = (C1306gn) jqVar2.mo19321f();
        gnVar2.f2979b = gnVar.f2979b;
        gnVar2.f2984g = gnVar2.f2986i - gnVar.f2986i;
        Map<String, String> map = gnVar.f2980c;
        Map<String, String> map2 = gnVar2.f2980c;
        if (!(map == null || map2 == null)) {
            Map<String, String> map3 = gnVar.f2981d;
            Map<String, String> map4 = gnVar2.f2981d;
            if (map3.get(C1200dz.m19505b("fl.parameter.limit.exceeded")) != null) {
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
                map4.put(C1200dz.m19505b("fl.parameter.limit.exceeded.on.endevent"), C1200dz.m19505b(String.valueOf(map2.size())));
                map2.clear();
                map2.putAll(map);
            }
        }
    }

    /* renamed from: a */
    private void m19436a(AbstractC1272fu.C1273a aVar, AbstractC1397jq jqVar) {
        C1050be.C1051a aVar2 = this.f2827d;
        aVar2.f2380a++;
        aVar2.f2381b.add(jqVar.mo19325a());
        HashMap hashMap = new HashMap();
        hashMap.put("fl.drop.reason", aVar.f2884a.f2896j);
        hashMap.put("fl.drop.frame.type", String.valueOf(jqVar.mo19325a()));
        C1050be.m19806a();
        C1050be.m19804a("Flurry.SDKReport.DropFrame", hashMap);
    }

    /* renamed from: a */
    public final C1050be.C1051a m19439a() {
        return this.f2827d;
    }

    /* renamed from: a */
    public static /* synthetic */ List m19438a(C1249fk fkVar, AbstractC1397jq jqVar) {
        if (jqVar.mo19325a().equals(EnumC1395jo.ANALYTICS_EVENT) && ((C1306gn) jqVar.mo19321f()).f2982e) {
            ArrayList arrayList = new ArrayList();
            String str = ((C1306gn) jqVar.mo19321f()).f2978a;
            List<AbstractC1397jq> list = fkVar.f2826b.get(str);
            if (((C1306gn) jqVar.mo19321f()).f2983f) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(jqVar);
                fkVar.f2826b.put(str, list);
                arrayList.add(jqVar);
                return arrayList;
            } else if (list == null || list.isEmpty()) {
                fkVar.m19436a(AbstractC1272fu.f2879e, jqVar);
                return arrayList;
            } else {
                m19435a(list.remove(0), jqVar);
                arrayList.add(jqVar);
                return arrayList;
            }
        } else if (m19432f(jqVar)) {
            return fkVar.m19433e(jqVar);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(jqVar);
            return arrayList2;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m19437a(C1249fk fkVar, List list) {
        boolean z;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1397jq jqVar = (AbstractC1397jq) it.next();
            Iterator<AbstractC1272fu> it2 = fkVar.f2825a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC1272fu.C1273a a = it2.next().mo19402a(jqVar);
                if (!a.f2884a.equals(AbstractC1272fu.EnumC1274b.DO_NOT_DROP)) {
                    fkVar.m19436a(a, jqVar);
                    z = true;
                    break;
                }
                AbstractC1397jq jqVar2 = a.f2885b;
                if (jqVar2 != null) {
                    fkVar.m19407d(jqVar2);
                }
            }
            if (!z) {
                C1150cy.m19609a(4, "DropModule", "Adding Frame:" + jqVar.mo19322e());
                fkVar.m19407d(jqVar);
            } else {
                C1150cy.m19609a(4, "DropModule", "Dropping Frame: " + jqVar.mo19325a() + ": " + jqVar.mo19322e());
            }
        }
    }
}
