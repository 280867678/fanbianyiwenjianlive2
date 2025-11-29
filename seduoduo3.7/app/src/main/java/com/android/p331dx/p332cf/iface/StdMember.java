package com.android.p331dx.p332cf.iface;

import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;

/* renamed from: com.android.dx.cf.iface.StdMember */
/* loaded from: classes.dex */
public abstract class StdMember implements Member {

    /* renamed from: a */
    public final CstType f9475a;

    /* renamed from: b */
    public final int f9476b;

    /* renamed from: c */
    public final CstNat f9477c;

    /* renamed from: d */
    public final AttributeList f9478d;

    public StdMember(CstType cstType, int i, CstNat cstNat, AttributeList attributeList) {
        if (cstType == null) {
            throw new NullPointerException("definingClass == null");
        } else if (cstNat == null) {
            throw new NullPointerException("nat == null");
        } else if (attributeList != null) {
            this.f9475a = cstType;
            this.f9476b = i;
            this.f9477c = cstNat;
            this.f9478d = attributeList;
        } else {
            throw new NullPointerException("attributes == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: a */
    public final int mo34645a() {
        return this.f9476b;
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: b */
    public final CstType mo34644b() {
        return this.f9475a;
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: c */
    public final CstNat mo34643c() {
        return this.f9477c;
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: d */
    public final CstString mo34642d() {
        return this.f9477c.m33786i();
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    public final AttributeList getAttributes() {
        return this.f9478d;
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    public final CstString getName() {
        return this.f9477c.m33784k();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(getClass().getName());
        sb.append('{');
        sb.append(this.f9477c.mo33264c());
        sb.append('}');
        return sb.toString();
    }
}
