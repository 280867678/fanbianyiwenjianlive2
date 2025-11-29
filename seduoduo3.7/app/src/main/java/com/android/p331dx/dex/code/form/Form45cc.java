package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.dex.code.MultiCstInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.form.Form45cc */
/* loaded from: classes.dex */
public final class Form45cc extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9959a = new Form45cc();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 4;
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
        RegisterSpecList d = m34358d(dalvInsn.m34527j());
        return InsnFormat.m34485b(d) + ", " + dalvInsn.mo34448d();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        if (!(dalvInsn instanceof MultiCstInsn)) {
            return false;
        }
        MultiCstInsn multiCstInsn = (MultiCstInsn) dalvInsn;
        if (multiCstInsn.m34444n() != 2) {
            return false;
        }
        return InsnFormat.m34480f(multiCstInsn.m34447d(0)) && InsnFormat.m34480f(multiCstInsn.m34447d(1)) && (multiCstInsn.m34449c(0) instanceof CstMethodRef) && (multiCstInsn.m34449c(1) instanceof CstProtoRef) && m34357e(multiCstInsn.m34527j()) >= 0;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        MultiCstInsn multiCstInsn = (MultiCstInsn) dalvInsn;
        int i = 0;
        short d = (short) multiCstInsn.m34447d(0);
        short d2 = (short) multiCstInsn.m34447d(1);
        RegisterSpecList d3 = m34358d(dalvInsn.m34527j());
        int size = d3.size();
        int j = size > 0 ? d3.get(0).m33959j() : 0;
        int j2 = size > 1 ? d3.get(1).m33959j() : 0;
        int j3 = size > 2 ? d3.get(2).m33959j() : 0;
        int j4 = size > 3 ? d3.get(3).m33959j() : 0;
        if (size > 4) {
            i = d3.get(4).m33959j();
        }
        InsnFormat.m34491a(annotatedOutput, InsnFormat.m34500a(dalvInsn, InsnFormat.m34488b(i, size)), d, InsnFormat.m34502a(j, j2, j3, j4), d2);
    }

    /* renamed from: d */
    public static RegisterSpecList m34358d(RegisterSpecList registerSpecList) {
        int e = m34357e(registerSpecList);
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
    public static int m34357e(RegisterSpecList registerSpecList) {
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
