package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.CstString;

/* renamed from: com.android.dx.cf.attrib.AttSourceDebugExtension */
/* loaded from: classes.dex */
public final class AttSourceDebugExtension extends BaseAttribute {

    /* renamed from: b */
    public final CstString f9287b;

    public AttSourceDebugExtension(CstString cstString) {
        super("SourceDebugExtension");
        if (cstString != null) {
            this.f9287b = cstString;
            return;
        }
        throw new NullPointerException("smapString == null");
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return this.f9287b.m33770p() + 6;
    }

    /* renamed from: b */
    public CstString m35029b() {
        return this.f9287b;
    }
}
