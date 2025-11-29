package com.flurry.sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class cl {
    public static void a(ck ckVar) {
        if (ckVar.e() != 0) {
            ArrayList<cj> arrayList = new ArrayList(ckVar.b());
            Collections.sort(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (cj cjVar : arrayList) {
                arrayList2.add(Integer.toString(cjVar.f1800b));
            }
        }
    }

    public static void a(int i2, long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("exp_code", String.valueOf(i2));
        hashMap.put("exp_ms", String.valueOf(j));
        if (str != null) {
            hashMap.put("exp_det", str);
        }
        if (cy.c() <= 2) {
            cy.a(2, "AnalyticsImpl", String.format("YWA event: %1$s {%2$s}", "expsdk_data", hashMap.toString()));
        }
    }
}
