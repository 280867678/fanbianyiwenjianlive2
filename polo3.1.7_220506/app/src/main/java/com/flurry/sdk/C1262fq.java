package com.flurry.sdk;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.flurry.sdk.fq */
/* loaded from: classes.dex */
public final class C1262fq extends AbstractC1264fr {

    /* renamed from: a */
    public static EnumC1395jo[] f2851a = {EnumC1395jo.SESSION_INFO, EnumC1395jo.APP_INFO, EnumC1395jo.REPORTED_ID, EnumC1395jo.DEVICE_PROPERTIES, EnumC1395jo.NOTIFICATION, EnumC1395jo.REFERRER, EnumC1395jo.LAUNCH_OPTIONS, EnumC1395jo.CONSENT, EnumC1395jo.APP_STATE, EnumC1395jo.NETWORK, EnumC1395jo.LOCALE, EnumC1395jo.TIMEZONE, EnumC1395jo.APP_ORIENTATION, EnumC1395jo.DYNAMIC_SESSION_INFO, EnumC1395jo.LOCATION, EnumC1395jo.USER_ID, EnumC1395jo.BIRTHDATE, EnumC1395jo.GENDER};

    /* renamed from: b */
    public static EnumC1395jo[] f2852b = {EnumC1395jo.ORIGIN_ATTRIBUTE};

    /* renamed from: d */
    public EnumMap<EnumC1395jo, AbstractC1397jq> f2853d = new EnumMap<>(EnumC1395jo.class);

    /* renamed from: h */
    public EnumMap<EnumC1395jo, List<AbstractC1397jq>> f2854h = new EnumMap<>(EnumC1395jo.class);

    public C1262fq(AbstractC1254fm fmVar) {
        super("StickyModule", fmVar);
        for (EnumC1395jo joVar : f2851a) {
            this.f2853d.put((EnumMap<EnumC1395jo, AbstractC1397jq>) joVar, (EnumC1395jo) null);
        }
        for (EnumC1395jo joVar2 : f2852b) {
            this.f2854h.put((EnumMap<EnumC1395jo, List<AbstractC1397jq>>) joVar2, (EnumC1395jo) null);
        }
    }

    @Override // com.flurry.sdk.AbstractC1264fr
    /* renamed from: a */
    public final void mo19415a(final AbstractC1397jq jqVar) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fq.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1262fq.this.m19407d(jqVar);
                C1262fq.m19419a(C1262fq.this, jqVar);
                if (EnumC1395jo.FLUSH_FRAME.equals(jqVar.mo19325a())) {
                    for (Map.Entry entry : C1262fq.this.f2853d.entrySet()) {
                        AbstractC1397jq jqVar2 = (AbstractC1397jq) entry.getValue();
                        if (jqVar2 != null) {
                            C1262fq.this.m19407d(jqVar2);
                        }
                    }
                    for (Map.Entry entry2 : C1262fq.this.f2854h.entrySet()) {
                        List list = (List) entry2.getValue();
                        if (!(list == null || list.size() == 0)) {
                            for (int i = 0; i < list.size(); i++) {
                                C1262fq.this.m19407d((AbstractC1397jq) list.get(i));
                            }
                        }
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m19419a(C1262fq fqVar, AbstractC1397jq jqVar) {
        EnumC1395jo a = jqVar.mo19325a();
        List<AbstractC1397jq> arrayList = new ArrayList<>();
        if (fqVar.f2853d.containsKey(a)) {
            fqVar.f2853d.put((EnumMap<EnumC1395jo, AbstractC1397jq>) a, (EnumC1395jo) jqVar);
        }
        if (fqVar.f2854h.containsKey(a)) {
            if (fqVar.f2854h.get(a) != null) {
                arrayList = fqVar.f2854h.get(a);
            }
            arrayList.add(jqVar);
            fqVar.f2854h.put((EnumMap<EnumC1395jo, List<AbstractC1397jq>>) a, (EnumC1395jo) arrayList);
        }
    }
}
