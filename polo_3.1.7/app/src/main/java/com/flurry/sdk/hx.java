package com.flurry.sdk;

import com.flurry.sdk.fc;

/* loaded from: classes.dex */
public final class hx implements o<ad> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(ad adVar) {
        ad adVar2 = adVar;
        if (adVar2 == null) {
            cy.a(2, "SessionInfoFrame", "Session info data is null, do not send the frame.");
        } else {
            bl.a();
            int i2 = fc.a.AGENT_REPORT_TYPE_MAIN_DEVICE.f2014d;
            am amVar = adVar2.f1436d;
            if (amVar != null && amVar.f1483a) {
                i2 = fc.a.AGENT_REPORT_TYPE_INSTANT_APP.f2014d;
            }
            fb.a().a(new ji(new jj(adVar2.f1433a, i2, adVar2.f1434b, adVar2.f1435c)));
        }
        cy.a(4, "SessionInfoObserver", "SessionInfoData".concat(String.valueOf(adVar2)));
    }
}
