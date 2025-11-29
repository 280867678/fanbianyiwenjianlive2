package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.hq */
/* loaded from: classes3.dex */
public final class C1472hq extends AbstractC2083yp {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1472hq(C1295cq cqVar) {
        super(cqVar);
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO00o() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.OooO00o.OooO0oO) {
            if (C1437gp.OooO0O0(this.OooO00o.OooO0OO(), str)) {
                this.OooO00o.OooOO0o.add(str);
            } else {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            OooO0OO();
            return;
        }
        C1295cq cqVar = this.OooO00o;
        if (!cqVar.OooO || (cqVar.OooOOo == null && cqVar.OooOOoo == null)) {
            C1295cq cqVar2 = this.OooO00o;
            cqVar2.OooOOO(cqVar2.OooO0oO, this);
            return;
        }
        C1295cq cqVar3 = this.OooO00o;
        cqVar3.OooO = false;
        cqVar3.OooOOO0.addAll(arrayList);
        C1295cq cqVar4 = this.OooO00o;
        AbstractC1506ip ipVar = cqVar4.OooOOoo;
        if (ipVar != null) {
            C1907tw.OooO0OO(ipVar);
            ipVar.OooO00o(OooO0Oo(), arrayList, true);
            return;
        }
        AbstractC1471hp hpVar = cqVar4.OooOOo;
        C1907tw.OooO0OO(hpVar);
        hpVar.OooO00o(OooO0Oo(), arrayList);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO0O0(List<String> list) {
        C1907tw.OooO0o0(list, "permissions");
        HashSet hashSet = new HashSet(this.OooO00o.OooOO0o);
        hashSet.addAll(list);
        if (!hashSet.isEmpty()) {
            this.OooO00o.OooOOO(hashSet, this);
        } else {
            OooO0OO();
        }
    }
}
