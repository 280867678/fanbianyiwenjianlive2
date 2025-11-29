package com.flurry.sdk;

/* loaded from: classes.dex */
public final class hq implements o<aq> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(aq aqVar) {
        aq aqVar2 = aqVar;
        String str = aqVar2.f1508a;
        String str2 = aqVar2.f1509b;
        if ((str == null || str.isEmpty()) && (str2 == null || str2.isEmpty())) {
            cy.a(2, "LocaleFrame", "Locale is empty, do not send the frame.");
        } else {
            fb.a().a(new gs(new gt(str, str2)));
        }
        cy.a(4, "LocaleObserver", "Locale language: " + aqVar2.f1508a + ". Locale country: " + aqVar2.f1509b);
    }
}
