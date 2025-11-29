package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.IntList;

/* renamed from: com.android.dx.rop.code.SwitchInsn */
/* loaded from: classes.dex */
public final class SwitchInsn extends Insn {

    /* renamed from: e */
    public final IntList f10766e;

    public SwitchInsn(Rop rop, SourcePosition sourcePosition, RegisterSpec registerSpec, RegisterSpecList registerSpecList, IntList intList) {
        super(rop, sourcePosition, registerSpec, registerSpecList);
        if (rop.m33918b() != 5) {
            throw new IllegalArgumentException("bogus branchingness");
        } else if (intList != null) {
            this.f10766e = intList;
        } else {
            throw new NullPointerException("cases == null");
        }
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public void mo33852a(Insn.Visitor visitor) {
        visitor.mo34012a(this);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public boolean mo33854a(Insn insn) {
        return false;
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: b */
    public TypeList mo33848b() {
        return StdTypeList.f10859c;
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: h */
    public String mo33847h() {
        return this.f10766e.toString();
    }

    /* renamed from: o */
    public IntList m33853o() {
        return this.f10766e;
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33850a(Type type) {
        throw new UnsupportedOperationException("unsupported");
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33851a(RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        return new SwitchInsn(m34020j(), m34019k(), registerSpec, registerSpecList, this.f10766e);
    }
}
