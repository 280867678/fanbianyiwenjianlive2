package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.dex.code.MultiCstInsn;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.form.Form4rcc */
/* loaded from: classes.dex */
public final class Form4rcc extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9960a = new Form4rcc();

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
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        return InsnFormat.m34483c(dalvInsn.m34527j()) + ", " + dalvInsn.mo34448d();
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        if (!(dalvInsn instanceof MultiCstInsn)) {
            return false;
        }
        MultiCstInsn multiCstInsn = (MultiCstInsn) dalvInsn;
        int d = multiCstInsn.m34447d(0);
        int d2 = multiCstInsn.m34447d(1);
        if (!InsnFormat.m34480f(d) || !InsnFormat.m34480f(d2) || !(multiCstInsn.m34449c(0) instanceof CstMethodRef) || !(multiCstInsn.m34449c(1) instanceof CstProtoRef)) {
            return false;
        }
        RegisterSpecList j = multiCstInsn.m34527j();
        int size = j.size();
        if (size == 0) {
            return true;
        }
        return InsnFormat.m34482d(j.m33937r()) && InsnFormat.m34480f(size) && InsnFormat.m34480f(j.get(0).m33959j()) && InsnFormat.m34499a(j);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        MultiCstInsn multiCstInsn = (MultiCstInsn) dalvInsn;
        short s = 0;
        short d = (short) multiCstInsn.m34447d(0);
        short d2 = (short) multiCstInsn.m34447d(1);
        RegisterSpecList j = dalvInsn.m34527j();
        if (j.size() > 0) {
            s = (short) j.get(0).m33959j();
        }
        InsnFormat.m34491a(annotatedOutput, InsnFormat.m34500a(dalvInsn, j.m33937r()), d, s, d2);
    }
}
