package com.flurry.sdk;

/* renamed from: com.flurry.sdk.hw */
/* loaded from: classes.dex */
public final class C1346hw implements AbstractC1416o<C1039ba> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1039ba baVar) {
        C1039ba baVar2 = baVar;
        if (baVar2 == null) {
            C1150cy.m19609a(2, "ReportingFrame", "Reporting data is null, do not send the frame.");
            return;
        }
        C1237fb.m19463a().m19462a(new C1318gy(new C1319gz(baVar2)));
    }
}
