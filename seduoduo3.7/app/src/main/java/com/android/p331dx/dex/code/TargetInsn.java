package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;

/* renamed from: com.android.dx.dex.code.TargetInsn */
/* loaded from: classes.dex */
public final class TargetInsn extends FixedSizeInsn {

    /* renamed from: e */
    public CodeAddress f9935e;

    public TargetInsn(Dop dop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, CodeAddress codeAddress) {
        super(dop, sourcePosition, registerSpecList);
        if (codeAddress != null) {
            this.f9935e = codeAddress;
            return;
        }
        throw new NullPointerException("target == null");
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34365a(Dop dop) {
        return new TargetInsn(dop, m34528i(), m34527j(), this.f9935e);
    }

    /* renamed from: n */
    public CodeAddress m34369n() {
        return this.f9935e;
    }

    /* renamed from: o */
    public int m34368o() {
        return this.f9935e.m34532e();
    }

    /* renamed from: p */
    public int m34367p() {
        return this.f9935e.m34532e() - m34532e();
    }

    /* renamed from: q */
    public boolean m34366q() {
        return m34526k() && this.f9935e.m34526k();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new TargetInsn(m34529h(), m34528i(), registerSpecList, this.f9935e);
    }

    /* renamed from: a */
    public TargetInsn m34371a(CodeAddress codeAddress) {
        return new TargetInsn(m34529h().m34511f(), m34528i(), m34527j(), codeAddress);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        CodeAddress codeAddress = this.f9935e;
        return codeAddress == null ? "????" : codeAddress.m34524m();
    }
}
