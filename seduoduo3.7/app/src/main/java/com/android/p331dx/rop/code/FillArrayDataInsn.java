package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import java.util.ArrayList;

/* renamed from: com.android.dx.rop.code.FillArrayDataInsn */
/* loaded from: classes.dex */
public final class FillArrayDataInsn extends Insn {

    /* renamed from: e */
    public final ArrayList<Constant> f10504e;

    /* renamed from: f */
    public final Constant f10505f;

    public FillArrayDataInsn(Rop rop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, ArrayList<Constant> arrayList, Constant constant) {
        super(rop, sourcePosition, null, registerSpecList);
        if (rop.m33918b() == 1) {
            this.f10504e = arrayList;
            this.f10505f = constant;
            return;
        }
        throw new IllegalArgumentException("opcode with invalid branchingness: " + rop.m33918b());
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public void mo33852a(Insn.Visitor visitor) {
        visitor.mo34016a(this);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: b */
    public TypeList mo33848b() {
        return StdTypeList.f10859c;
    }

    /* renamed from: o */
    public Constant m34027o() {
        return this.f10505f;
    }

    /* renamed from: p */
    public ArrayList<Constant> m34026p() {
        return this.f10504e;
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33850a(Type type) {
        throw new UnsupportedOperationException("unsupported");
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33851a(RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        return new FillArrayDataInsn(m34020j(), m34019k(), registerSpecList, this.f10504e, this.f10505f);
    }
}
