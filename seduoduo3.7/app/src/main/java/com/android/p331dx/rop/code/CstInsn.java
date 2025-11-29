package com.android.p331dx.rop.code;

import com.android.p331dx.rop.cst.Constant;

/* renamed from: com.android.dx.rop.code.CstInsn */
/* loaded from: classes.dex */
public abstract class CstInsn extends Insn {

    /* renamed from: e */
    public final Constant f10484e;

    public CstInsn(Rop rop, SourcePosition sourcePosition, RegisterSpec registerSpec, RegisterSpecList registerSpecList, Constant constant) {
        super(rop, sourcePosition, registerSpec, registerSpecList);
        if (constant != null) {
            this.f10484e = constant;
            return;
        }
        throw new NullPointerException("cst == null");
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public boolean mo33854a(Insn insn) {
        return super.mo33854a(insn) && this.f10484e.equals(((CstInsn) insn).m34029o());
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: h */
    public String mo33847h() {
        return this.f10484e.mo33264c();
    }

    /* renamed from: o */
    public Constant m34029o() {
        return this.f10484e;
    }
}
