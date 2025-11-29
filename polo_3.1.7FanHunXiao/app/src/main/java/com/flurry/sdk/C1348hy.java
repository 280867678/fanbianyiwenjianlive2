package com.flurry.sdk;

/* renamed from: com.flurry.sdk.hy */
/* loaded from: classes.dex */
public final class C1348hy implements AbstractC1416o<C1054bf> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1054bf bfVar) {
        C1054bf bfVar2 = bfVar;
        C1150cy.m19609a(3, "SessionPropertyObserver", "Log session property frame");
        if (bfVar2 == null) {
            C1150cy.m19609a(2, "SessionPropertiesFrame", "Session property data is null, do not send the frame.");
            return;
        }
        C1237fb.m19463a().m19462a(new C1327he(new C1328hf(C1327he.m19353a(bfVar2))));
    }
}
