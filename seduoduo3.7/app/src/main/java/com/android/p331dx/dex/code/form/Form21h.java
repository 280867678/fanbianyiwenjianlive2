package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.CstInsn;
import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstLiteralBits;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form21h */
/* loaded from: classes.dex */
public final class Form21h extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9943a = new Form21h();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 2;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        return InsnFormat.m34497a((CstLiteralBits) ((CstInsn) dalvInsn).m34553n(), dalvInsn.m34527j().get(0).m33980a() == 1 ? 32 : 64);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: c */
    public BitSet mo34356c(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        BitSet bitSet = new BitSet(1);
        bitSet.set(0, InsnFormat.m34482d(j.get(0).m33959j()));
        return bitSet;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        return j.get(0).m33955r() + ", " + InsnFormat.m34498a((CstLiteralBits) ((CstInsn) dalvInsn).m34553n());
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        if (!(dalvInsn instanceof CstInsn) || j.size() != 1 || !InsnFormat.m34482d(j.get(0).m33959j())) {
            return false;
        }
        Constant n = ((CstInsn) dalvInsn).m34553n();
        if (!(n instanceof CstLiteralBits)) {
            return false;
        }
        CstLiteralBits cstLiteralBits = (CstLiteralBits) n;
        return j.get(0).m33980a() == 1 ? (cstLiteralBits.mo33800p() & 65535) == 0 : (cstLiteralBits.mo33799q() & 281474976710655L) == 0;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        int i;
        RegisterSpecList j = dalvInsn.m34527j();
        CstLiteralBits cstLiteralBits = (CstLiteralBits) ((CstInsn) dalvInsn).m34553n();
        if (j.get(0).m33980a() == 1) {
            i = cstLiteralBits.mo33800p() >>> 16;
        } else {
            i = (int) (cstLiteralBits.mo33799q() >>> 48);
        }
        InsnFormat.m34493a(annotatedOutput, InsnFormat.m34500a(dalvInsn, j.get(0).m33959j()), (short) i);
    }
}
