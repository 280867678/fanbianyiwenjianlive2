package com.flurry.sdk;

import com.flurry.sdk.C1238fc;

/* renamed from: com.flurry.sdk.hx */
/* loaded from: classes.dex */
public final class C1347hx implements AbstractC1416o<C0985ad> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C0985ad adVar) {
        C0985ad adVar2 = adVar;
        if (adVar2 == null) {
            C1150cy.m19609a(2, "SessionInfoFrame", "Session info data is null, do not send the frame.");
        } else {
            C1066bl.m19789a();
            int i = C1238fc.EnumC1239a.AGENT_REPORT_TYPE_MAIN_DEVICE.f2816d;
            C1005am amVar = adVar2.f2195d;
            if (amVar != null && amVar.f2242a) {
                i = C1238fc.EnumC1239a.AGENT_REPORT_TYPE_INSTANT_APP.f2816d;
            }
            C1237fb.m19463a().m19462a(new C1388ji(new C1389jj(adVar2.f2192a, i, adVar2.f2193b, adVar2.f2194c)));
        }
        C1150cy.m19609a(4, "SessionInfoObserver", "SessionInfoData".concat(String.valueOf(adVar2)));
    }
}
