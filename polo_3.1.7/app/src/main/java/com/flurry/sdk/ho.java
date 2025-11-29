package com.flurry.sdk;

import android.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class ho implements o<ak> {
    @Override // com.flurry.sdk.o
    public final /* synthetic */ void a(ak akVar) {
        ak akVar2 = akVar;
        boolean z = akVar2.f1473b;
        Map<al, String> a2 = akVar2.a();
        if (a2 == null || a2.size() == 0) {
            cy.a(2, "ReportedIDFrame", "Reported ids is empty, do not send the frame.");
        } else {
            fb.a().a(new je(new jf(a2, z)));
        }
        Map<al, String> a3 = akVar2.a();
        HashMap hashMap = new HashMap();
        for (Map.Entry<al, String> entry : a3.entrySet()) {
            if (entry.getKey().equals(al.AndroidInstallationId)) {
                hashMap.put(entry.getKey().name(), dz.a(Base64.decode(entry.getValue(), 2)).toUpperCase(Locale.getDefault()));
            } else {
                hashMap.put(entry.getKey().name(), entry.getValue());
            }
        }
        be.a();
        be.b("Reported Ids", hashMap);
        cy.a(4, "IdObserver", "IdProvider" + akVar2.a());
    }
}
