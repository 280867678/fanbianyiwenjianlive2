package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.dex.code.TargetInsn;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form31t */
/* loaded from: classes.dex */
public final class Form31t extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9955a = new Form31t();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 3;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        return InsnFormat.m34501a(dalvInsn);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public boolean mo34361a(TargetInsn targetInsn) {
        return true;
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
        return j.get(0).m33955r() + ", " + InsnFormat.m34487b(dalvInsn);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        return (dalvInsn instanceof TargetInsn) && j.size() == 1 && InsnFormat.m34482d(j.get(0).m33959j());
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        InsnFormat.m34495a(annotatedOutput, InsnFormat.m34500a(dalvInsn, j.get(0).m33959j()), ((TargetInsn) dalvInsn).m34367p());
    }
}
