package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.CstString;

/* renamed from: com.android.dx.cf.attrib.AttSourceFile */
/* loaded from: classes.dex */
public final class AttSourceFile extends BaseAttribute {

    /* renamed from: b */
    public final CstString f9288b;

    public AttSourceFile(CstString cstString) {
        super("SourceFile");
        if (cstString != null) {
            this.f9288b = cstString;
            return;
        }
        throw new NullPointerException("sourceFile == null");
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return 8;
    }

    /* renamed from: b */
    public CstString m35028b() {
        return this.f9288b;
    }
}
