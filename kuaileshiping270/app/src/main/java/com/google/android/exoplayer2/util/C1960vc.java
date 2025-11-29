package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1889tc;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.vc */
/* loaded from: classes6.dex */
public final class C1960vc implements AbstractC1889tc {
    public static final Set<String> OooOOO0 = new HashSet();

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    public final AbstractC1889tc.OooO00o OooO00o(AbstractC1499ig igVar) {
        if (!igVar.mo938a().equals(EnumC1430gg.SESSION_PROPERTIES_PARAMS)) {
            return AbstractC1889tc.OooO00o;
        }
        String str = ((C1998wd) igVar.mo961f()).OooO0O0;
        if (OooOOO0.size() < 10 || OooOOO0.contains(str)) {
            OooOOO0.add(str);
            return AbstractC1889tc.OooO00o;
        }
        C1779qa.OooOOOO("SessionPropertiesParamsDropRule", "MaxSessionPropertiesParams exceeded: 10");
        return AbstractC1889tc.OooO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    /* renamed from: a */
    public final void mo945a() {
        OooOOO0.clear();
    }
}
