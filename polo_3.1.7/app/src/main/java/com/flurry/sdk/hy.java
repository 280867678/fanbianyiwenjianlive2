package com.flurry.sdk;

/* loaded from: classes.dex */
public final class hy implements o<bf> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(bf bfVar) {
        bf bfVar2 = bfVar;
        cy.a(3, "SessionPropertyObserver", "Log session property frame");
        if (bfVar2 == null) {
            cy.a(2, "SessionPropertiesFrame", "Session property data is null, do not send the frame.");
            return;
        }
        fb.a().a(new he(new hf(he.a(bfVar2))));
    }
}
