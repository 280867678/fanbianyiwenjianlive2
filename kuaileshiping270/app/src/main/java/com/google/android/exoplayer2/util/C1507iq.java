package com.google.android.exoplayer2.util;

import android.os.Build;
import android.provider.Settings;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.iq */
/* loaded from: classes3.dex */
public final class C1507iq extends AbstractC2083yp {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1507iq(C1295cq cqVar) {
        super(cqVar);
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO00o() {
        if (!this.OooO00o.OooOo0O()) {
            OooO0OO();
        } else if (Build.VERSION.SDK_INT < 23 || this.OooO00o.OooO0o() < 23) {
            this.OooO00o.OooOO0o.add("android.permission.SYSTEM_ALERT_WINDOW");
            this.OooO00o.OooO0oo.remove("android.permission.SYSTEM_ALERT_WINDOW");
            OooO0OO();
        } else if (Settings.canDrawOverlays(this.OooO00o.OooO0OO())) {
            OooO0OO();
        } else {
            C1295cq cqVar = this.OooO00o;
            if (cqVar.OooOOo == null && cqVar.OooOOoo == null) {
                OooO0OO();
                return;
            }
            List<String> OooO0oo = C1546jt.OooO0oo("android.permission.SYSTEM_ALERT_WINDOW");
            C1295cq cqVar2 = this.OooO00o;
            AbstractC1506ip ipVar = cqVar2.OooOOoo;
            if (ipVar != null) {
                C1907tw.OooO0OO(ipVar);
                ipVar.OooO00o(OooO0Oo(), OooO0oo, true);
                return;
            }
            AbstractC1471hp hpVar = cqVar2.OooOOo;
            C1907tw.OooO0OO(hpVar);
            hpVar.OooO00o(OooO0Oo(), OooO0oo);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO0O0(List<String> list) {
        C1907tw.OooO0o0(list, "permissions");
        this.OooO00o.OooOOOO(this);
    }
}
