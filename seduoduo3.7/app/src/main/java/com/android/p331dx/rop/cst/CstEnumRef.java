package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstEnumRef */
/* loaded from: classes.dex */
public final class CstEnumRef extends CstMemberRef {

    /* renamed from: c */
    public CstFieldRef f10781c = null;

    public CstEnumRef(CstNat cstNat) {
        super(new CstType(cstNat.m33785j()), cstNat);
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return m33796i().m33762i();
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "enum";
    }

    /* renamed from: k */
    public CstFieldRef m33820k() {
        if (this.f10781c == null) {
            this.f10781c = new CstFieldRef(m33796i(), m33795j());
        }
        return this.f10781c;
    }
}
