package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;

/* renamed from: com.android.dx.dex.code.CodeAddress */
/* loaded from: classes.dex */
public final class CodeAddress extends ZeroSizeInsn {

    /* renamed from: e */
    public final boolean f9626e;

    public CodeAddress(SourcePosition sourcePosition) {
        this(sourcePosition, false);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public final DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new CodeAddress(m34528i());
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        return null;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34376a(boolean z) {
        return "code-address";
    }

    /* renamed from: n */
    public boolean m34556n() {
        return this.f9626e;
    }

    public CodeAddress(SourcePosition sourcePosition, boolean z) {
        super(sourcePosition);
        this.f9626e = z;
    }
}
