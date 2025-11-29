package com.google.android.exoplayer2.util;

import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.util.ke */
/* loaded from: classes6.dex */
public final class C1568ke implements AbstractC1893tg<C1598l9> {
    public String OooO00o;

    @Override // com.google.android.exoplayer2.util.AbstractC1893tg
    public final /* synthetic */ void OooO00o(C1598l9 l9Var) {
        C1598l9 l9Var2 = l9Var;
        String str = l9Var2.OooO00o;
        boolean z = l9Var2.OooO0O0;
        if (str != null && !str.equals(this.OooO00o) && z) {
            C1921u9.OooO00o();
            C1921u9.OooO0o("Log Notification Frame", Collections.emptyMap());
            this.OooO00o = str;
            C1208ac.OooO00o().OooO0O0(new C1712of(new C1748pf(str, z)));
        }
    }
}
