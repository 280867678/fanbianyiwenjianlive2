package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.CstInsn;
import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form35c */
/* loaded from: classes.dex */
public final class Form35c extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9957a = new Form35c();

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
        for (int i = 0; i < size; i++) {
            RegisterSpec registerSpec = j.get(i);
            bitSet.set(i, InsnFormat.m34481e((registerSpec.m33959j() + registerSpec.m33980a()) - 1));
        }
        return bitSet;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        RegisterSpecList d = m34360d(dalvInsn.m34527j());
        return InsnFormat.m34485b(d) + ", " + dalvInsn.mo34448d();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        if (!(dalvInsn instanceof CstInsn)) {
            return false;
        }
        CstInsn cstInsn = (CstInsn) dalvInsn;
        if (!InsnFormat.m34480f(cstInsn.m34552o())) {
            return false;
        }
        Constant n = cstInsn.m34553n();
        return ((n instanceof CstMethodRef) || (n instanceof CstType) || (n instanceof CstCallSiteRef)) && m34359e(cstInsn.m34527j()) >= 0;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        int o = ((CstInsn) dalvInsn).m34552o();
        RegisterSpecList d = m34360d(dalvInsn.m34527j());
        int size = d.size();
        int i = 0;
        int j = size > 0 ? d.get(0).m33959j() : 0;
        int j2 = size > 1 ? d.get(1).m33959j() : 0;
        int j3 = size > 2 ? d.get(2).m33959j() : 0;
        int j4 = size > 3 ? d.get(3).m33959j() : 0;
        if (size > 4) {
            i = d.get(4).m33959j();
        }
        InsnFormat.m34492a(annotatedOutput, InsnFormat.m34500a(dalvInsn, InsnFormat.m34488b(i, size)), (short) o, InsnFormat.m34502a(j, j2, j3, j4));
    }

    /* renamed from: d */
    public static RegisterSpecList m34360d(RegisterSpecList registerSpecList) {
        int e = m34359e(registerSpecList);
        int size = registerSpecList.size();
        if (e == size) {
            return registerSpecList;
        }
        RegisterSpecList registerSpecList2 = new RegisterSpecList(e);
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RegisterSpec registerSpec = registerSpecList.get(i2);
            registerSpecList2.m33948a(i, registerSpec);
            if (registerSpec.m33980a() == 2) {
                registerSpecList2.m33948a(i + 1, RegisterSpec.m33978a(registerSpec.m33959j() + 1, Type.f10906j));
                i += 2;
            } else {
                i++;
            }
        }
        registerSpecList2.mo33273j();
        return registerSpecList2;
    }

    /* renamed from: e */
    public static int m34359e(RegisterSpecList registerSpecList) {
        int size = registerSpecList.size();
        if (size > 5) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RegisterSpec registerSpec = registerSpecList.get(i2);
            i += registerSpec.m33980a();
            if (!InsnFormat.m34481e((registerSpec.m33959j() + registerSpec.m33980a()) - 1)) {
                return -1;
            }
        }
        if (i <= 5) {
            return i;
        }
        return -1;
    }
}
