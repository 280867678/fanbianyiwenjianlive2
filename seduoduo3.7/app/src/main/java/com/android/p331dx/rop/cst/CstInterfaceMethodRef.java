package com.android.p331dx.rop.cst;

/* renamed from: com.android.dx.rop.cst.CstInterfaceMethodRef */
/* loaded from: classes.dex */
public final class CstInterfaceMethodRef extends CstBaseMethodRef {

    /* renamed from: e */
    public CstMethodRef f10793e = null;

    public CstInterfaceMethodRef(CstType cstType, CstNat cstNat) {
        super(cstType, cstNat);
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "ifaceMethod";
    }

    /* renamed from: s */
    public CstMethodRef m33815s() {
        if (this.f10793e == null) {
            this.f10793e = new CstMethodRef(m33796i(), m33795j());
        }
        return this.f10793e;
    }
}
