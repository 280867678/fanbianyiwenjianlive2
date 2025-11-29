package com.flurry.sdk;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.hv */
/* loaded from: classes.dex */
public final class C1345hv implements AbstractC1416o<C1036ay> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1036ay ayVar) {
        C1036ay ayVar2 = ayVar;
        String str = ayVar2.f2337a;
        String str2 = ayVar2.f2338b;
        Map map = ayVar2.f2339c;
        if (map == null) {
            map = new HashMap();
        }
        map.put("fl.origin.attribute.version", str2);
        if (map.size() > 10) {
            int size = map.size();
            C1150cy.m19595d("OriginAttributeFrame", "MaxOriginParams exceeded: ".concat(String.valueOf(size)));
            map.clear();
            map.put("fl.parameter.limit.exceeded", String.valueOf(size));
        }
        C1237fb.m19463a().m19462a(new C1377iy(new C1378iz(str, map)));
        C1150cy.m19609a(4, "OriginAttributeObserver", "Origin attribute name: " + ayVar2.f2337a + ". Origin attribute version: " + ayVar2.f2338b + ". Origin attribute params: " + ayVar2.f2339c);
    }
}
