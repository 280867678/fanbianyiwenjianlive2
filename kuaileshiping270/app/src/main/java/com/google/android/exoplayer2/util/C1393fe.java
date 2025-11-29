package com.google.android.exoplayer2.util;

import android.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.fe */
/* loaded from: classes6.dex */
public final class C1393fe implements AbstractC1893tg<C2103z8> {
    @Override // com.google.android.exoplayer2.util.AbstractC1893tg
    public final /* synthetic */ void OooO00o(C2103z8 z8Var) {
        C2103z8 z8Var2 = z8Var;
        boolean z = z8Var2.OooO0O0;
        Map<EnumC1205a9, String> OooO00o = z8Var2.OooO00o();
        if (OooO00o == null || OooO00o.size() == 0) {
            C1779qa.OooO0OO(2, "ReportedIDFrame", "Reported ids is empty, do not send the frame.");
        } else {
            C1208ac.OooO00o().OooO0O0(new C2036xf(new C2073yf(OooO00o, z)));
        }
        Map<EnumC1205a9, String> OooO00o2 = z8Var2.OooO00o();
        HashMap hashMap = new HashMap();
        for (Map.Entry<EnumC1205a9, String> entry : OooO00o2.entrySet()) {
            if (entry.getKey().equals(EnumC1205a9.AndroidInstallationId)) {
                hashMap.put(entry.getKey().name(), C1780qb.OooO0OO(Base64.decode(entry.getValue(), 2)).toUpperCase(Locale.getDefault()));
            } else {
                hashMap.put(entry.getKey().name(), entry.getValue());
            }
        }
        C1921u9.OooO00o();
        C1921u9.OooO0o("Reported Ids", hashMap);
        C1779qa.OooO0OO(4, "IdObserver", "IdProvider" + z8Var2.OooO00o());
    }
}
