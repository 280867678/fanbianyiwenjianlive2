package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.Type;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.android.dx.rop.cst.CstInvokeDynamic */
/* loaded from: classes.dex */
public final class CstInvokeDynamic extends Constant {

    /* renamed from: a */
    public final int f10794a;

    /* renamed from: b */
    public final CstNat f10795b;

    /* renamed from: c */
    public final Prototype f10796c;

    /* renamed from: d */
    public CstType f10797d;

    /* renamed from: e */
    public CstCallSite f10798e;

    /* renamed from: f */
    public final List<CstCallSiteRef> f10799f = new ArrayList();

    public CstInvokeDynamic(int i, CstNat cstNat) {
        this.f10794a = i;
        this.f10795b = cstNat;
        this.f10796c = Prototype.m33749a(cstNat.m33786i().mo33264c());
    }

    /* renamed from: a */
    public static CstInvokeDynamic m33814a(int i, CstNat cstNat) {
        return new CstInvokeDynamic(i, cstNat);
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        CstInvokeDynamic cstInvokeDynamic = (CstInvokeDynamic) constant;
        int compare = Integer.compare(this.f10794a, cstInvokeDynamic.m33810j());
        if (compare != 0) {
            return compare;
        }
        int a = this.f10795b.compareTo(cstInvokeDynamic.m33807q());
        if (a != 0) {
            return a;
        }
        int a2 = this.f10797d.compareTo((Constant) cstInvokeDynamic.m33808p());
        return a2 != 0 ? a2 : this.f10798e.compareTo(cstInvokeDynamic.m33809k());
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        CstType cstType = this.f10797d;
        String c = cstType != null ? cstType.mo33264c() : "Unknown";
        return "InvokeDynamic(" + c + ":" + this.f10794a + ", " + this.f10795b.mo33264c() + ")";
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "InvokeDynamic";
    }

    /* renamed from: i */
    public CstCallSiteRef m33811i() {
        CstCallSiteRef cstCallSiteRef = new CstCallSiteRef(this, this.f10799f.size());
        this.f10799f.add(cstCallSiteRef);
        return cstCallSiteRef;
    }

    /* renamed from: j */
    public int m33810j() {
        return this.f10794a;
    }

    /* renamed from: k */
    public CstCallSite m33809k() {
        return this.f10798e;
    }

    /* renamed from: p */
    public CstType m33808p() {
        return this.f10797d;
    }

    /* renamed from: q */
    public CstNat m33807q() {
        return this.f10795b;
    }

    /* renamed from: r */
    public Prototype m33806r() {
        return this.f10796c;
    }

    /* renamed from: s */
    public List<CstCallSiteRef> m33805s() {
        return this.f10799f;
    }

    /* renamed from: t */
    public Type m33804t() {
        return this.f10796c.m33742e();
    }

    public String toString() {
        return mo33264c();
    }

    /* renamed from: a */
    public void m33812a(CstType cstType) {
        if (this.f10797d != null) {
            throw new IllegalArgumentException("already added declaring class");
        } else if (cstType != null) {
            this.f10797d = cstType;
        } else {
            throw new NullPointerException("declaringClass == null");
        }
    }

    /* renamed from: a */
    public void m33813a(CstCallSite cstCallSite) {
        if (this.f10798e != null) {
            throw new IllegalArgumentException("already added call site");
        } else if (cstCallSite != null) {
            this.f10798e = cstCallSite;
        } else {
            throw new NullPointerException("callSite == null");
        }
    }
}
