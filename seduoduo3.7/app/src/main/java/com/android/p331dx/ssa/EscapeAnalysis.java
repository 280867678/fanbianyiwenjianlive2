package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.Exceptions;
import com.android.p331dx.rop.code.FillArrayDataInsn;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.PlainCstInsn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.ThrowingCstInsn;
import com.android.p331dx.rop.code.ThrowingInsn;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstLiteralBits;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.TypedConstant;
import com.android.p331dx.rop.cst.Zeroes;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.ssa.SsaBasicBlock;
import com.android.p331dx.ssa.SsaInsn;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.android.dx.ssa.EscapeAnalysis */
/* loaded from: classes.dex */
public class EscapeAnalysis {

    /* renamed from: a */
    public final SsaMethod f10958a;

    /* renamed from: b */
    public final int f10959b;

    /* renamed from: c */
    public final ArrayList<EscapeSet> f10960c = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.ssa.EscapeAnalysis$EscapeSet */
    /* loaded from: classes.dex */
    public static class EscapeSet {

        /* renamed from: a */
        public BitSet f10963a;

        /* renamed from: b */
        public EscapeState f10964b;

        /* renamed from: c */
        public ArrayList<EscapeSet> f10965c = new ArrayList<>();

        /* renamed from: d */
        public ArrayList<EscapeSet> f10966d = new ArrayList<>();

        /* renamed from: e */
        public boolean f10967e = false;

        public EscapeSet(int i, int i2, EscapeState escapeState) {
            this.f10963a = new BitSet(i2);
            this.f10963a.set(i);
            this.f10964b = escapeState;
        }
    }

    /* renamed from: com.android.dx.ssa.EscapeAnalysis$EscapeState */
    /* loaded from: classes.dex */
    public enum EscapeState {
        TOP,
        NONE,
        METHOD,
        INTER,
        GLOBAL
    }

    public EscapeAnalysis(SsaMethod ssaMethod) {
        this.f10958a = ssaMethod;
        this.f10959b = ssaMethod.m33483i();
    }

    /* renamed from: b */
    public final SsaInsn m33664b(SsaInsn ssaInsn) {
        return this.f10958a.m33492c().get(ssaInsn.m33526h().m33552q().nextSetBit(0)).m33567d().get(0);
    }

