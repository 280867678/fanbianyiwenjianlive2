package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;

/* renamed from: com.android.dx.dex.code.VariableSizeInsn */
/* loaded from: classes.dex */
public abstract class VariableSizeInsn extends DalvInsn {
    public VariableSizeInsn(SourcePosition sourcePosition, RegisterSpecList registerSpecList) {
        super(Dops.f9759b, sourcePosition, registerSpecList);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public final DalvInsn mo34365a(Dop dop) {
        throw new RuntimeException("unsupported");
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public final DalvInsn mo34362b(int i) {
        return mo34370a(m34527j().m33938g(i));
    }
}
