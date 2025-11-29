package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.CstInsn;
import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.form.Form3rc */
/* loaded from: classes.dex */
public final class Form3rc extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9958a = new Form3rc();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 3;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        return z ? dalvInsn.mo34450c() : "";
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        return InsnFormat.m34483c(dalvInsn.m34527j()) + ", " + dalvInsn.mo34448d();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        if (!(dalvInsn instanceof CstInsn)) {
            return false;
        }
        CstInsn cstInsn = (CstInsn) dalvInsn;
        int o = cstInsn.m34552o();
        Constant n = cstInsn.m34553n();
        if (!InsnFormat.m34480f(o)) {
            return false;
        }
        if (!(n instanceof CstMethodRef) && !(n instanceof CstType) && !(n instanceof CstCallSiteRef)) {
            return false;
        }
        RegisterSpecList j = cstInsn.m34527j();
        j.size();
        return j.size() == 0 || (InsnFormat.m34499a(j) && InsnFormat.m34480f(j.get(0).m33959j()) && InsnFormat.m34482d(j.m33937r()));
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        int o = ((CstInsn) dalvInsn).m34552o();
        int i = 0;
        if (j.size() != 0) {
            i = j.get(0).m33959j();
        }
        InsnFormat.m34492a(annotatedOutput, InsnFormat.m34500a(dalvInsn, j.m33937r()), (short) o, (short) i);
    }
}
