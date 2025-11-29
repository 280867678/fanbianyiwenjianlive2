package com.flurry.sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.flurry.sdk.cl */
/* loaded from: classes.dex */
public final class C1132cl {
    /* renamed from: a */
    public static void m19647a(C1131ck ckVar) {
        if (ckVar.m19650e() != 0) {
            ArrayList<C1130cj> arrayList = new ArrayList(ckVar.m19656b());
            Collections.sort(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (C1130cj cjVar : arrayList) {
                arrayList2.add(Integer.toString(cjVar.f2579b));
            }
        }
    }

    /* renamed from: a */
    public static void m19648a(int i, long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("exp_code", String.valueOf(i));
        hashMap.put("exp_ms", String.valueOf(j));
        if (str != null) {
            hashMap.put("exp_det", str);
        }
        if (C1150cy.m19599c() <= 2) {
            C1150cy.m19609a(2, "AnalyticsImpl", String.format("YWA event: %1$s {%2$s}", "expsdk_data", hashMap.toString()));
        }
    }
}
