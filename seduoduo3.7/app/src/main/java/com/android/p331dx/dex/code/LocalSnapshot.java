package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.RegisterSpecSet;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.ssa.RegisterMapper;

/* renamed from: com.android.dx.dex.code.LocalSnapshot */
/* loaded from: classes.dex */
public final class LocalSnapshot extends ZeroSizeInsn {

    /* renamed from: e */
    public final RegisterSpecSet f9891e;

    public LocalSnapshot(SourcePosition sourcePosition, RegisterSpecSet registerSpecSet) {
        super(sourcePosition);
        if (registerSpecSet != null) {
            this.f9891e = registerSpecSet;
            return;
        }
        throw new NullPointerException("locals == null");
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new LocalSnapshot(m34528i(), this.f9891e);
    }

    @Override // com.android.p331dx.dex.code.ZeroSizeInsn, com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public DalvInsn mo34362b(int i) {
        return new LocalSnapshot(m34528i(), this.f9891e.m33924c(i));
    }

    /* renamed from: n */
    public RegisterSpecSet m34455n() {
        return this.f9891e;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        return this.f9891e.toString();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34376a(boolean z) {
        int size = this.f9891e.size();
        int q = this.f9891e.m33921q();
        StringBuilder sb = new StringBuilder((size * 40) + 100);
        sb.append("local-snapshot");
        for (int i = 0; i < q; i++) {
            RegisterSpec registerSpec = this.f9891e.get(i);
            if (registerSpec != null) {
                sb.append("\n  ");
                sb.append(LocalStart.m34454a(registerSpec));
            }
        }
        return sb.toString();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34453a(RegisterMapper registerMapper) {
        return new LocalSnapshot(m34528i(), registerMapper.m33605a(this.f9891e));
    }
}
