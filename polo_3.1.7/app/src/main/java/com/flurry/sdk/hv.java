package com.flurry.sdk;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class hv implements o<ay> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(ay ayVar) {
        ay ayVar2 = ayVar;
        String str = ayVar2.f1569a;
        String str2 = ayVar2.f1570b;
        Map map = ayVar2.f1571c;
        if (map == null) {
            map = new HashMap();
        }
        map.put("fl.origin.attribute.version", str2);
        if (map.size() > 10) {
            int size = map.size();
            cy.d("OriginAttributeFrame", "MaxOriginParams exceeded: ".concat(String.valueOf(size)));
            map.clear();
            map.put("fl.parameter.limit.exceeded", String.valueOf(size));
        }
        fb.a().a(new iy(new iz(str, map)));
        cy.a(4, "OriginAttributeObserver", "Origin attribute name: " + ayVar2.f1569a + ". Origin attribute version: " + ayVar2.f1570b + ". Origin attribute params: " + ayVar2.f1571c);
    }
}
