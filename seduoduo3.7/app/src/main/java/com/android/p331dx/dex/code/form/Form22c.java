package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.CstInsn;
import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form22c */
/* loaded from: classes.dex */
public final class Form22c extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9947a = new Form22c();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 2;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        return z ? dalvInsn.mo34450c() : "";
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: c */
    public BitSet mo34356c(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        BitSet bitSet = new BitSet(2);
        bitSet.set(0, InsnFormat.m34481e(j.get(0).m33959j()));
        bitSet.set(1, InsnFormat.m34481e(j.get(1).m33959j()));
        return bitSet;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        return j.get(0).m33955r() + ", " + j.get(1).m33955r() + ", " + dalvInsn.mo34448d();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        if (!(dalvInsn instanceof CstInsn) || j.size() != 2 || !InsnFormat.m34481e(j.get(0).m33959j()) || !InsnFormat.m34481e(j.get(1).m33959j())) {
            return false;
        }
        CstInsn cstInsn = (CstInsn) dalvInsn;
        if (!InsnFormat.m34480f(cstInsn.m34552o())) {
            return false;
        }
        Constant n = cstInsn.m34553n();
        return (n instanceof CstType) || (n instanceof CstFieldRef);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        InsnFormat.m34493a(annotatedOutput, InsnFormat.m34500a(dalvInsn, InsnFormat.m34488b(j.get(0).m33959j(), j.get(1).m33959j())), (short) ((CstInsn) dalvInsn).m34552o());
    }
}
