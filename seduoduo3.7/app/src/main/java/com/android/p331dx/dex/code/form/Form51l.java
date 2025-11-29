package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.CstInsn;
import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.CstLiteral64;
import com.android.p331dx.rop.cst.CstLiteralBits;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form51l */
/* loaded from: classes.dex */
public final class Form51l extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9961a = new Form51l();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 5;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        return InsnFormat.m34497a((CstLiteralBits) ((CstInsn) dalvInsn).m34553n(), 64);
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
        return ((CstInsn) dalvInsn).m34553n() instanceof CstLiteral64;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        InsnFormat.m34494a(annotatedOutput, InsnFormat.m34500a(dalvInsn, j.get(0).m33959j()), ((CstLiteral64) ((CstInsn) dalvInsn).m34553n()).mo33799q());
    }
}
