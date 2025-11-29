package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.ssa.SsaInsn;

/* renamed from: com.android.dx.ssa.NormalSsaInsn */
/* loaded from: classes.dex */
public final class NormalSsaInsn extends SsaInsn implements Cloneable {

    /* renamed from: c */
    public Insn f10991c;

    public NormalSsaInsn(Insn insn, SsaBasicBlock ssaBasicBlock) {
        super(insn.m34018l(), ssaBasicBlock);
        this.f10991c = insn;
    }

    /* renamed from: a */
    public final void m33632a(int i, RegisterSpec registerSpec) {
        RegisterSpecList m = this.f10991c.m34017m();
        int size = m.size();
        RegisterSpecList registerSpecList = new RegisterSpecList(size);
        int i2 = 0;
        while (i2 < size) {
            registerSpecList.m33948a(i2, i2 == i ? registerSpec : m.get(i2));
            i2++;
        }
        registerSpecList.mo33273j();
        RegisterSpec registerSpec2 = m.get(i);
        if (registerSpec2.m33959j() != registerSpec.m33959j()) {
            m33526h().m33562g().m33503a(this, registerSpec2, registerSpec);
        }
        this.f10991c = this.f10991c.mo33851a(m33522l(), registerSpecList);
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: b */
    public final void mo33527b(RegisterMapper registerMapper) {
        RegisterSpecList m = this.f10991c.m34017m();
        RegisterSpecList a = registerMapper.m33606a(m);
        if (a != m) {
            this.f10991c = this.f10991c.mo33851a(m33522l(), a);
            m33526h().m33562g().m33502a(this, m);
        }
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return mo33516r().mo33264c();
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: i */
    public RegisterSpec mo33525i() {
        RegisterSpec registerSpec;
        if (this.f10991c.m34020j().m33916d() == 54) {
            registerSpec = this.f10991c.m34017m().get(0);
        } else {
            registerSpec = m33522l();
        }
        if (registerSpec == null || registerSpec.m33961h() == null) {
            return null;
        }
        return registerSpec;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: j */
    public Rop mo33524j() {
        return this.f10991c.m34020j();
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: k */
    public Insn mo33523k() {
        return this.f10991c;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: m */
    public RegisterSpecList mo33521m() {
        return this.f10991c.m34017m();
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: n */
    public boolean mo33520n() {
        Rop j = mo33524j();
        if (j.m33918b() != 1) {
            return true;
        }
        boolean z = Optimizer.m33624b() && mo33525i() != null;
        int d = j.m33916d();
        if (d == 2 || d == 5 || d == 55) {
            return z;
        }
        return true;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: o */
    public boolean mo33519o() {
        return this.f10991c.m34020j().m33916d() == 4;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: p */
    public boolean mo33518p() {
        return this.f10991c.m34020j().m33916d() == 2;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: q */
    public boolean mo33517q() {
        return mo33518p();
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: r */
    public Insn mo33516r() {
        return this.f10991c.mo33851a(m33522l(), this.f10991c.m34017m());
    }

    /* renamed from: s */
    public void m33630s() {
        RegisterSpecList m = this.f10991c.m34017m();
        this.f10991c = this.f10991c.mo33983n();
        m33526h().m33562g().m33502a(this, m);
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    public NormalSsaInsn clone() {
        return (NormalSsaInsn) super.clone();
    }

    /* renamed from: a */
    public final void m33631a(RegisterSpecList registerSpecList) {
        if (this.f10991c.m34017m().size() == registerSpecList.size()) {
            this.f10991c = this.f10991c.mo33851a(m33522l(), registerSpecList);
            return;
        }
        throw new RuntimeException("Sources counts don't match");
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: a */
    public boolean mo33535a() {
        return this.f10991c.m34025a();
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: a */
    public void mo33529a(SsaInsn.Visitor visitor) {
        if (mo33518p()) {
            visitor.mo33413a(this);
        } else {
            visitor.mo33410b(this);
        }
    }
}
