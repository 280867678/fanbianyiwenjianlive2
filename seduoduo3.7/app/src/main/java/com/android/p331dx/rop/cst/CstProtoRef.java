package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstProtoRef */
/* loaded from: classes.dex */
public final class CstProtoRef extends TypedConstant {

    /* renamed from: a */
    public final Prototype f10813a;

    public CstProtoRef(Prototype prototype) {
        this.f10813a = prototype;
    }

    /* renamed from: a */
    public static CstProtoRef m33781a(CstString cstString) {
        return new CstProtoRef(Prototype.m33749a(cstString.m33772j()));
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        return this.f10813a.compareTo(((CstProtoRef) constant).m33780i());
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10813a.m33753a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CstProtoRef)) {
            return false;
        }
        return m33780i().equals(((CstProtoRef) obj).m33780i());
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10913q;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "proto";
    }

    public int hashCode() {
        return this.f10813a.hashCode();
    }

    /* renamed from: i */
    public Prototype m33780i() {
        return this.f10813a;
    }

    public final String toString() {
        return mo33763h() + "{" + mo33264c() + '}';
    }
}
