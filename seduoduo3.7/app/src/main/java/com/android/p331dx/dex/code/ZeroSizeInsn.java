package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.ZeroSizeInsn */
/* loaded from: classes.dex */
public abstract class ZeroSizeInsn extends DalvInsn {
    public ZeroSizeInsn(SourcePosition sourcePosition) {
        super(Dops.f9759b, sourcePosition, RegisterSpecList.f10535c);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public final DalvInsn mo34365a(Dop dop) {
        throw new RuntimeException("unsupported");
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public final void mo34364a(AnnotatedOutput annotatedOutput) {
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public final int mo34363b() {
        return 0;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public DalvInsn mo34362b(int i) {
        return mo34370a(m34527j().m33938g(i));
    }
}
