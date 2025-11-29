package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.rop.type.TypeList;

/* renamed from: com.android.dx.rop.code.PlainInsn */
/* loaded from: classes.dex */
public final class PlainInsn extends Insn {
    public PlainInsn(Rop rop, SourcePosition sourcePosition, RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        super(rop, sourcePosition, registerSpec, registerSpecList);
        int b = rop.m33918b();
        if (b == 5 || b == 6) {
            throw new IllegalArgumentException("opcode with invalid branchingness: " + rop.m33918b());
        } else if (registerSpec != null && rop.m33918b() != 1) {
            throw new IllegalArgumentException("can't mix branchingness with result");
        }
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public void mo33852a(Insn.Visitor visitor) {
        visitor.mo34013a(this);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: b */
    public TypeList mo33848b() {
        return StdTypeList.f10859c;
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: n */
    public Insn mo33983n() {
        RegisterSpecList m = m34017m();
        int size = m.size();
        if (size == 0) {
            return this;
        }
        TypeBearer k = m.get(size - 1).m33958k();
        if (!k.mo33706g()) {
            TypeBearer k2 = m.get(0).m33958k();
            if (size != 2 || !k2.mo33706g()) {
                return this;
            }
            Constant constant = (Constant) k2;
            RegisterSpecList s = m.m33936s();
            return new PlainCstInsn(Rops.m33907a(m34020j().m33916d(), m34018l(), s, constant), m34019k(), m34018l(), s, constant);
        }
        Constant constant2 = (Constant) k;
        RegisterSpecList t = m.m33935t();
        try {
            int d = m34020j().m33916d();
            if (d == 15 && (constant2 instanceof CstInteger)) {
                d = 14;
                constant2 = CstInteger.m33817a(-((CstInteger) constant2).m33816r());
            }
            Constant constant3 = constant2;
            return new PlainCstInsn(Rops.m33907a(d, m34018l(), t, constant3), m34019k(), m34018l(), t, constant3);
        } catch (IllegalArgumentException unused) {
            return this;
        }
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33850a(Type type) {
        throw new UnsupportedOperationException("unsupported");
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33851a(RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        return new PlainInsn(m34020j(), m34019k(), registerSpec, registerSpecList);
    }

    public PlainInsn(Rop rop, SourcePosition sourcePosition, RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        this(rop, sourcePosition, registerSpec, RegisterSpecList.m33946a(registerSpec2));
    }
}
