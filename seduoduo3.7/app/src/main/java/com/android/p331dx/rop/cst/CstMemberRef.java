package com.android.p331dx.rop.cst;

/* renamed from: com.android.dx.rop.cst.CstMemberRef */
/* loaded from: classes.dex */
public abstract class CstMemberRef extends TypedConstant {

    /* renamed from: a */
    public final CstType f10805a;

    /* renamed from: b */
    public final CstNat f10806b;

    public CstMemberRef(CstType cstType, CstNat cstNat) {
        if (cstType == null) {
            throw new NullPointerException("definingClass == null");
        } else if (cstNat != null) {
            this.f10805a = cstType;
            this.f10806b = cstNat;
        } else {
            throw new NullPointerException("nat == null");
        }
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public final boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        CstMemberRef cstMemberRef = (CstMemberRef) constant;
        int a = this.f10805a.compareTo((Constant) cstMemberRef.f10805a);
        return a != 0 ? a : this.f10806b.m33784k().compareTo(cstMemberRef.f10806b.m33784k());
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public final String mo33264c() {
        return this.f10805a.mo33264c() + '.' + this.f10806b.mo33264c();
    }

    public final boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CstMemberRef cstMemberRef = (CstMemberRef) obj;
        return this.f10805a.equals(cstMemberRef.f10805a) && this.f10806b.equals(cstMemberRef.f10806b);
    }

    public final int hashCode() {
        return (this.f10805a.hashCode() * 31) ^ this.f10806b.hashCode();
    }

    /* renamed from: i */
    public final CstType m33796i() {
        return this.f10805a;
    }

    /* renamed from: j */
    public final CstNat m33795j() {
        return this.f10806b;
    }

    public final String toString() {
        return mo33763h() + '{' + mo33264c() + '}';
    }
}
