package com.android.p331dx.dex.code;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.FillArrayDataInsn;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.InvokePolymorphicInsn;
import com.android.p331dx.rop.code.LocalVariableInfo;
import com.android.p331dx.rop.code.PlainCstInsn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.code.SwitchInsn;
import com.android.p331dx.rop.code.ThrowingCstInsn;
import com.android.p331dx.rop.code.ThrowingInsn;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.util.Bits;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.code.RopTranslator */
/* loaded from: classes.dex */
public final class RopTranslator {

    /* renamed from: a */
    public final DexOptions f9910a;

    /* renamed from: b */
    public final RopMethod f9911b;

    /* renamed from: c */
    public final int f9912c;

    /* renamed from: d */
    public final LocalVariableInfo f9913d;

    /* renamed from: e */
    public final BlockAddresses f9914e;

    /* renamed from: f */
    public final OutputCollector f9915f;

    /* renamed from: g */
    public final TranslationVisitor f9916g;

    /* renamed from: h */
    public final int f9917h;

    /* renamed from: i */
    public int[] f9918i = null;

    /* renamed from: j */
    public final int f9919j;

    /* renamed from: k */
    public final boolean f9920k;

    public RopTranslator(RopMethod ropMethod, int i, LocalVariableInfo localVariableInfo, int i2, DexOptions dexOptions) {
        this.f9910a = dexOptions;
        this.f9911b = ropMethod;
        this.f9912c = i;
        this.f9913d = localVariableInfo;
        this.f9914e = new BlockAddresses(ropMethod);
        this.f9919j = i2;
        this.f9920k = m34398a(ropMethod, i2);
        BasicBlockList b = ropMethod.m33909b();
        int size = b.size();
        int i3 = size * 3;
        int v = b.m34035v() + i3;
        int q = localVariableInfo != null ? v + size + localVariableInfo.m33984q() : v;
        this.f9917h = b.m34033x() + (this.f9920k ? 0 : this.f9919j);
        this.f9915f = new OutputCollector(dexOptions, q, i3, this.f9917h, i2);
        if (localVariableInfo != null) {
            this.f9916g = new LocalVariableAwareTranslationVisitor(this.f9915f, localVariableInfo);
        } else {
            this.f9916g = new TranslationVisitor(this.f9915f);
        }
    }

    /* renamed from: com.android.dx.dex.code.RopTranslator$LocalVariableAwareTranslationVisitor */
    /* loaded from: classes.dex */
    private class LocalVariableAwareTranslationVisitor extends TranslationVisitor {

        /* renamed from: d */
        public final LocalVariableInfo f9924d;

        public LocalVariableAwareTranslationVisitor(OutputCollector outputCollector, LocalVariableInfo localVariableInfo) {
            super(outputCollector);
            this.f9924d = localVariableInfo;
        }

        @Override // com.android.p331dx.dex.code.RopTranslator.TranslationVisitor, com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34013a(PlainInsn plainInsn) {
            super.mo34013a(plainInsn);
            m34388a((Insn) plainInsn);
        }

