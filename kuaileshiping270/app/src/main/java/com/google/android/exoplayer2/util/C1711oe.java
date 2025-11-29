package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1244bc;

/* renamed from: com.google.android.exoplayer2.util.oe */
/* loaded from: classes6.dex */
public final class C1711oe implements AbstractC1893tg<C1848s8> {
    @Override // com.google.android.exoplayer2.util.AbstractC1893tg
    public final /* synthetic */ void OooO00o(C1848s8 s8Var) {
        C1848s8 s8Var2 = s8Var;
        if (s8Var2 == null) {
            C1779qa.OooO0OO(2, "SessionInfoFrame", "Session info data is null, do not send the frame.");
        } else {
            C1242ba.OooO00o();
            int i = C1244bc.OooO00o.AGENT_REPORT_TYPE_MAIN_DEVICE.OooO0Oo;
            C1241b9 b9Var = s8Var2.OooO0Oo;
            if (b9Var != null && b9Var.OooO00o) {
                i = C1244bc.OooO00o.AGENT_REPORT_TYPE_INSTANT_APP.OooO0Oo;
            }
            C1208ac.OooO00o().OooO0O0(new C1248bg(new C1285cg(s8Var2.OooO00o, i, s8Var2.OooO0O0, s8Var2.OooO0OO)));
        }
        C1779qa.OooO0OO(4, "SessionInfoObserver", "SessionInfoData".concat(String.valueOf(s8Var2)));
    }
}
