package com.flurry.sdk;

import com.flurry.android.Consent;

/* renamed from: com.flurry.sdk.hm */
/* loaded from: classes.dex */
public final class C1336hm implements AbstractC1416o<Consent> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(Consent consent) {
        Consent consent2 = consent;
        if (consent2 == null) {
            C1150cy.m19595d("ConsentFrame", "Consent is null, do not send the frame.");
            return;
        }
        C1237fb.m19463a().m19462a(new C1361ii(new C1362ij(consent2.isGdprScope(), consent2.getConsentStrings())));
    }
}
