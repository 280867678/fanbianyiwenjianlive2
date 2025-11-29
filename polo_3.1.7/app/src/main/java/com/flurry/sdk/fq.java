package com.flurry.sdk;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class fq extends fr {

    /* renamed from: a  reason: collision with root package name */
    public static jo[] f2049a = {jo.SESSION_INFO, jo.APP_INFO, jo.REPORTED_ID, jo.DEVICE_PROPERTIES, jo.NOTIFICATION, jo.REFERRER, jo.LAUNCH_OPTIONS, jo.CONSENT, jo.APP_STATE, jo.NETWORK, jo.LOCALE, jo.TIMEZONE, jo.APP_ORIENTATION, jo.DYNAMIC_SESSION_INFO, jo.LOCATION, jo.USER_ID, jo.BIRTHDATE, jo.GENDER};

    /* renamed from: b  reason: collision with root package name */
    public static jo[] f2050b = {jo.ORIGIN_ATTRIBUTE};

    /* renamed from: d  reason: collision with root package name */
    public EnumMap<jo, jq> f2051d = new EnumMap<>(jo.class);

    /* renamed from: h  reason: collision with root package name */
    public EnumMap<jo, List<jq>> f2052h = new EnumMap<>(jo.class);

    public fq(fm fmVar) {
        super("StickyModule", fmVar);
        for (jo joVar : f2049a) {
            this.f2051d.put((EnumMap<jo, jq>) joVar, (jo) null);
        }
        for (jo joVar2 : f2050b) {
            this.f2052h.put((EnumMap<jo, List<jq>>) joVar2, (jo) null);
        }
    }

    @Override // com.flurry.sdk.fr
    public final void a(final jq jqVar) {
        runAsync(new eb() { // from class: com.flurry.sdk.fq.1
            @Override // com.flurry.sdk.eb
            public final void a() {
                fq.this.d(jqVar);
                fq.a(fq.this, jqVar);
                if (jo.FLUSH_FRAME.equals(jqVar.a())) {
                    for (Map.Entry entry : fq.this.f2051d.entrySet()) {
                        jq jqVar2 = (jq) entry.getValue();
                        if (jqVar2 != null) {
                            fq.this.d(jqVar2);
                        }
                    }
                    for (Map.Entry entry2 : fq.this.f2052h.entrySet()) {
                        List list = (List) entry2.getValue();
                        if (!(list == null || list.size() == 0)) {
                            for (int i2 = 0; i2 < list.size(); i2++) {
                                fq.this.d((jq) list.get(i2));
                            }
                        }
                    }
                }
            }
        });
    }

    public static /* synthetic */ void a(fq fqVar, jq jqVar) {
        jo a2 = jqVar.a();
        List<jq> arrayList = new ArrayList<>();
        if (fqVar.f2051d.containsKey(a2)) {
            fqVar.f2051d.put((EnumMap<jo, jq>) a2, (jo) jqVar);
        }
        if (fqVar.f2052h.containsKey(a2)) {
            if (fqVar.f2052h.get(a2) != null) {
                arrayList = fqVar.f2052h.get(a2);
            }
            arrayList.add(jqVar);
            fqVar.f2052h.put((EnumMap<jo, List<jq>>) a2, (jo) arrayList);
        }
    }
}
