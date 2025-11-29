package com.android.p331dx.dex.code.form;

import com.android.p331dx.dex.code.DalvInsn;
import com.android.p331dx.dex.code.InsnFormat;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.form.SpecialFormat */
/* loaded from: classes.dex */
public final class SpecialFormat extends InsnFormat {

    /* renamed from: a */
    public static final InsnFormat f9962a = new SpecialFormat();

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public String mo34354a(DalvInsn dalvInsn, boolean z) {
        throw new RuntimeException("unsupported");
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: d */
    public String mo34352d(DalvInsn dalvInsn) {
        throw new RuntimeException("unsupported");
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: e */
    public boolean mo34351e(DalvInsn dalvInsn) {
        return true;
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public int mo34355a() {
        throw new RuntimeException("unsupported");
    }

    @Override // com.android.p331dx.dex.code.InsnFormat
    /* renamed from: a */
    public void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn) {
        throw new RuntimeException("unsupported");
    }
}
