package com.flurry.sdk;

import com.flurry.sdk.C1298gj;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.flurry.sdk.gi */
/* loaded from: classes.dex */
public final class C1297gi extends AbstractC1394jn {
    public C1297gi(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.VARIANT_IDS;
    }

    /* renamed from: a */
    public static void m19368a(List<C1130cj> list) {
        if (list == null || list.size() == 0) {
            C1150cy.m19595d("VariantIdsFrame", "Variant list is empty, do not send the frame.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (C1130cj cjVar : list) {
            arrayList.add(new C1298gj.C1299a(cjVar.f2579b, cjVar.f2580c));
        }
        C1237fb.m19463a().m19462a(new C1297gi(new C1298gj(arrayList)));
    }
}
