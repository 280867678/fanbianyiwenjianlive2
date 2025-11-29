package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.PlainCstInsn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegOps;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.TranslationAdvice;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstLiteralBits;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.ssa.SsaInsn;
import java.util.ArrayList;

/* renamed from: com.android.dx.ssa.LiteralOpUpgrader */
/* loaded from: classes.dex */
public class LiteralOpUpgrader {

    /* renamed from: a */
    public final SsaMethod f10976a;

    public LiteralOpUpgrader(SsaMethod ssaMethod) {
        this.f10976a = ssaMethod;
    }

    /* renamed from: b */
    public static boolean m33647b(RegisterSpec registerSpec) {
        TypeBearer k = registerSpec.m33958k();
        return (k instanceof CstLiteralBits) && ((CstLiteralBits) k).mo33799q() == 0;
    }

    /* renamed from: a */
    public static void m33648a(SsaMethod ssaMethod) {
        new LiteralOpUpgrader(ssaMethod).m33654a();
    }

    /* renamed from: a */
    public final void m33654a() {
        final TranslationAdvice a = Optimizer.m33629a();
        this.f10976a.m33506a(new SsaInsn.Visitor() { // from class: com.android.dx.ssa.LiteralOpUpgrader.1
            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: a */
            public void mo33413a(NormalSsaInsn normalSsaInsn) {
            }

            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: a */
            public void mo33412a(PhiInsn phiInsn) {
            }

            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: b */
            public void mo33410b(NormalSsaInsn normalSsaInsn) {
                Rop j = normalSsaInsn.mo33523k().m34020j();
                RegisterSpecList m = normalSsaInsn.mo33521m();
                if (LiteralOpUpgrader.this.m33650a(normalSsaInsn) || m.size() != 2) {
                    return;
                }
                if (j.m33918b() == 4) {
                    if (LiteralOpUpgrader.m33647b(m.get(0))) {
                        LiteralOpUpgrader.this.m33649a(normalSsaInsn, m.m33936s(), RegOps.m33982a(j.m33916d()), null);
                    } else if (LiteralOpUpgrader.m33647b(m.get(1))) {
                        LiteralOpUpgrader.this.m33649a(normalSsaInsn, m.m33935t(), j.m33916d(), null);
                    }
                } else if (a.mo33845a(j, m.get(0), m.get(1))) {
                    normalSsaInsn.m33630s();
                } else if (j.m33912h() && a.mo33845a(j, m.get(1), m.get(0))) {
                    normalSsaInsn.m33631a(RegisterSpecList.m33945a(m.get(1), m.get(0)));
                    normalSsaInsn.m33630s();
                }
            }
        });
    }

    /* renamed from: a */
    public final boolean m33650a(NormalSsaInsn normalSsaInsn) {
        Rop j = normalSsaInsn.mo33523k().m34020j();
        RegisterSpec l = normalSsaInsn.m33522l();
        if (!(l == null || this.f10976a.m33512a(l) || j.m33916d() == 5)) {
            TypeBearer k = normalSsaInsn.m33522l().m33958k();
            if (k.mo33706g() && k.mo33709d() == 6) {
                m33649a(normalSsaInsn, RegisterSpecList.f10535c, 5, (Constant) k);
                if (j.m33916d() == 56) {
                    ArrayList<SsaInsn> d = this.f10976a.m33492c().get(normalSsaInsn.m33526h().m33560i().nextSetBit(0)).m33567d();
                    m33649a((NormalSsaInsn) d.get(d.size() - 1), RegisterSpecList.f10535c, 6, null);
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m33649a(NormalSsaInsn normalSsaInsn, RegisterSpecList registerSpecList, int i, Constant constant) {
        Insn insn;
        Insn k = normalSsaInsn.mo33523k();
        Rop a = Rops.m33907a(i, normalSsaInsn.m33522l(), registerSpecList, constant);
        if (constant == null) {
            insn = new PlainInsn(a, k.m34019k(), normalSsaInsn.m33522l(), registerSpecList);
        } else {
            insn = new PlainCstInsn(a, k.m34019k(), normalSsaInsn.m33522l(), registerSpecList, constant);
        }
        NormalSsaInsn normalSsaInsn2 = new NormalSsaInsn(insn, normalSsaInsn.m33526h());
        ArrayList<SsaInsn> d = normalSsaInsn.m33526h().m33567d();
        this.f10976a.m33495b(normalSsaInsn);
        d.set(d.lastIndexOf(normalSsaInsn), normalSsaInsn2);
        this.f10976a.m33505a(normalSsaInsn2);
    }
}
