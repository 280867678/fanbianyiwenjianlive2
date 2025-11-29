package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstFieldRef */
/* loaded from: classes.dex */
public final class CstFieldRef extends CstMemberRef {
    public CstFieldRef(CstType cstType, CstNat cstNat) {
        super(cstType, cstNat);
    }

    /* renamed from: a */
    public static CstFieldRef m33819a(Type type) {
        return new CstFieldRef(CstType.m33766a(type), CstNat.f10810a);
    }

    @Override // com.android.p331dx.rop.cst.CstMemberRef, com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        int b = super.mo33765b(constant);
        return b != 0 ? b : m33795j().m33786i().compareTo(((CstFieldRef) constant).m33795j().m33786i());
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return m33795j().m33785j();
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "field";
    }
}
