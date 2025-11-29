package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.CstInsn;
import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form31c */
/* loaded from: classes.dex */
public final class Form31c extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9953a = new Form31c();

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
    /* renamed from: c */
    public BitSet mo34356c(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        int size = j.size();
        BitSet bitSet = new BitSet(size);
        boolean d = InsnFormat.m34482d(j.get(0).m33959j());
        if (size == 1) {
            bitSet.set(0, d);
        } else if (j.get(0).m33959j() == j.get(1).m33959j()) {
            bitSet.set(0, d);
            bitSet.set(1, d);
        }
        return bitSet;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        return j.get(0).m33955r() + ", " + dalvInsn.mo34448d();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        RegisterSpec registerSpec;
        if (!(dalvInsn instanceof CstInsn)) {
            return false;
        }
        RegisterSpecList j = dalvInsn.m34527j();
        int size = j.size();
        if (size == 1) {
            registerSpec = j.get(0);
        } else if (size != 2) {
            return false;
        } else {
            registerSpec = j.get(0);
            if (registerSpec.m33959j() != j.get(1).m33959j()) {
                return false;
            }
        }
        if (!InsnFormat.m34482d(registerSpec.m33959j())) {
            return false;
        }
        Constant n = ((CstInsn) dalvInsn).m34553n();
        return (n instanceof CstType) || (n instanceof CstFieldRef) || (n instanceof CstString);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        InsnFormat.m34495a(annotatedOutput, InsnFormat.m34500a(dalvInsn, j.get(0).m33959j()), ((CstInsn) dalvInsn).m34552o());
    }
}
