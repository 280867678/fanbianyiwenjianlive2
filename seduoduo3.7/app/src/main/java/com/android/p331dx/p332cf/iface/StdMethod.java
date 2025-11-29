package com.android.p331dx.p332cf.iface;

import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Prototype;

/* renamed from: com.android.dx.cf.iface.StdMethod */
/* loaded from: classes.dex */
public final class StdMethod extends StdMember implements Method {

    /* renamed from: e */
    public final Prototype f9479e;

    public StdMethod(CstType cstType, int i, CstNat cstNat, AttributeList attributeList) {
        super(cstType, i, cstNat, attributeList);
        this.f9479e = Prototype.m33748a(mo34642d().m33772j(), cstType.m33762i(), AccessFlags.m34052h(i), cstNat.m33782q());
    }

    @Override // com.android.p331dx.p332cf.iface.Method
    /* renamed from: e */
    public Prototype mo34641e() {
        return this.f9479e;
    }
}
