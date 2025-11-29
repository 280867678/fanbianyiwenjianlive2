package com.google.android.exoplayer2.util;

import android.os.Build;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.dq */
/* loaded from: classes3.dex */
public final class C1331dq extends AbstractC2083yp {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1331dq(C1295cq cqVar) {
        super(cqVar);
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO00o() {
        if (this.OooO00o.OooOOoo()) {
            if (Build.VERSION.SDK_INT < 29) {
                this.OooO00o.OooO0oo.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                this.OooO00o.OooOO0O.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
            if (C1437gp.OooO0O0(this.OooO00o.OooO0OO(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                OooO0OO();
                return;
            }
            boolean OooO0O0 = C1437gp.OooO0O0(this.OooO00o.OooO0OO(), "android.permission.ACCESS_FINE_LOCATION");
            boolean OooO0O02 = C1437gp.OooO0O0(this.OooO00o.OooO0OO(), "android.permission.ACCESS_COARSE_LOCATION");
            if (OooO0O0 || OooO0O02) {
                C1295cq cqVar = this.OooO00o;
                if (cqVar.OooOOo == null && cqVar.OooOOoo == null) {
                    OooO0O0(C1546jt.OooO0o0());
                    return;
                }
                List<String> OooO0oo = C1546jt.OooO0oo("android.permission.ACCESS_BACKGROUND_LOCATION");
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
                return;
            }
        }
        OooO0OO();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO0O0(List<String> list) {
        C1907tw.OooO0o0(list, "permissions");
        this.OooO00o.OooOO0O(this);
    }
}
