package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.dex.code.SimpleInsn;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.form.Form10x */
/* loaded from: classes.dex */
public final class Form10x extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9937a = new Form10x();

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
        InsnFormat.m34496a(annotatedOutput, InsnFormat.m34500a(dalvInsn, 0));
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        return "";
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        return (dalvInsn instanceof SimpleInsn) && dalvInsn.m34527j().size() == 0;
    }
}
