package com.flurry.sdk;

/* renamed from: com.flurry.sdk.hq */
/* loaded from: classes.dex */
public final class C1340hq implements AbstractC1416o<C1013aq> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1013aq aqVar) {
        C1013aq aqVar2 = aqVar;
        String str = aqVar2.f2269a;
        String str2 = aqVar2.f2270b;
        if ((str == null || str.isEmpty()) && (str2 == null || str2.isEmpty())) {
            C1150cy.m19609a(2, "LocaleFrame", "Locale is empty, do not send the frame.");
        } else {
            C1237fb.m19463a().m19462a(new C1312gs(new C1313gt(str, str2)));
        }
        C1150cy.m19609a(4, "LocaleObserver", "Locale language: " + aqVar2.f2269a + ". Locale country: " + aqVar2.f2270b);
    }
}
