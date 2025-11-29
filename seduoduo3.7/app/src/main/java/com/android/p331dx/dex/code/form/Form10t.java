package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.dex.code.TargetInsn;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.form.Form10t */
/* loaded from: classes.dex */
public final class Form10t extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9936a = new Form10t();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        return 1;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        return InsnFormat.m34501a(dalvInsn);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        return InsnFormat.m34487b(dalvInsn);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        if (!(dalvInsn instanceof TargetInsn) || dalvInsn.m34527j().size() != 0) {
            return false;
        }
        TargetInsn targetInsn = (TargetInsn) dalvInsn;
        if (targetInsn.m34366q()) {
            return mo34361a(targetInsn);
        }
        return true;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public boolean mo34361a(TargetInsn targetInsn) {
        int p = targetInsn.m34367p();
        return p != 0 && InsnFormat.m34504a(p);
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        InsnFormat.m34496a(annotatedOutput, InsnFormat.m34500a(dalvInsn, ((TargetInsn) dalvInsn).m34367p() & 255));
    }
}