    /* renamed from: c */
    public final void m33661c(SsaInsn ssaInsn) {
        int d = ssaInsn.mo33524j().m33916d();
        RegisterSpec l = ssaInsn.m33522l();
        if (d == 56 && l.m33958k().mo33709d() == 9) {
            m33678a(l, m33660d(ssaInsn));
        } else if (d == 3 && l.m33958k().mo33709d() == 9) {
            EscapeSet escapeSet = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.NONE);
            this.f10960c.add(escapeSet);
            m33678a(l, escapeSet);
        } else if (d == 55 && l.m33958k().mo33709d() == 9) {
            EscapeSet escapeSet2 = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.NONE);
            this.f10960c.add(escapeSet2);
            m33678a(l, escapeSet2);
        }
    }

    /* renamed from: d */
    public final EscapeSet m33660d(SsaInsn ssaInsn) {
        EscapeSet escapeSet;
        RegisterSpec l = ssaInsn.m33522l();
        SsaInsn a = m33673a(ssaInsn);
        int d = a.mo33524j().m33916d();
        if (d != 5) {
            if (!(d == 38 || d == 45)) {
                if (d != 46) {
                    switch (d) {
                        case 40:
                            break;
                        case 41:
                        case 42:
                            if (!a.mo33521m().get(0).m33958k().mo33706g()) {
                                escapeSet = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.GLOBAL);
                                break;
                            } else {
                                escapeSet = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.NONE);
                                escapeSet.f10967e = true;
                                break;
                            }
                        case 43:
                            break;
                        default:
                            return null;
                    }
                } else {
                    escapeSet = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.GLOBAL);
                }
                this.f10960c.add(escapeSet);
                return escapeSet;
            }
            RegisterSpec registerSpec = a.mo33521m().get(0);
            int a2 = m33679a(registerSpec);
            if (a2 != this.f10960c.size()) {
                EscapeSet escapeSet2 = this.f10960c.get(a2);
                escapeSet2.f10963a.set(l.m33959j());
                return escapeSet2;
            }
            if (registerSpec.getType() == Type.f10907k) {
                escapeSet = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.NONE);
            } else {
                escapeSet = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.GLOBAL);
            }
            this.f10960c.add(escapeSet);
            return escapeSet;
        }
        escapeSet = new EscapeSet(l.m33959j(), this.f10959b, EscapeState.NONE);
        this.f10960c.add(escapeSet);
        return escapeSet;
    }

    /* renamed from: a */
    public final int m33679a(RegisterSpec registerSpec) {
        int i = 0;
        while (i < this.f10960c.size() && !this.f10960c.get(i).f10963a.get(registerSpec.m33959j())) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public final void m33665b(EscapeSet escapeSet, EscapeSet escapeSet2) {
        Iterator<EscapeSet> it = escapeSet2.f10966d.iterator();
        while (it.hasNext()) {
            EscapeSet next = it.next();
            next.f10965c.remove(escapeSet2);
            next.f10965c.add(escapeSet);
            escapeSet.f10966d.add(next);
        }
        Iterator<EscapeSet> it2 = escapeSet2.f10965c.iterator();
        while (it2.hasNext()) {
            EscapeSet next2 = it2.next();
            next2.f10966d.remove(escapeSet2);
            next2.f10966d.add(escapeSet);
            escapeSet.f10965c.add(next2);
        }
    }

    /* renamed from: a */
    public final SsaInsn m33673a(SsaInsn ssaInsn) {
        ArrayList<SsaInsn> d = this.f10958a.m33492c().get(ssaInsn.m33526h().m33560i().nextSetBit(0)).m33567d();
        return d.get(d.size() - 1);
    }

    /* renamed from: a */
    public final void m33676a(EscapeSet escapeSet, EscapeSet escapeSet2) {
        if (!escapeSet2.f10966d.contains(escapeSet)) {
            escapeSet2.f10966d.add(escapeSet);
        }
        if (!escapeSet.f10965c.contains(escapeSet2)) {
            escapeSet.f10965c.add(escapeSet2);
        }
    }

    /* renamed from: b */
    public final void m33666b() {
        this.f10958a.m33508a(new SsaBasicBlock.Visitor() { // from class: com.android.dx.ssa.EscapeAnalysis.2
            @Override // com.android.p331dx.ssa.SsaBasicBlock.Visitor
            /* renamed from: a */
            public void mo33378a(SsaBasicBlock ssaBasicBlock, SsaBasicBlock ssaBasicBlock2) {
                ssaBasicBlock.m33579a(new SsaInsn.Visitor() { // from class: com.android.dx.ssa.EscapeAnalysis.2.1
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
                        EscapeAnalysis.this.m33661c(normalSsaInsn);
                    }
                });
            }
        });
        Iterator<EscapeSet> it = this.f10960c.iterator();
        while (it.hasNext()) {
            EscapeSet next = it.next();
            if (next.f10964b != EscapeState.NONE) {
                Iterator<EscapeSet> it2 = next.f10965c.iterator();
                while (it2.hasNext()) {
                    EscapeSet next2 = it2.next();
                    if (next.f10964b.compareTo(next2.f10964b) > 0) {
                        next2.f10964b = next.f10964b;
                    }
                }
            }
        }
        m33662c();
    }

    /* renamed from: a */
    public static void m33667a(SsaMethod ssaMethod) {
        new EscapeAnalysis(ssaMethod).m33666b();
    }

    /* renamed from: a */
    public final void m33678a(RegisterSpec registerSpec, EscapeSet escapeSet) {
        ArrayList<RegisterSpec> arrayList = new ArrayList<>();
        arrayList.add(registerSpec);
        while (!arrayList.isEmpty()) {
            RegisterSpec remove = arrayList.remove(arrayList.size() - 1);
            for (SsaInsn ssaInsn : this.f10958a.m33489d(remove.m33959j())) {
                if (ssaInsn.mo33524j() == null) {
                    m33670a(ssaInsn, escapeSet, arrayList);
                } else {
                    m33677a(remove, ssaInsn, escapeSet, arrayList);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m33662c() {
        Iterator<EscapeSet> it = this.f10960c.iterator();
        while (it.hasNext()) {
            EscapeSet next = it.next();
            if (next.f10967e && next.f10964b == EscapeState.NONE) {
                int nextSetBit = next.f10963a.nextSetBit(0);
                SsaInsn c = this.f10958a.m33491c(nextSetBit);
                SsaInsn a = m33673a(c);
                int p = ((CstLiteralBits) a.mo33521m().get(0).m33958k()).mo33800p();
                ArrayList<RegisterSpec> arrayList = new ArrayList<>(p);
                HashSet<SsaInsn> hashSet = new HashSet<>();
                m33669a(c, a, p, arrayList);
                hashSet.add(a);
                hashSet.add(c);
                for (SsaInsn ssaInsn : this.f10958a.m33489d(nextSetBit)) {
                    m33668a(ssaInsn, a, arrayList, hashSet);
                    hashSet.add(ssaInsn);
                }
                this.f10958a.m33500a(hashSet);
                this.f10958a.m33478n();
                SsaConverter.m33542a(this.f10958a, this.f10959b);
                m33680a();
            }
        }
    }

    /* renamed from: b */
    public final void m33663b(SsaInsn ssaInsn, RegisterSpecList registerSpecList, RegisterSpec registerSpec, int i, Constant constant) {
        Insn insn;
        Insn k = ssaInsn.mo33523k();
        Rop a = Rops.m33907a(i, registerSpec, registerSpecList, constant);
        if (constant == null) {
            insn = new ThrowingInsn(a, k.m34019k(), registerSpecList, StdTypeList.f10859c);
        } else {
            insn = new ThrowingCstInsn(a, k.m34019k(), registerSpecList, StdTypeList.f10859c, constant);
        }
        NormalSsaInsn normalSsaInsn = new NormalSsaInsn(insn, ssaInsn.m33526h());
        ArrayList<SsaInsn> d = ssaInsn.m33526h().m33567d();
        d.add(d.lastIndexOf(ssaInsn), normalSsaInsn);
        this.f10958a.m33505a(normalSsaInsn);
    }

    /* renamed from: a */
    public final void m33670a(SsaInsn ssaInsn, EscapeSet escapeSet, ArrayList<RegisterSpec> arrayList) {
        int a = m33679a(ssaInsn.m33522l());
        if (a != this.f10960c.size()) {
            EscapeSet escapeSet2 = this.f10960c.get(a);
            if (escapeSet2 != escapeSet) {
                escapeSet.f10967e = false;
                escapeSet.f10963a.or(escapeSet2.f10963a);
                if (escapeSet.f10964b.compareTo(escapeSet2.f10964b) < 0) {
                    escapeSet.f10964b = escapeSet2.f10964b;
                }
                m33665b(escapeSet, escapeSet2);
                this.f10960c.remove(a);
                return;
            }
            return;
        }
        escapeSet.f10963a.set(ssaInsn.m33522l().m33959j());
        arrayList.add(ssaInsn.m33522l());
    }

    /* renamed from: a */
    public final void m33677a(RegisterSpec registerSpec, SsaInsn ssaInsn, EscapeSet escapeSet, ArrayList<RegisterSpec> arrayList) {
        int d = ssaInsn.mo33524j().m33916d();
        if (d != 2) {
            if (!(d == 33 || d == 35)) {
                if (d == 43 || d == 7 || d == 8) {
                    if (escapeSet.f10964b.compareTo(EscapeState.METHOD) < 0) {
                        escapeSet.f10964b = EscapeState.METHOD;
                        return;
                    }
                    return;
                } else if (d != 38) {
                    if (d != 39) {
                        switch (d) {
                            case 47:
                                break;
                            case 48:
                                escapeSet.f10964b = EscapeState.GLOBAL;
                                return;
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                                break;
                            default:
                                return;
                        }
                    } else if (!ssaInsn.mo33521m().get(2).m33958k().mo33706g()) {
                        escapeSet.f10967e = false;
                    }
                    if (ssaInsn.mo33521m().get(0).m33958k().mo33709d() == 9) {
                        escapeSet.f10967e = false;
                        RegisterSpecList m = ssaInsn.mo33521m();
                        if (m.get(0).m33959j() == registerSpec.m33959j()) {
                            int a = m33679a(m.get(1));
                            if (a != this.f10960c.size()) {
                                EscapeSet escapeSet2 = this.f10960c.get(a);
                                m33676a(escapeSet2, escapeSet);
                                if (escapeSet.f10964b.compareTo(escapeSet2.f10964b) < 0) {
                                    escapeSet.f10964b = escapeSet2.f10964b;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        int a2 = m33679a(m.get(0));
                        if (a2 != this.f10960c.size()) {
                            EscapeSet escapeSet3 = this.f10960c.get(a2);
                            m33676a(escapeSet, escapeSet3);
                            if (escapeSet3.f10964b.compareTo(escapeSet.f10964b) < 0) {
                                escapeSet3.f10964b = escapeSet.f10964b;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!ssaInsn.mo33521m().get(1).m33958k().mo33706g()) {
                    escapeSet.f10967e = false;
                    return;
                } else {
                    return;
                }
            }
            escapeSet.f10964b = EscapeState.INTER;
            return;
        }
        escapeSet.f10963a.set(ssaInsn.m33522l().m33959j());
        arrayList.add(ssaInsn.m33522l());
    }

    /* renamed from: a */
    public final void m33669a(SsaInsn ssaInsn, SsaInsn ssaInsn2, int i, ArrayList<RegisterSpec> arrayList) {
        Type type = ssaInsn.m33522l().getType();
        for (int i2 = 0; i2 < i; i2++) {
            Constant a = Zeroes.m33754a(type.m33721j());
            RegisterSpec a2 = RegisterSpec.m33978a(this.f10958a.m33479m(), (TypedConstant) a);
            arrayList.add(a2);
            m33671a(ssaInsn, RegisterSpecList.f10535c, a2, 5, a);
        }
    }

    /* renamed from: a */
    public final void m33668a(SsaInsn ssaInsn, SsaInsn ssaInsn2, ArrayList<RegisterSpec> arrayList, HashSet<SsaInsn> hashSet) {
        int size = arrayList.size();
        int d = ssaInsn.mo33524j().m33916d();
        if (d == 34) {
            TypeBearer k = ssaInsn2.mo33521m().get(0).m33958k();
            SsaInsn b = m33664b(ssaInsn);
            m33671a(b, RegisterSpecList.f10535c, b.m33522l(), 5, (Constant) k);
            hashSet.add(b);
        } else if (d != 54) {
            if (d == 57) {
                ArrayList<Constant> p = ((FillArrayDataInsn) ssaInsn.mo33523k()).m34026p();
                for (int i = 0; i < size; i++) {
                    RegisterSpec a = RegisterSpec.m33978a(arrayList.get(i).m33959j(), (TypeBearer) p.get(i));
                    m33671a(ssaInsn, RegisterSpecList.f10535c, a, 5, p.get(i));
                    arrayList.set(i, a);
                }
            } else if (d == 38) {
                SsaInsn b2 = m33664b(ssaInsn);
                RegisterSpecList m = ssaInsn.mo33521m();
                int p2 = ((CstLiteralBits) m.get(1).m33958k()).mo33800p();
                if (p2 < size) {
                    RegisterSpec registerSpec = arrayList.get(p2);
                    m33671a(b2, RegisterSpecList.m33946a(registerSpec), registerSpec.m33967c(b2.m33522l().m33959j()), 2, null);
                } else {
                    m33672a(b2, m.get(1), hashSet);
                    hashSet.add(b2.m33526h().m33567d().get(2));
                }
                hashSet.add(b2);
            } else if (d == 39) {
                RegisterSpecList m2 = ssaInsn.mo33521m();
                int p3 = ((CstLiteralBits) m2.get(2).m33958k()).mo33800p();
                if (p3 < size) {
                    RegisterSpec registerSpec2 = m2.get(0);
                    RegisterSpec c = registerSpec2.m33967c(arrayList.get(p3).m33959j());
                    m33671a(ssaInsn, RegisterSpecList.m33946a(registerSpec2), c, 2, null);
                    arrayList.set(p3, c.m33954s());
                    return;
                }
                m33672a(ssaInsn, m2.get(2), hashSet);
            }
        }
    }

    /* renamed from: a */
    public final void m33680a() {
        for (int i = 0; i < this.f10958a.m33483i(); i++) {
            SsaInsn c = this.f10958a.m33491c(i);
            if (!(c == null || c.mo33524j() == null || c.mo33524j().m33916d() != 2)) {
                ArrayList<SsaInsn>[] j = this.f10958a.m33482j();
                final RegisterSpec registerSpec = c.mo33521m().get(0);
                final RegisterSpec l = c.m33522l();
                if (registerSpec.m33959j() >= this.f10959b || l.m33959j() >= this.f10959b) {
                    RegisterMapper registerMapper = new RegisterMapper() { // from class: com.android.dx.ssa.EscapeAnalysis.1
                        @Override // com.android.p331dx.ssa.RegisterMapper
                        /* renamed from: a */
                        public int mo33451a() {
                            return EscapeAnalysis.this.f10958a.m33483i();
                        }

                        @Override // com.android.p331dx.ssa.RegisterMapper
                        /* renamed from: a */
                        public RegisterSpec mo33450a(RegisterSpec registerSpec2) {
                            return registerSpec2.m33959j() == l.m33959j() ? registerSpec : registerSpec2;
                        }
                    };
                    Iterator<SsaInsn> it = j[l.m33959j()].iterator();
                    while (it.hasNext()) {
                        it.next().mo33527b(registerMapper);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m33672a(SsaInsn ssaInsn, RegisterSpec registerSpec, HashSet<SsaInsn> hashSet) {
        CstType cstType = new CstType(Exceptions.f10489b);
        m33663b(ssaInsn, RegisterSpecList.f10535c, null, 40, cstType);
        SsaBasicBlock h = ssaInsn.m33526h();
        SsaBasicBlock d = h.m33565d(h.m33559j());
        SsaInsn ssaInsn2 = d.m33567d().get(0);
        RegisterSpec a = RegisterSpec.m33978a(this.f10958a.m33479m(), cstType);
        m33671a(ssaInsn2, RegisterSpecList.f10535c, a, 56, null);
        SsaBasicBlock d2 = d.m33565d(d.m33559j());
        SsaInsn ssaInsn3 = d2.m33567d().get(0);
        m33663b(ssaInsn3, RegisterSpecList.m33945a(a, registerSpec), null, 52, new CstMethodRef(cstType, new CstNat(new CstString("<init>"), new CstString("(I)V"))));
        hashSet.add(ssaInsn3);
        SsaBasicBlock d3 = d2.m33565d(d2.m33559j());
        SsaInsn ssaInsn4 = d3.m33567d().get(0);
        m33663b(ssaInsn4, RegisterSpecList.m33946a(a), null, 35, null);
        d3.m33586a(d3.m33558k(), this.f10958a.m33486f().m33570c());
        hashSet.add(ssaInsn4);
    }

    /* renamed from: a */
    public final void m33671a(SsaInsn ssaInsn, RegisterSpecList registerSpecList, RegisterSpec registerSpec, int i, Constant constant) {
        Rop rop;
        Insn insn;
        Insn k = ssaInsn.mo33523k();
        if (i == 56) {
            rop = Rops.m33871m(registerSpec.getType());
        } else {
            rop = Rops.m33907a(i, registerSpec, registerSpecList, constant);
        }
        Rop rop2 = rop;
        if (constant == null) {
            insn = new PlainInsn(rop2, k.m34019k(), registerSpec, registerSpecList);
        } else {
            insn = new PlainCstInsn(rop2, k.m34019k(), registerSpec, registerSpecList, constant);
        }
        NormalSsaInsn normalSsaInsn = new NormalSsaInsn(insn, ssaInsn.m33526h());
        ArrayList<SsaInsn> d = ssaInsn.m33526h().m33567d();
        d.add(d.lastIndexOf(ssaInsn), normalSsaInsn);
        this.f10958a.m33505a(normalSsaInsn);
    }
}
