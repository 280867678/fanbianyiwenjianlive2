package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.ssa.SsaInsn */
/* loaded from: classes.dex */
public abstract class SsaInsn implements ToHuman, Cloneable {

    /* renamed from: a */
    public final SsaBasicBlock f11032a;

    /* renamed from: b */
    public RegisterSpec f11033b;

    /* renamed from: com.android.dx.ssa.SsaInsn$Visitor */
    /* loaded from: classes.dex */
    public interface Visitor {
        /* renamed from: a */
        void mo33413a(NormalSsaInsn normalSsaInsn);

        /* renamed from: a */
        void mo33412a(PhiInsn phiInsn);

        /* renamed from: b */
        void mo33410b(NormalSsaInsn normalSsaInsn);
    }

    public SsaInsn(RegisterSpec registerSpec, SsaBasicBlock ssaBasicBlock) {
        if (ssaBasicBlock != null) {
            this.f11032a = ssaBasicBlock;
            this.f11033b = registerSpec;
            return;
        }
        throw new NullPointerException("block == null");
    }

    /* renamed from: a */
    public static SsaInsn m33533a(Insn insn, SsaBasicBlock ssaBasicBlock) {
        return new NormalSsaInsn(insn, ssaBasicBlock);
    }

    /* renamed from: a */
    public abstract void mo33529a(Visitor visitor);

    /* renamed from: a */
    public abstract boolean mo33535a();

    /* renamed from: b */
    public abstract void mo33527b(RegisterMapper registerMapper);

    /* renamed from: b */
    public boolean m33528b(int i) {
        RegisterSpec registerSpec = this.f11033b;
        return registerSpec != null && registerSpec.m33959j() == i;
    }

    /* renamed from: h */
    public SsaBasicBlock m33526h() {
        return this.f11032a;
    }

    /* renamed from: i */
    public RegisterSpec mo33525i() {
        RegisterSpec registerSpec = this.f11033b;
        if (registerSpec == null || registerSpec.m33961h() == null) {
            return null;
        }
        return this.f11033b;
    }

    /* renamed from: j */
    public abstract Rop mo33524j();

    /* renamed from: k */
    public abstract Insn mo33523k();

    /* renamed from: l */
    public RegisterSpec m33522l() {
        return this.f11033b;
    }

    /* renamed from: m */
    public abstract RegisterSpecList mo33521m();

    /* renamed from: n */
    public abstract boolean mo33520n();

    /* renamed from: o */
    public boolean mo33519o() {
        return false;
    }

    /* renamed from: p */
    public boolean mo33518p() {
        return false;
    }

    /* renamed from: q */
    public abstract boolean mo33517q();

    /* renamed from: r */
    public abstract Insn mo33516r();

    /* renamed from: a */
    public void m33531a(RegisterSpec registerSpec) {
        if (registerSpec != null) {
            this.f11033b = registerSpec;
            return;
        }
        throw new NullPointerException("result == null");
    }

    public SsaInsn clone() {
        try {
            return (SsaInsn) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("unexpected", e);
        }
    }

    /* renamed from: a */
    public void m33534a(int i) {
        RegisterSpec registerSpec = this.f11033b;
        if (registerSpec != null) {
            this.f11033b = registerSpec.m33967c(i);
        }
    }

    /* renamed from: a */
    public final void m33532a(LocalItem localItem) {
        if (localItem == this.f11033b.m33961h()) {
            return;
        }
        if (localItem == null || !localItem.equals(this.f11033b.m33961h())) {
            this.f11033b = RegisterSpec.m33962f(this.f11033b.m33959j(), this.f11033b.getType(), localItem);
        }
    }

    /* renamed from: a */
    public final void m33530a(RegisterMapper registerMapper) {
        RegisterSpec registerSpec = this.f11033b;
        this.f11033b = registerMapper.mo33450a(registerSpec);
        this.f11032a.m33562g().m33504a(this, registerSpec);
        mo33527b(registerMapper);
    }
}
