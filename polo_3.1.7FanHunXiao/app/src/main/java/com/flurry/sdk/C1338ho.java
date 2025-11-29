package com.flurry.sdk;

import android.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.flurry.sdk.ho */
/* loaded from: classes.dex */
public final class C1338ho implements AbstractC1416o<C1003ak> {
    @Override // com.flurry.sdk.AbstractC1416o
    /* renamed from: a */
    public final /* synthetic */ void mo19294a(C1003ak akVar) {
        C1003ak akVar2 = akVar;
        boolean z = akVar2.f2232b;
        Map<EnumC1004al, String> a = akVar2.m19867a();
        if (a == null || a.size() == 0) {
            C1150cy.m19609a(2, "ReportedIDFrame", "Reported ids is empty, do not send the frame.");
        } else {
            C1237fb.m19463a().m19462a(new C1384je(new C1385jf(a, z)));
        }
        Map<EnumC1004al, String> a2 = akVar2.m19867a();
        HashMap hashMap = new HashMap();
        for (Map.Entry<EnumC1004al, String> entry : a2.entrySet()) {
            if (entry.getKey().equals(EnumC1004al.AndroidInstallationId)) {
                hashMap.put(entry.getKey().name(), C1200dz.m19506a(Base64.decode(entry.getValue(), 2)).toUpperCase(Locale.getDefault()));
            } else {
                hashMap.put(entry.getKey().name(), entry.getValue());
            }
        }
        C1050be.m19806a();
        C1050be.m19802b("Reported Ids", hashMap);
        C1150cy.m19609a(4, "IdObserver", "IdProvider" + akVar2.m19867a());
    }
}
