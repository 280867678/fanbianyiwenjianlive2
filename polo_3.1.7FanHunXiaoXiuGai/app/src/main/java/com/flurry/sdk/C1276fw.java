package com.flurry.sdk;

import com.flurry.sdk.AbstractC1272fu;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.flurry.sdk.fw */
/* loaded from: classes.dex */
public final class C1276fw implements AbstractC1272fu {

    /* renamed from: j */
    public static final Set<String> f2898j = new HashSet();

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final AbstractC1272fu.C1273a mo19402a(AbstractC1397jq jqVar) {
        if (!jqVar.mo19325a().equals(EnumC1395jo.SESSION_PROPERTIES_PARAMS)) {
            return AbstractC1272fu.f2875a;
        }
        String str = ((C1326hd) jqVar.mo19321f()).f3021a;
        if (f2898j.size() < 10 || f2898j.contains(str)) {
            f2898j.add(str);
            return AbstractC1272fu.f2875a;
        }
        C1150cy.m19594e("SessionPropertiesParamsDropRule", "MaxSessionPropertiesParams exceeded: 10");
        return AbstractC1272fu.f2883i;
    }

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final void mo19403a() {
        f2898j.clear();
    }
}
