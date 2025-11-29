package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.dex.code.SimpleInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form12x */
/* loaded from: classes.dex */
public final class Form12x extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9940a = new Form12x();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 1;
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
        int size = j.size();
        InsnFormat.m34496a(annotatedOutput, InsnFormat.m34500a(dalvInsn, InsnFormat.m34488b(j.get(size - 2).m33959j(), j.get(size - 1).m33959j())));
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: c */
    public BitSet mo34356c(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        BitSet bitSet = new BitSet(2);
        int j2 = j.get(0).m33959j();
        int j3 = j.get(1).m33959j();
        int size = j.size();
        if (size == 2) {
            bitSet.set(0, InsnFormat.m34481e(j2));
            bitSet.set(1, InsnFormat.m34481e(j3));
        } else if (size == 3) {
            if (j2 != j3) {
                bitSet.set(0, false);
                bitSet.set(1, false);
            } else {
                boolean e = InsnFormat.m34481e(j3);
                bitSet.set(0, e);
                bitSet.set(1, e);
            }
            bitSet.set(2, InsnFormat.m34481e(j.get(2).m33959j()));
        } else {
            throw new AssertionError();
        }
        return bitSet;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        RegisterSpecList j = dalvInsn.m34527j();
        int size = j.size();
        return j.get(size - 2).m33955r() + ", " + j.get(size - 1).m33955r();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        RegisterSpec registerSpec;
        RegisterSpec registerSpec2;
        if (!(dalvInsn instanceof SimpleInsn)) {
            return false;
        }
        RegisterSpecList j = dalvInsn.m34527j();
        int size = j.size();
        if (size == 2) {
            registerSpec2 = j.get(0);
            registerSpec = j.get(1);
        } else if (size != 3) {
            return false;
        } else {
            registerSpec2 = j.get(1);
            registerSpec = j.get(2);
            if (registerSpec2.m33959j() != j.get(0).m33959j()) {
                return false;
            }
        }
        return InsnFormat.m34481e(registerSpec2.m33959j()) && InsnFormat.m34481e(registerSpec.m33959j());
    }
}
