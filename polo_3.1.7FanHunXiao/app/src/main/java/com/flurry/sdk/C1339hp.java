package com.flurry.sdk;

import android.os.Bundle;
import com.flurry.sdk.C1010ao;
import java.util.ArrayList;

/* renamed from: com.flurry.sdk.hp */
/* loaded from: classes.dex */
public final class C1339hp implements AbstractC1416o<C1010ao> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1010ao aoVar) {
        Bundle bundle;
        C1010ao aoVar2 = aoVar;
        if (C1010ao.EnumC1011a.APP_ORIENTATION_CHANGE.equals(aoVar2.f2253a) && (bundle = aoVar2.f2254b) != null && bundle.containsKey("orientation_name")) {
            int i = bundle.getInt("orientation_name");
            C1355ic.m19345a(i);
            C1150cy.m19609a(5, "LifecycleObserver", aoVar2.f2253a.name() + " orientation: " + i);
        }
        if (C1010ao.EnumC1011a.CREATED.equals(aoVar2.f2253a)) {
            m19351a(aoVar2);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public static void m19351a(C1010ao aoVar) {
        Bundle bundle;
        Bundle bundle2 = aoVar.f2254b;
        if (!(bundle2 == null || (bundle = bundle2.getBundle("launch_options")) == null)) {
            C1150cy.m19609a(3, "LifecycleObserver", "Launch Options Bundle is present " + bundle.toString());
            for (String str : bundle.keySet()) {
                if (str != null) {
                    Object obj = bundle.get(str);
                    String obj2 = obj != null ? obj.toString() : "null";
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(obj2);
                    if (str == null || str.isEmpty()) {
                        C1150cy.m19609a(2, "LaunchOptionsFrame", "Launch option key is empty, do not send the frame.");
                    } else if (arrayList.size() == 0) {
                        C1150cy.m19609a(2, "LaunchOptionsFrame", "Launch option values is empty, do not send the frame.");
                    } else {
                        C1237fb.m19463a().m19462a(new C1371is(new C1372it(str, arrayList)));
                    }
                    C1150cy.m19609a(3, "LifecycleObserver", "Launch options Key: " + str + ". Its value: " + obj2);
                }
            }
        }
    }
}
