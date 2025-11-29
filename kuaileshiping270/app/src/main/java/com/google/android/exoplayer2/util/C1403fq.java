package com.google.android.exoplayer2.util;

import android.os.Build;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.fq */
/* loaded from: classes3.dex */
public final class C1403fq extends AbstractC2083yp {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403fq(C1295cq cqVar) {
        super(cqVar);
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO00o() {
        if (!this.OooO00o.OooOo00() || Build.VERSION.SDK_INT < 26 || this.OooO00o.OooO0o() < 26) {
            OooO0OO();
        } else if (this.OooO00o.OooO0OO().getPackageManager().canRequestPackageInstalls()) {
            OooO0OO();
        } else {
            C1295cq cqVar = this.OooO00o;
            if (cqVar.OooOOo == null && cqVar.OooOOoo == null) {
                OooO0OO();
                return;
            }
            List<String> OooO0oo = C1546jt.OooO0oo("android.permission.REQUEST_INSTALL_PACKAGES");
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
        this.OooO00o.OooOO0o(this);
    }
}
