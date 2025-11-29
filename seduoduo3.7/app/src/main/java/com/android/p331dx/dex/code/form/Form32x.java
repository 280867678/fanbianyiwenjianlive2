package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.dex.code.SimpleInsn;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form32x */
/* loaded from: classes.dex */
public final class Form32x extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9956a = new Form32x();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 3;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        return "";
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        InsnFormat.m34492a(annotatedOutput, InsnFormat.m34500a(dalvInsn, 0), (short) j.get(0).m33959j(), (short) j.get(1).m33959j());
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: c */
    public BitSet mo34356c(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        BitSet bitSet = new BitSet(2);
        bitSet.set(0, InsnFormat.m34480f(j.get(0).m33959j()));
        bitSet.set(1, InsnFormat.m34480f(j.get(1).m33959j()));
        return bitSet;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        return j.get(0).m33955r() + ", " + j.get(1).m33955r();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        return (dalvInsn instanceof SimpleInsn) && j.size() == 2 && InsnFormat.m34480f(j.get(0).m33959j()) && InsnFormat.m34480f(j.get(1).m33959j());
    }
}
