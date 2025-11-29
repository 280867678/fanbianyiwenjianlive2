package com.flurry.sdk;

import com.flurry.sdk.fu;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class fv implements fu {
    public static final Set<String> j = new HashSet();

    @Override // com.flurry.sdk.fu
    public final fu.a a(jq jqVar) {
        if (!jqVar.a().equals(jo.ORIGIN_ATTRIBUTE)) {
            return fu.f2069a;
        }
        String str = ((iz) jqVar.f()).f2248a;
        if (j.size() < 10 || j.contains(str)) {
            j.add(str);
            return fu.f2069a;
        }
        cy.e("OriginAttributeDropRule", "MaxOrigins exceeded: " + j.size());
        return fu.f2076h;
    }

    @Override // com.flurry.sdk.fu
    public final void a() {
    }
}
