package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.pe */
/* loaded from: classes6.dex */
public final class C1747pe implements AbstractC1893tg<C1957v9> {
    @Override // com.google.android.exoplayer2.util.AbstractC1893tg
    public final /* synthetic */ void OooO00o(C1957v9 v9Var) {
        C1957v9 v9Var2 = v9Var;
        C1779qa.OooO0OO(3, "SessionPropertyObserver", "Log session property frame");
        if (v9Var2 == null) {
            C1779qa.OooO0OO(2, "SessionPropertiesFrame", "Session property data is null, do not send the frame.");
            return;
        }
        C1208ac.OooO00o().OooO0O0(new C2034xd(new C2071yd(C2034xd.OooO0o0(v9Var2))));
    }
}
