package com.flurry.sdk;

import android.os.Bundle;
import com.flurry.sdk.ao;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hp implements o<ao> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(ao aoVar) {
        Bundle bundle;
        ao aoVar2 = aoVar;
        if (ao.a.APP_ORIENTATION_CHANGE.equals(aoVar2.f1494a) && (bundle = aoVar2.f1495b) != null && bundle.containsKey("orientation_name")) {
            int i2 = bundle.getInt("orientation_name");
            ic.a(i2);
            cy.a(5, "LifecycleObserver", aoVar2.f1494a.name() + " orientation: " + i2);
        }
        if (ao.a.CREATED.equals(aoVar2.f1494a)) {
            a2(aoVar2);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public static void a2(ao aoVar) {
        Bundle bundle;
        Bundle bundle2 = aoVar.f1495b;
        if (!(bundle2 == null || (bundle = bundle2.getBundle("launch_options")) == null)) {
            cy.a(3, "LifecycleObserver", "Launch Options Bundle is present " + bundle.toString());
            for (String str : bundle.keySet()) {
                if (str != null) {
                    Object obj = bundle.get(str);
                    String obj2 = obj != null ? obj.toString() : "null";
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(obj2);
                    if (str == null || str.isEmpty()) {
                        cy.a(2, "LaunchOptionsFrame", "Launch option key is empty, do not send the frame.");
                    } else if (arrayList.size() == 0) {
                        cy.a(2, "LaunchOptionsFrame", "Launch option values is empty, do not send the frame.");
                    } else {
                        fb.a().a(new is(new it(str, arrayList)));
                    }
                    cy.a(3, "LifecycleObserver", "Launch options Key: " + str + ". Its value: " + obj2);
                }
            }
        }
    }
}
