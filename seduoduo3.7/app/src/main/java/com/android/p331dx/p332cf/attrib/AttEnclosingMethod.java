package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstType;

/* renamed from: com.android.dx.cf.attrib.AttEnclosingMethod */
/* loaded from: classes.dex */
public final class AttEnclosingMethod extends BaseAttribute {

    /* renamed from: b */
    public final CstType f9281b;

    /* renamed from: c */
    public final CstNat f9282c;

    public AttEnclosingMethod(CstType cstType, CstNat cstNat) {
        super("EnclosingMethod");
        if (cstType != null) {
            this.f9281b = cstType;
            this.f9282c = cstNat;
            return;
        }
        throw new NullPointerException("type == null");
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return 10;
    }

    /* renamed from: b */
    public CstType m35035b() {
        return this.f9281b;
    }

    /* renamed from: c */
    public CstNat m35034c() {
        return this.f9282c;
    }
}
