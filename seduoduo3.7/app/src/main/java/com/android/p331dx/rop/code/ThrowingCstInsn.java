package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;

/* renamed from: com.android.dx.rop.code.ThrowingCstInsn */
/* loaded from: classes.dex */
public final class ThrowingCstInsn extends CstInsn {

    /* renamed from: f */
    public final TypeList f10767f;

    public ThrowingCstInsn(Rop rop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, TypeList typeList, Constant constant) {
        super(rop, sourcePosition, null, registerSpecList, constant);
        if (rop.m33918b() != 6) {
            throw new IllegalArgumentException("opcode with invalid branchingness: " + rop.m33918b());
        } else if (typeList != null) {
            this.f10767f = typeList;
        } else {
            throw new NullPointerException("catches == null");
        }
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public void mo33852a(Insn.Visitor visitor) {
        visitor.mo34011a(this);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: b */
    public TypeList mo33848b() {
        return this.f10767f;
    }

    @Override // com.android.p331dx.rop.code.CstInsn, com.android.p331dx.rop.code.Insn
    /* renamed from: h */
    public String mo33847h() {
        Constant o = m34029o();
        String c = o.mo33264c();
        if (o instanceof CstString) {
            c = ((CstString) o).m33769q();
        }
        return c + " " + ThrowingInsn.m33849a(this.f10767f);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33850a(Type type) {
        return new ThrowingCstInsn(m34020j(), m34019k(), m34017m(), this.f10767f.mo33705a(type), m34029o());
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33851a(RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        return new ThrowingCstInsn(m34020j(), m34019k(), registerSpecList, this.f10767f, m34029o());
    }
}
