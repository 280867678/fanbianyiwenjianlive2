package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.FixedSizeInsn */
/* loaded from: classes.dex */
public abstract class FixedSizeInsn extends DalvInsn {
    public FixedSizeInsn(Dop dop, SourcePosition sourcePosition, RegisterSpecList registerSpecList) {
        super(dop, sourcePosition, registerSpecList);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public final void mo34364a(AnnotatedOutput annotatedOutput) {
        m34529h().m34515b().mo34353a(annotatedOutput, this);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public final int mo34363b() {
        return m34529h().m34515b().mo34355a();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public final String mo34376a(boolean z) {
        return m34529h().m34515b().m34486b(this, z);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public final DalvInsn mo34362b(int i) {
        return mo34370a(m34527j().m33938g(i));
    }
}
