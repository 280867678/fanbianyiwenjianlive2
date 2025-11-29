package com.flurry.sdk;

/* loaded from: classes.dex */
public final class hw implements o<ba> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(ba baVar) {
        ba baVar2 = baVar;
        if (baVar2 == null) {
            cy.a(2, "ReportingFrame", "Reporting data is null, do not send the frame.");
            return;
        }
        fb.a().a(new gy(new gz(baVar2)));
    }
}
