package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;

/* renamed from: com.android.dx.rop.code.ThrowingInsn */
/* loaded from: classes.dex */
public final class ThrowingInsn extends Insn {

    /* renamed from: e */
    public final TypeList f10768e;

    public ThrowingInsn(Rop rop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, TypeList typeList) {
        super(rop, sourcePosition, null, registerSpecList);
        if (rop.m33918b() != 6) {
            throw new IllegalArgumentException("opcode with invalid branchingness: " + rop.m33918b());
        } else if (typeList != null) {
            this.f10768e = typeList;
        } else {
            throw new NullPointerException("catches == null");
        }
    }

    /* renamed from: a */
    public static String m33849a(TypeList typeList) {
        StringBuilder sb = new StringBuilder(100);
        sb.append("catch");
        int size = typeList.size();
        for (int i = 0; i < size; i++) {
            sb.append(" ");
            sb.append(typeList.getType(i).mo33264c());
        }
        return sb.toString();
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: b */
    public TypeList mo33848b() {
        return this.f10768e;
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: h */
    public String mo33847h() {
        return m33849a(this.f10768e);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public void mo33852a(Insn.Visitor visitor) {
        visitor.mo34010a(this);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33850a(Type type) {
        return new ThrowingInsn(m34020j(), m34019k(), m34017m(), this.f10768e.mo33705a(type));
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33851a(RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        return new ThrowingInsn(m34020j(), m34019k(), registerSpecList, this.f10768e);
    }
}
