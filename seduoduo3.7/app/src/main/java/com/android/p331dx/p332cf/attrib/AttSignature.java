package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.CstString;

/* renamed from: com.android.dx.cf.attrib.AttSignature */
/* loaded from: classes.dex */
public final class AttSignature extends BaseAttribute {

    /* renamed from: b */
    public final CstString f9286b;

    public AttSignature(CstString cstString) {
        super("Signature");
        if (cstString != null) {
            this.f9286b = cstString;
            return;
        }
        throw new NullPointerException("signature == null");
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return 8;
    }

    /* renamed from: b */
    public CstString m35030b() {
        return this.f9286b;
    }
}
