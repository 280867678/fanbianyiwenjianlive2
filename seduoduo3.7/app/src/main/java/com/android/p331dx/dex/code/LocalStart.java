package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.ssa.RegisterMapper;

/* renamed from: com.android.dx.dex.code.LocalStart */
/* loaded from: classes.dex */
public final class LocalStart extends ZeroSizeInsn {

    /* renamed from: e */
    public final RegisterSpec f9892e;

    public LocalStart(SourcePosition sourcePosition, RegisterSpec registerSpec) {
        super(sourcePosition);
        if (registerSpec != null) {
            this.f9892e = registerSpec;
            return;
        }
        throw new NullPointerException("local == null");
    }

    /* renamed from: a */
    public static String m34454a(RegisterSpec registerSpec) {
        return registerSpec.m33955r() + ' ' + registerSpec.m33961h().toString() + ": " + registerSpec.m33958k().mo33264c();
    }

    @Override // com.android.p331dx.dex.code.ZeroSizeInsn, com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public DalvInsn mo34362b(int i) {
        return new LocalStart(m34528i(), this.f9892e.m33970b(i));
    }

    /* renamed from: n */
    public RegisterSpec m34452n() {
        return this.f9892e;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new LocalStart(m34528i(), this.f9892e);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        return this.f9892e.toString();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34376a(boolean z) {
        return "local-start " + m34454a(this.f9892e);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34453a(RegisterMapper registerMapper) {
        return new LocalStart(m34528i(), registerMapper.mo33450a(this.f9892e));
    }
}
