package com.flurry.sdk;

import com.flurry.sdk.fu;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class fw implements fu {
    public static final Set<String> j = new HashSet();

    @Override // com.flurry.sdk.fu
    public final fu.a a(jq jqVar) {
        if (!jqVar.a().equals(jo.SESSION_PROPERTIES_PARAMS)) {
            return fu.f2069a;
        }
        String str = ((hd) jqVar.f()).f2201a;
        if (j.size() < 10 || j.contains(str)) {
            j.add(str);
            return fu.f2069a;
        }
        cy.e("SessionPropertiesParamsDropRule", "MaxSessionPropertiesParams exceeded: 10");
        return fu.f2077i;
    }

    @Override // com.flurry.sdk.fu
    public final void a() {
        j.clear();
    }
}
