package com.android.p331dx.rop.cst;

import com.android.p331dx.p332cf.code.BootstrapMethodArgumentsList;
import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.rop.type.Prototype;

/* renamed from: com.android.dx.rop.cst.CstCallSite */
/* loaded from: classes.dex */
public final class CstCallSite extends CstArray {
    public CstCallSite(CstArray.List list) {
        super(list);
    }

    /* renamed from: a */
    public static CstCallSite m33827a(CstMethodHandle cstMethodHandle, CstNat cstNat, BootstrapMethodArgumentsList bootstrapMethodArgumentsList) {
        if (cstMethodHandle == null) {
            throw new NullPointerException("bootstrapMethodHandle == null");
        } else if (cstNat != null) {
            CstArray.List list = new CstArray.List(bootstrapMethodArgumentsList.size() + 3);
            list.m33840a(0, (Constant) cstMethodHandle);
            list.m33840a(1, (Constant) cstNat.m33784k());
            list.m33840a(2, (Constant) new CstProtoRef(Prototype.m33749a(cstNat.m33786i().m33772j())));
            if (bootstrapMethodArgumentsList != null) {
                for (int i = 0; i < bootstrapMethodArgumentsList.size(); i++) {
                    list.m33840a(i + 3, bootstrapMethodArgumentsList.get(i));
                }
            }
            list.mo33273j();
            return new CstCallSite(list);
        } else {
            throw new NullPointerException("nat == null");
        }
    }

    @Override // com.android.p331dx.rop.cst.CstArray, com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.CstArray, com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        return m33841i().compareTo(((CstCallSite) constant).m33841i());
    }

    @Override // com.android.p331dx.rop.cst.CstArray, com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m33841i().m33321a("{", ", ", "}");
    }

    @Override // com.android.p331dx.rop.cst.CstArray
    public boolean equals(Object obj) {
        if (obj instanceof CstCallSite) {
            return m33841i().equals(((CstCallSite) obj).m33841i());
        }
        return false;
    }

    @Override // com.android.p331dx.rop.cst.CstArray, com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "call site";
    }

    @Override // com.android.p331dx.rop.cst.CstArray
    public int hashCode() {
        return m33841i().hashCode();
    }

    @Override // com.android.p331dx.rop.cst.CstArray
    public String toString() {
        return m33841i().m33319b("call site{", ", ", "}");
    }
}
