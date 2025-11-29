package com.android.p331dx.p332cf.iface;

import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;

/* renamed from: com.android.dx.cf.iface.Member */
/* loaded from: classes.dex */
public interface Member extends HasAttribute {
    /* renamed from: a */
    int mo34645a();

    /* renamed from: b */
    CstType mo34644b();

    /* renamed from: c */
    CstNat mo34643c();

    /* renamed from: d */
    CstString mo34642d();

    AttributeList getAttributes();

    CstString getName();
}