        @Override // com.android.p331dx.dex.code.RopTranslator.TranslationVisitor, com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34014a(PlainCstInsn plainCstInsn) {
            super.mo34014a(plainCstInsn);
            m34388a((Insn) plainCstInsn);
        }

        @Override // com.android.p331dx.dex.code.RopTranslator.TranslationVisitor, com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34012a(SwitchInsn switchInsn) {
            super.mo34012a(switchInsn);
            m34388a((Insn) switchInsn);
        }

        @Override // com.android.p331dx.dex.code.RopTranslator.TranslationVisitor, com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34011a(ThrowingCstInsn throwingCstInsn) {
            super.mo34011a(throwingCstInsn);
            m34388a((Insn) throwingCstInsn);
        }

        @Override // com.android.p331dx.dex.code.RopTranslator.TranslationVisitor, com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34010a(ThrowingInsn throwingInsn) {
            super.mo34010a(throwingInsn);
            m34388a((Insn) throwingInsn);
        }

        /* renamed from: a */
        public void m34388a(Insn insn) {
            RegisterSpec a = this.f9924d.m33990a(insn);
            if (a != null) {
                m34386a(new LocalStart(insn.m34019k(), a));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.dex.code.RopTranslator$TranslationVisitor */
    /* loaded from: classes.dex */
    public class TranslationVisitor implements Insn.Visitor {

        /* renamed from: a */
        public final OutputCollector f9925a;

        /* renamed from: b */
        public BasicBlock f9926b;

        /* renamed from: c */
        public CodeAddress f9927c;

        public TranslationVisitor(OutputCollector outputCollector) {
            this.f9925a = outputCollector;
        }

        /* renamed from: a */
        public void m34385a(BasicBlock basicBlock, CodeAddress codeAddress) {
            this.f9926b = basicBlock;
            this.f9927c = codeAddress;
        }

        /* renamed from: b */
        public void m34384b(DalvInsn dalvInsn) {
            this.f9925a.m34438b(dalvInsn);
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34013a(PlainInsn plainInsn) {
            DalvInsn dalvInsn;
            Rop j = plainInsn.m34020j();
            if (j.m33916d() != 54 && j.m33916d() != 56) {
                SourcePosition k = plainInsn.m34019k();
                Dop a = RopToDop.m34404a(plainInsn);
                int b = j.m33918b();
                if (!(b == 1 || b == 2)) {
                    if (b == 3) {
                        return;
                    }
                    if (b == 4) {
                        dalvInsn = new TargetInsn(a, k, RopTranslator.m34394b(plainInsn), RopTranslator.this.f9914e.m34574a(this.f9926b.m34043h().get(1)));
                        m34386a(dalvInsn);
                    } else if (b != 6) {
                        throw new RuntimeException("shouldn't happen");
                    }
                }
                dalvInsn = new SimpleInsn(a, k, RopTranslator.m34394b(plainInsn));
                m34386a(dalvInsn);
            }
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34014a(PlainCstInsn plainCstInsn) {
            SourcePosition k = plainCstInsn.m34019k();
            Dop a = RopToDop.m34404a(plainCstInsn);
            Rop j = plainCstInsn.m34020j();
            int d = j.m33916d();
            if (j.m33918b() != 1) {
                throw new RuntimeException("shouldn't happen");
            } else if (d != 3) {
                m34386a(new CstInsn(a, k, RopTranslator.m34394b(plainCstInsn), plainCstInsn.m34029o()));
            } else if (!RopTranslator.this.f9920k) {
                RegisterSpec l = plainCstInsn.m34018l();
                m34386a(new SimpleInsn(a, k, RegisterSpecList.m33945a(l, RegisterSpec.m33978a((RopTranslator.this.f9917h - RopTranslator.this.f9919j) + ((CstInteger) plainCstInsn.m34029o()).m33816r(), l.getType()))));
            }
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34012a(SwitchInsn switchInsn) {
            SourcePosition k = switchInsn.m34019k();
            IntList o = switchInsn.m33853o();
            IntList h = this.f9926b.m34043h();
            int size = o.size();
            int size2 = h.size();
            int f = this.f9926b.m34045f();
            if (size == size2 - 1 && f == h.get(size)) {
                CodeAddress[] codeAddressArr = new CodeAddress[size];
                for (int i = 0; i < size; i++) {
                    codeAddressArr[i] = RopTranslator.this.f9914e.m34574a(h.get(i));
                }
                CodeAddress codeAddress = new CodeAddress(k);
                CodeAddress codeAddress2 = new CodeAddress(this.f9927c.m34528i(), true);
                SwitchData switchData = new SwitchData(k, codeAddress2, o, codeAddressArr);
                DalvInsn targetInsn = new TargetInsn(switchData.m34373n() ? Dops.f9723T : Dops.f9727U, k, RopTranslator.m34394b(switchInsn), codeAddress);
                m34386a(codeAddress2);
                m34386a(targetInsn);
                m34384b(new OddSpacer(k));
                m34384b(codeAddress);
                m34384b(switchData);
                return;
            }
            throw new RuntimeException("shouldn't happen");
        }

        /* renamed from: a */
        public final RegisterSpec m34387a() {
            int f = this.f9926b.m34045f();
            if (f < 0) {
                return null;
            }
            Insn insn = RopTranslator.this.f9911b.m33909b().m34037h(f).m34047d().get(0);
            if (insn.m34020j().m33916d() != 56) {
                return null;
            }
            return insn.m34018l();
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34015a(InvokePolymorphicInsn invokePolymorphicInsn) {
            SourcePosition k = invokePolymorphicInsn.m34019k();
            Dop a = RopToDop.m34404a(invokePolymorphicInsn);
            Rop j = invokePolymorphicInsn.m34020j();
            if (j.m33918b() != 6) {
                throw new RuntimeException("Expected BRANCH_THROW got " + j.m33918b());
            } else if (j.m33913g()) {
                m34386a(this.f9927c);
                m34386a(new MultiCstInsn(a, k, invokePolymorphicInsn.m34017m(), new Constant[]{invokePolymorphicInsn.m34001q(), invokePolymorphicInsn.m34002p()}));
            } else {
                throw new RuntimeException("Expected call-like operation");
            }
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34011a(ThrowingCstInsn throwingCstInsn) {
            DalvInsn dalvInsn;
            SourcePosition k = throwingCstInsn.m34019k();
            Dop a = RopToDop.m34404a(throwingCstInsn);
            Rop j = throwingCstInsn.m34020j();
            Constant o = throwingCstInsn.m34029o();
            if (j.m33918b() == 6) {
                m34386a(this.f9927c);
                if (j.m33913g()) {
                    m34386a(new CstInsn(a, k, throwingCstInsn.m34017m(), o));
                    return;
                }
                RegisterSpec a2 = m34387a();
                RegisterSpecList b = RopTranslator.m34393b(throwingCstInsn, a2);
                boolean z = false;
                boolean z2 = a.m34510g() || j.m33916d() == 43;
                if (a2 != null) {
                    z = true;
                }
                if (z2 == z) {
                    if (j.m33916d() != 41 || a.m34512e() == 35) {
                        dalvInsn = new CstInsn(a, k, b, o);
                    } else {
                        dalvInsn = new SimpleInsn(a, k, b);
                    }
                    m34386a(dalvInsn);
                    return;
                }
                throw new RuntimeException("Insn with result/move-result-pseudo mismatch " + throwingCstInsn);
            }
            throw new RuntimeException("Expected BRANCH_THROW got " + j.m33918b());
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34010a(ThrowingInsn throwingInsn) {
            SourcePosition k = throwingInsn.m34019k();
            Dop a = RopToDop.m34404a(throwingInsn);
            if (throwingInsn.m34020j().m33918b() == 6) {
                RegisterSpec a2 = m34387a();
                if (a.m34510g() == (a2 != null)) {
                    m34386a(this.f9927c);
                    m34386a(new SimpleInsn(a, k, RopTranslator.m34393b(throwingInsn, a2)));
                    return;
                }
                throw new RuntimeException("Insn with result/move-result-pseudo mismatch" + throwingInsn);
            }
            throw new RuntimeException("shouldn't happen");
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34016a(FillArrayDataInsn fillArrayDataInsn) {
            SourcePosition k = fillArrayDataInsn.m34019k();
            Constant o = fillArrayDataInsn.m34027o();
            ArrayList<Constant> p = fillArrayDataInsn.m34026p();
            if (fillArrayDataInsn.m34020j().m33918b() == 1) {
                CodeAddress codeAddress = new CodeAddress(k);
                DalvInsn arrayData = new ArrayData(k, this.f9927c, p, o);
                DalvInsn targetInsn = new TargetInsn(Dops.f9703O, k, RopTranslator.m34394b(fillArrayDataInsn), codeAddress);
                m34386a(this.f9927c);
                m34386a(targetInsn);
                m34384b(new OddSpacer(k));
                m34384b(codeAddress);
                m34384b(arrayData);
                return;
            }
            throw new RuntimeException("shouldn't happen");
        }

        /* renamed from: a */
        public void m34386a(DalvInsn dalvInsn) {
            this.f9925a.m34440a(dalvInsn);
        }
    }

    /* renamed from: b */
    public final void m34396b() {
        int i;
        BasicBlockList b = this.f9911b.m33909b();
        int size = b.size();
        int s = b.m33280s();
        int[] a = Bits.m33373a(s);
        int[] a2 = Bits.m33373a(s);
        for (int i2 = 0; i2 < size; i2++) {
            Bits.m33362d(a, b.get(i2).mo33287a());
        }
        int[] iArr = new int[size];
        int c = this.f9911b.m33908c();
        int i3 = 0;
        while (c != -1) {
            while (true) {
                IntList a3 = this.f9911b.m33910a(c);
                int size2 = a3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    i = a3.get(i4);
                    if (Bits.m33363c(a2, i)) {
                        break;
                    } else if (Bits.m33363c(a, i) && b.m34037h(i).m34045f() == c) {
                        break;
                    }
                }
                Bits.m33362d(a2, i);
                c = i;
            }
            while (c != -1) {
                Bits.m33370a(a, c);
                Bits.m33370a(a2, c);
                iArr[i3] = c;
                i3++;
                BasicBlock h = b.m34037h(c);
                BasicBlock a4 = b.m34039a(h);
                if (a4 == null) {
                    break;
                }
                int a5 = a4.mo33287a();
                int f = h.m34045f();
                if (Bits.m33363c(a, a5)) {
                    c = a5;
                } else if (f == a5 || f < 0 || !Bits.m33363c(a, f)) {
                    IntList h2 = h.m34043h();
                    int size3 = h2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size3) {
                            c = -1;
                            break;
                        }
                        int i6 = h2.get(i5);
                        if (Bits.m33363c(a, i6)) {
                            c = i6;
                            break;
                        }
                        i5++;
                    }
                } else {
                    c = f;
                }
            }
            c = Bits.m33365b(a, 0);
        }
        if (i3 == size) {
            this.f9918i = iArr;
            return;
        }
        throw new RuntimeException("shouldn't happen");
    }

    /* renamed from: c */
    public final DalvCode m34392c() {
        m34396b();
        m34403a();
        return new DalvCode(this.f9912c, this.f9915f.m34439b(), new StdCatchBuilder(this.f9911b, this.f9918i, this.f9914e));
    }

    /* renamed from: a */
    public static DalvCode m34397a(RopMethod ropMethod, int i, LocalVariableInfo localVariableInfo, int i2, DexOptions dexOptions) {
        return new RopTranslator(ropMethod, i, localVariableInfo, i2, dexOptions).m34392c();
    }

    /* renamed from: a */
    public static boolean m34398a(RopMethod ropMethod, final int i) {
        final boolean[] zArr = {true};
        final int x = ropMethod.m33909b().m34033x();
        ropMethod.m33909b().m34038a(new Insn.BaseVisitor() { // from class: com.android.dx.dex.code.RopTranslator.1
            @Override // com.android.p331dx.rop.code.Insn.BaseVisitor, com.android.p331dx.rop.code.Insn.Visitor
            /* renamed from: a */
            public void mo34014a(PlainCstInsn plainCstInsn) {
                if (plainCstInsn.m34020j().m33916d() == 3) {
                    int r = ((CstInteger) plainCstInsn.m34029o()).m33816r();
                    boolean[] zArr2 = zArr;
                    zArr2[0] = zArr2[0] && (x - i) + r == plainCstInsn.m34018l().m33959j();
                }
            }
        });
        return zArr[0];
    }

    /* renamed from: a */
    public final void m34403a() {
        BasicBlockList b = this.f9911b.m33909b();
        int[] iArr = this.f9918i;
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            m34401a(b.m34037h(iArr[i]), i2 == iArr.length ? -1 : iArr[i2]);
            i = i2;
        }
    }

    /* renamed from: a */
    public final void m34401a(BasicBlock basicBlock, int i) {
        CodeAddress c = this.f9914e.m34570c(basicBlock);
        this.f9915f.m34440a(c);
        LocalVariableInfo localVariableInfo = this.f9913d;
        if (localVariableInfo != null) {
            this.f9915f.m34440a(new LocalSnapshot(c.m34528i(), localVariableInfo.m33991a(basicBlock)));
        }
        this.f9916g.m34385a(basicBlock, this.f9914e.m34571b(basicBlock));
        basicBlock.m34047d().m34008a(this.f9916g);
        this.f9915f.m34440a(this.f9914e.m34573a(basicBlock));
        int f = basicBlock.m34045f();
        Insn e = basicBlock.m34046e();
        if (f >= 0 && f != i) {
            if (e.m34020j().m33918b() == 4 && basicBlock.m34044g() == i) {
                this.f9915f.m34441a(1, this.f9914e.m34574a(f));
                return;
            }
            this.f9915f.m34440a(new TargetInsn(Dops.f9711Q, e.m34019k(), RegisterSpecList.f10535c, this.f9914e.m34574a(f)));
        }
    }

    /* renamed from: b */
    public static RegisterSpecList m34394b(Insn insn) {
        return m34393b(insn, insn.m34018l());
    }

    /* renamed from: b */
    public static RegisterSpecList m34393b(Insn insn, RegisterSpec registerSpec) {
        RegisterSpecList m = insn.m34017m();
        if (insn.m34020j().m33912h() && m.size() == 2 && registerSpec.m33959j() == m.get(1).m33959j()) {
            m = RegisterSpecList.m33945a(m.get(1), m.get(0));
        }
        return registerSpec == null ? m : m.m33940b(registerSpec);
    }
}
