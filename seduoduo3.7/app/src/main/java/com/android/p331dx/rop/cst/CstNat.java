package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstNat */
/* loaded from: classes.dex */
public final class CstNat extends Constant {

    /* renamed from: a */
    public static final CstNat f10810a = new CstNat(new CstString("TYPE"), new CstString("Ljava/lang/Class;"));

    /* renamed from: b */
    public final CstString f10811b;

    /* renamed from: c */
    public final CstString f10812c;

    public CstNat(CstString cstString, CstString cstString2) {
        if (cstString == null) {
            throw new NullPointerException("name == null");
        } else if (cstString2 != null) {
            this.f10811b = cstString;
            this.f10812c = cstString2;
        } else {
            throw new NullPointerException("descriptor == null");
        }
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        CstNat cstNat = (CstNat) constant;
        int a = this.f10811b.compareTo(cstNat.f10811b);
        return a != 0 ? a : this.f10812c.compareTo(cstNat.f10812c);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10811b.mo33264c() + ':' + this.f10812c.mo33264c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CstNat)) {
            return false;
        }
        CstNat cstNat = (CstNat) obj;
        return this.f10811b.equals(cstNat.f10811b) && this.f10812c.equals(cstNat.f10812c);
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "nat";
    }

    public int hashCode() {
        return (this.f10811b.hashCode() * 31) ^ this.f10812c.hashCode();
    }

    /* renamed from: i */
    public CstString m33786i() {
        return this.f10812c;
    }

    /* renamed from: j */
    public Type m33785j() {
        return Type.m33727a(this.f10812c.m33772j());
    }

    /* renamed from: k */
    public CstString m33784k() {
        return this.f10811b;
    }

    /* renamed from: p */
    public final boolean m33783p() {
        return this.f10811b.m33772j().equals("<clinit>");
    }

    /* renamed from: q */
    public final boolean m33782q() {
        return this.f10811b.m33772j().equals("<init>");
    }

    public String toString() {
        return "nat{" + mo33264c() + '}';
    }
}
