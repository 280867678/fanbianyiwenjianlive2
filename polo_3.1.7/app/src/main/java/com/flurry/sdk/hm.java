package com.flurry.sdk;

import com.flurry.android.Consent;

/* loaded from: classes.dex */
public final class hm implements o<Consent> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(Consent consent) {
        Consent consent2 = consent;
        if (consent2 == null) {
            cy.d("ConsentFrame", "Consent is null, do not send the frame.");
            return;
        }
        fb.a().a(new ii(new ij(consent2.isGdprScope(), consent2.getConsentStrings())));
    }
}
