package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstCallSiteRef */
/* loaded from: classes.dex */
public class CstCallSiteRef extends Constant {

    /* renamed from: a */
    public final CstInvokeDynamic f10776a;

    /* renamed from: b */
    public final int f10777b;

    public CstCallSiteRef(CstInvokeDynamic cstInvokeDynamic, int i) {
        if (cstInvokeDynamic != null) {
            this.f10776a = cstInvokeDynamic;
            this.f10777b = i;
            return;
        }
        throw new NullPointerException("invokeDynamic == null");
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        CstCallSiteRef cstCallSiteRef = (CstCallSiteRef) constant;
        int a = this.f10776a.compareTo(cstCallSiteRef.f10776a);
        return a != 0 ? a : Integer.compare(this.f10777b, cstCallSiteRef.f10777b);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m33826i().mo33264c();
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "CallSiteRef";
    }

    /* renamed from: i */
    public CstCallSite m33826i() {
        return this.f10776a.m33809k();
    }

    /* renamed from: j */
    public Prototype m33825j() {
        return this.f10776a.m33806r();
    }

    /* renamed from: k */
    public Type m33824k() {
        return this.f10776a.m33804t();
    }

    public String toString() {
        return m33826i().toString();
    }
}
