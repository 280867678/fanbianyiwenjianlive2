package com.flurry.sdk;

import com.flurry.sdk.gj;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class gi extends jn {
    public gi(jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.VARIANT_IDS;
    }

    public static void a(List<cj> list) {
        if (list == null || list.size() == 0) {
            cy.d("VariantIdsFrame", "Variant list is empty, do not send the frame.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (cj cjVar : list) {
            arrayList.add(new gj.a(cjVar.f1800b, cjVar.f1801c));
        }
        fb.a().a(new gi(new gj(arrayList)));
    }
}
