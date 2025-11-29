package com.flurry.sdk;

import com.flurry.sdk.AbstractC1272fu;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.flurry.sdk.fv */
/* loaded from: classes.dex */
public final class C1275fv implements AbstractC1272fu {

    /* renamed from: j */
    public static final Set<String> f2897j = new HashSet();

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final AbstractC1272fu.C1273a mo19402a(AbstractC1397jq jqVar) {
        if (!jqVar.mo19325a().equals(EnumC1395jo.ORIGIN_ATTRIBUTE)) {
            return AbstractC1272fu.f2875a;
        }
        String str = ((C1378iz) jqVar.mo19321f()).f3075a;
        if (f2897j.size() < 10 || f2897j.contains(str)) {
            f2897j.add(str);
            return AbstractC1272fu.f2875a;
        }
        C1150cy.m19594e("OriginAttributeDropRule", "MaxOrigins exceeded: " + f2897j.size());
        return AbstractC1272fu.f2882h;
    }

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final void mo19403a() {
    }
}
