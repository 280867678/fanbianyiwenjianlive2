package com.android.p331dx.p332cf.code;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.p332cf.code.ByteCatchList;
import com.android.p331dx.p332cf.code.LocalVariableList;
import com.android.p331dx.p332cf.iface.MethodList;
import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.InsnList;
import com.android.p331dx.rop.code.PlainCstInsn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.code.ThrowingCstInsn;
import com.android.p331dx.rop.code.ThrowingInsn;
import com.android.p331dx.rop.code.TranslationAdvice;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.Bits;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.android.dx.cf.code.Ropper */
/* loaded from: classes.dex */
public final class Ropper {

    /* renamed from: a */
    public final ConcreteMethod f9370a;

    /* renamed from: b */
    public final ByteBlockList f9371b;

    /* renamed from: c */
    public final int f9372c;

    /* renamed from: d */
    public final int f9373d;

    /* renamed from: e */
    public final RopperMachine f9374e;

    /* renamed from: f */
    public final Simulator f9375f;

    /* renamed from: g */
    public final Frame[] f9376g;

    /* renamed from: h */
    public final ArrayList<BasicBlock> f9377h;

    /* renamed from: i */
    public final ArrayList<IntList> f9378i;

    /* renamed from: j */
    public final CatchInfo[] f9379j;

    /* renamed from: k */
    public boolean f9380k;

    /* renamed from: l */
    public final Subroutine[] f9381l;

    /* renamed from: m */
    public boolean f9382m;

    /* renamed from: n */
    public final ExceptionSetupLabelAllocator f9383n;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.cf.code.Ropper$ExceptionHandlerSetup */
    /* loaded from: classes.dex */
    public static class ExceptionHandlerSetup {

        /* renamed from: a */
        public Type f9387a;

        /* renamed from: b */
        public int f9388b;

        public ExceptionHandlerSetup(Type type, int i) {
            this.f9387a = type;
            this.f9388b = i;
        }

        /* renamed from: a */
        public Type m34820a() {
            return this.f9387a;
        }

        /* renamed from: b */
        public int m34819b() {
            return this.f9388b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.cf.code.Ropper$ExceptionSetupLabelAllocator */
    /* loaded from: classes.dex */
    public class ExceptionSetupLabelAllocator extends LabelAllocator {

        /* renamed from: b */
        public int f9389b;

        public ExceptionSetupLabelAllocator() {
            super(Ropper.this.f9373d);
            this.f9389b = Ropper.this.f9373d + Ropper.this.f9370a.m34959f().size();
        }

        @Override // com.android.p331dx.p332cf.code.Ropper.LabelAllocator
        /* renamed from: a */
        public int mo34818a() {
            int i = this.f9390a;
            if (i < this.f9389b) {
                this.f9390a = i + 1;
                return i;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.cf.code.Ropper$LabelAllocator */
    /* loaded from: classes.dex */
    public static class LabelAllocator {

        /* renamed from: a */
        public int f9390a;

        public LabelAllocator(int i) {
            this.f9390a = i;
        }

        /* renamed from: a */
        public int mo34818a() {
            int i = this.f9390a;
            this.f9390a = i + 1;
            return i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.cf.code.Ropper$Subroutine */
    /* loaded from: classes.dex */
    public class Subroutine {

        /* renamed from: a */
        public BitSet f9391a;

        /* renamed from: b */
        public BitSet f9392b;

        /* renamed from: c */
        public int f9393c;

        public Subroutine(int i) {
            this.f9393c = i;
            this.f9392b = new BitSet(Ropper.this.f9373d);
            this.f9391a = new BitSet(Ropper.this.f9373d);
            Ropper.this.f9382m = true;
        }

        /* renamed from: a */
        public int m34817a() {
            return this.f9393c;
        }

        /* renamed from: b */
        public void m34812b(int i) {
            this.f9392b.set(i);
        }

        /* renamed from: a */
        public void m34816a(int i) {
            this.f9391a.set(i);
        }

        /* renamed from: b */
        public IntList m34813b() {
            IntList intList = new IntList(this.f9391a.size());
            int nextSetBit = this.f9391a.nextSetBit(0);
            while (nextSetBit >= 0) {
                intList.m33300c(Ropper.this.m34846b(nextSetBit).m34043h().get(0));
                nextSetBit = this.f9391a.nextSetBit(nextSetBit + 1);
            }
            intList.mo33273j();
            return intList;
        }

        /* renamed from: a */
        public void m34815a(Frame frame, int[] iArr) {
            int nextSetBit = this.f9391a.nextSetBit(0);
            while (nextSetBit >= 0) {
                int i = Ropper.this.m34846b(nextSetBit).m34043h().get(0);
                Frame b = frame.m34926b(this.f9393c, nextSetBit);
                if (b != null) {
                    Ropper.this.m34862a(i, -1, null, b, iArr);
                } else {
                    Bits.m33362d(iArr, nextSetBit);
                }
                nextSetBit = this.f9391a.nextSetBit(nextSetBit + 1);
            }
        }

        public Subroutine(Ropper ropper, int i, int i2) {
            this(i);
            m34812b(i2);
        }
    }

    public Ropper(ConcreteMethod concreteMethod, TranslationAdvice translationAdvice, MethodList methodList, DexOptions dexOptions) {
        if (concreteMethod == null) {
            throw new NullPointerException("method == null");
        } else if (translationAdvice != null) {
            this.f9370a = concreteMethod;
            this.f9371b = BasicBlocker.m35000a(concreteMethod);
            this.f9373d = this.f9371b.m33280s();
            this.f9372c = concreteMethod.m34956i();
            this.f9374e = new RopperMachine(this, concreteMethod, translationAdvice, methodList);
            this.f9375f = new Simulator(this.f9374e, concreteMethod, dexOptions);
            int i = this.f9373d;
            this.f9376g = new Frame[i];
            this.f9381l = new Subroutine[i];
            this.f9377h = new ArrayList<>((this.f9371b.size() * 2) + 10);
            this.f9378i = new ArrayList<>((this.f9371b.size() * 2) + 10);
            this.f9379j = new CatchInfo[this.f9373d];
            this.f9380k = false;
            this.f9376g[0] = new Frame(this.f9372c, concreteMethod.m34955j());
            this.f9383n = new ExceptionSetupLabelAllocator();
        } else {
            throw new NullPointerException("advice == null");
        }
    }

    /* renamed from: d */
    public final void m34836d(int i) {
        int i2 = m34830i();
        IntList h = this.f9377h.get(i).m34043h();
        int size = h.size();
        this.f9377h.remove(i);
        this.f9378i.remove(i);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = h.get(i3);
            if (i4 >= i2) {
                int c = m34840c(i4);
                if (c >= 0) {
                    m34836d(c);
                } else {
                    throw new RuntimeException("Invalid label " + Hex.m33308e(i4));
                }
            }
        }
    }

    /* renamed from: e */
    public final void m34835e() {
        final IntList intList = new IntList(this.f9377h.size());
        this.f9378i.clear();
        m34861a(m34863a(-1), new BasicBlock.Visitor() { // from class: com.android.dx.cf.code.Ropper.2
            @Override // com.android.p331dx.rop.code.BasicBlock.Visitor
            /* renamed from: a */
            public void mo34041a(BasicBlock basicBlock) {
                intList.m33300c(basicBlock.mo33287a());
            }
        });
        intList.m33289t();
        for (int size = this.f9377h.size() - 1; size >= 0; size--) {
            if (intList.m33296f(this.f9377h.get(size).mo33287a()) < 0) {
                this.f9377h.remove(size);
            }
        }
    }

    /* renamed from: f */
    public final void m34833f() {
        int[] a = Bits.m33373a(this.f9373d);
        Bits.m33362d(a, 0);
        m34841c();
        m34823p();
        while (true) {
            int b = Bits.m33365b(a, 0);
            if (b < 0) {
                break;
            }
            Bits.m33370a(a, b);
            try {
                m34860a(this.f9371b.m34986h(b), this.f9376g[b], a);
            } catch (SimException e) {
                e.m35148a("...while working on block " + Hex.m33308e(b));
                throw e;
            }
        }
        m34847b();
        m34837d();
        m34864a();
        if (this.f9382m) {
            m34826m();
        }
    }

    /* renamed from: g */
    public final int m34832g() {
        int i = m34830i();
        Iterator<BasicBlock> it = this.f9377h.iterator();
        while (it.hasNext()) {
            int a = it.next().mo33287a();
            if (a >= i) {
                i = a + 1;
            }
        }
        return i;
    }

    /* renamed from: h */
    public int m34831h() {
        int j = m34829j();
        return m34824o() ? j + 1 : j;
    }

    /* renamed from: i */
    public final int m34830i() {
        return this.f9373d + this.f9370a.m34959f().size() + 7;
    }

    /* renamed from: j */
    public final int m34829j() {
        return this.f9372c + this.f9370a.m34955j();
    }

    /* renamed from: k */
    public final RopMethod m34828k() {
        int size = this.f9377h.size();
        BasicBlockList basicBlockList = new BasicBlockList(size);
        for (int i = 0; i < size; i++) {
            basicBlockList.m34040a(i, this.f9377h.get(i));
        }
        basicBlockList.mo33273j();
        return new RopMethod(basicBlockList, m34863a(-1));
    }

    /* renamed from: l */
    public final RegisterSpec m34827l() {
        int j = m34829j();
        if (j < 1) {
            j = 1;
        }
        return RegisterSpec.m33978a(j, Type.f10915s);
    }

    /* renamed from: m */
    public final void m34826m() {
        final IntList intList = new IntList(4);
        m34861a(0, new BasicBlock.Visitor() { // from class: com.android.dx.cf.code.Ropper.1
            @Override // com.android.p331dx.rop.code.BasicBlock.Visitor
            /* renamed from: a */
            public void mo34041a(BasicBlock basicBlock) {
                if (Ropper.this.m34851a(basicBlock)) {
                    intList.m33300c(basicBlock.mo33287a());
                }
            }
        });
        int g = m34832g();
        ArrayList arrayList = new ArrayList(g);
        for (int i = 0; i < g; i++) {
            arrayList.add(null);
        }
        for (int i2 = 0; i2 < this.f9377h.size(); i2++) {
            BasicBlock basicBlock = this.f9377h.get(i2);
            if (basicBlock != null) {
                arrayList.set(basicBlock.mo33287a(), this.f9378i.get(i2));
            }
        }
        int size = intList.size();
        for (int i3 = 0; i3 < size; i3++) {
            new SubroutineInliner(new LabelAllocator(m34832g()), arrayList).m34808a(m34846b(intList.get(i3)));
        }
        m34835e();
    }

    /* renamed from: n */
    public final boolean m34825n() {
        return (this.f9370a.mo34645a() & 8) != 0;
    }

    /* renamed from: o */
    public final boolean m34824o() {
        return (this.f9370a.mo34645a() & 32) != 0;
    }

    /* renamed from: p */
    public final void m34823p() {
        this.f9376g[0].m34930a(this.f9370a.mo34641e().m33743d());
        this.f9376g[0].m34923e();
    }

    /* renamed from: c */
    public final int m34840c(int i) {
        int size = this.f9377h.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f9377h.get(i2).mo33287a() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.cf.code.Ropper$CatchInfo */
    /* loaded from: classes.dex */
    public class CatchInfo {

        /* renamed from: a */
        public final Map<Type, ExceptionHandlerSetup> f9386a;

        public CatchInfo() {
            this.f9386a = new HashMap();
        }

        /* renamed from: a */
        public ExceptionHandlerSetup m34821a(Type type) {
            ExceptionHandlerSetup exceptionHandlerSetup = this.f9386a.get(type);
            if (exceptionHandlerSetup != null) {
                return exceptionHandlerSetup;
            }
            ExceptionHandlerSetup exceptionHandlerSetup2 = new ExceptionHandlerSetup(type, Ropper.this.f9383n.mo34818a());
            this.f9386a.put(type, exceptionHandlerSetup2);
            return exceptionHandlerSetup2;
        }

        /* renamed from: a */
        public Collection<ExceptionHandlerSetup> m34822a() {
            return this.f9386a.values();
        }
    }

    /* renamed from: b */
    public final BasicBlock m34846b(int i) {
        int c = m34840c(i);
        if (c >= 0) {
            return this.f9377h.get(c);
        }
        throw new IllegalArgumentException("no such label " + Hex.m33308e(i));
    }

    /* renamed from: c */
    public final boolean m34838c(BasicBlock basicBlock, IntList intList) {
        boolean z;
        if (basicBlock != null) {
            int c = m34840c(basicBlock.mo33287a());
            if (c < 0) {
                z = false;
            } else {
                this.f9377h.remove(c);
                this.f9378i.remove(c);
                z = true;
            }
            this.f9377h.add(basicBlock);
            intList.m33271p();
            this.f9378i.add(intList);
            return z;
        }
        throw new NullPointerException("block == null");
    }

    /* renamed from: a */
    public static RopMethod m34859a(ConcreteMethod concreteMethod, TranslationAdvice translationAdvice, MethodList methodList, DexOptions dexOptions) {
        try {
            Ropper ropper = new Ropper(concreteMethod, translationAdvice, methodList, dexOptions);
            ropper.m34833f();
            return ropper.m34828k();
        } catch (SimException e) {
            e.m35148a("...while working on method " + concreteMethod.mo34643c().mo33264c());
            throw e;
        }
    }

    /* renamed from: b */
    public final boolean m34842b(BasicBlock basicBlock, IntList intList) {
        boolean z;
        if (basicBlock != null) {
            int c = m34840c(basicBlock.mo33287a());
            if (c < 0) {
                z = false;
            } else {
                m34836d(c);
                z = true;
            }
            this.f9377h.add(basicBlock);
            intList.m33271p();
            this.f9378i.add(intList);
            return z;
        }
        throw new NullPointerException("block == null");
    }

    /* renamed from: e */
    public final Subroutine m34834e(int i) {
        for (int length = this.f9381l.length - 1; length >= 0; length--) {
            Subroutine[] subroutineArr = this.f9381l;
            if (subroutineArr[length] != null) {
                Subroutine subroutine = subroutineArr[length];
                if (subroutine.f9392b.get(i)) {
                    return subroutine;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public final void m34841c() {
        InsnList insnList;
        RegisterSpec registerSpec;
        LocalVariableList h = this.f9370a.m34957h();
        int i = 0;
        SourcePosition a = this.f9370a.m34960a(0);
        StdTypeList d = this.f9370a.mo34641e().m33743d();
        int size = d.size();
        InsnList insnList2 = new InsnList(size + 1);
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            Type type = d.get(i2);
            LocalVariableList.Item a2 = h.m34916a(i, i3);
            if (a2 == null) {
                registerSpec = RegisterSpec.m33978a(i3, type);
            } else {
                registerSpec = RegisterSpec.m33962f(i3, type, a2.m34910a());
            }
            insnList2.m34009a(i2, (Insn) new PlainCstInsn(Rops.m33875k(type), a, registerSpec, RegisterSpecList.f10535c, CstInteger.m33817a(i3)));
            i3 += type.m33723h();
            i2++;
            i = 0;
        }
        insnList2.m34009a(size, (Insn) new PlainInsn(Rops.f10730s, a, (RegisterSpec) null, RegisterSpecList.f10535c));
        insnList2.mo33273j();
        boolean o = m34824o();
        int a3 = o ? m34863a(-4) : 0;
        m34849a(new BasicBlock(m34863a(-1), insnList2, IntList.m33295g(a3), a3), IntList.f11136b);
        if (o) {
            RegisterSpec l = m34827l();
            int i4 = 2;
            int i5 = 1;
            if (m34825n()) {
                ThrowingCstInsn throwingCstInsn = new ThrowingCstInsn(Rops.f10722q, a, RegisterSpecList.f10535c, StdTypeList.f10859c, this.f9370a.mo34644b());
                insnList = new InsnList(1);
                insnList.m34009a(0, (Insn) throwingCstInsn);
            } else {
                InsnList insnList3 = new InsnList(2);
                insnList3.m34009a(0, (Insn) new PlainCstInsn(Rops.f10702l, a, l, RegisterSpecList.f10535c, CstInteger.f10787d));
                insnList3.m34009a(1, (Insn) new PlainInsn(Rops.f10730s, a, (RegisterSpec) null, RegisterSpecList.f10535c));
                insnList = insnList3;
            }
            int a4 = m34863a(-5);
            insnList.mo33273j();
            m34849a(new BasicBlock(a3, insnList, IntList.m33295g(a4), a4), IntList.f11136b);
            if (!m34825n()) {
                i4 = 1;
            }
            InsnList insnList4 = new InsnList(i4);
            if (m34825n()) {
                insnList4.m34009a(0, (Insn) new PlainInsn(Rops.m33871m(l), a, l, RegisterSpecList.f10535c));
            }
            ThrowingInsn throwingInsn = new ThrowingInsn(Rops.f10569Db, a, RegisterSpecList.m33946a(l), StdTypeList.f10859c);
            if (!m34825n()) {
                i5 = 0;
            }
            insnList4.m34009a(i5, (Insn) throwingInsn);
            insnList4.mo33273j();
            m34849a(new BasicBlock(a4, insnList4, IntList.m33295g(0), 0), IntList.f11136b);
        }
    }

    /* renamed from: d */
    public final void m34837d() {
        if (this.f9380k) {
            SourcePosition a = this.f9370a.m34960a(0);
            RegisterSpec a2 = RegisterSpec.m33978a(0, Type.f10918v);
            InsnList insnList = new InsnList(2);
            insnList.m34009a(0, (Insn) new PlainInsn(Rops.m33877j(Type.f10918v), a, a2, RegisterSpecList.f10535c));
            insnList.m34009a(1, (Insn) new ThrowingInsn(Rops.f10573Eb, a, RegisterSpecList.m33946a(m34827l()), StdTypeList.f10859c));
            insnList.mo33273j();
            int a3 = m34863a(-7);
            m34849a(new BasicBlock(m34863a(-6), insnList, IntList.m33295g(a3), a3), IntList.f11136b);
            InsnList insnList2 = new InsnList(1);
            insnList2.m34009a(0, (Insn) new ThrowingInsn(Rops.f10565Cb, a, RegisterSpecList.m33946a(a2), StdTypeList.f10859c));
            insnList2.mo33273j();
            m34849a(new BasicBlock(a3, insnList2, IntList.f11136b, -1), IntList.f11136b);
        }
    }

    /* renamed from: b */
    public final void m34847b() {
        RegisterSpecList registerSpecList;
        Rop r = this.f9374e.m34796r();
        if (r != null) {
            SourcePosition s = this.f9374e.m34795s();
            int a = m34863a(-2);
            if (m34824o()) {
                InsnList insnList = new InsnList(1);
                insnList.m34009a(0, (Insn) new ThrowingInsn(Rops.f10573Eb, s, RegisterSpecList.m33946a(m34827l()), StdTypeList.f10859c));
                insnList.mo33273j();
                int a2 = m34863a(-3);
                m34849a(new BasicBlock(a, insnList, IntList.m33295g(a2), a2), IntList.f11136b);
                a = a2;
            }
            InsnList insnList2 = new InsnList(1);
            TypeList f = r.m33914f();
            if (f.size() == 0) {
                registerSpecList = RegisterSpecList.f10535c;
            } else {
                registerSpecList = RegisterSpecList.m33946a(RegisterSpec.m33978a(0, f.getType(0)));
            }
            insnList2.m34009a(0, (Insn) new PlainInsn(r, s, (RegisterSpec) null, registerSpecList));
            insnList2.mo33273j();
            m34849a(new BasicBlock(a, insnList2, IntList.f11136b, -1), IntList.f11136b);
        }
    }

    /* renamed from: a */
    public final int m34863a(int i) {
        return this.f9373d + this.f9370a.m34959f().size() + (~i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.cf.code.Ropper$SubroutineInliner */
    /* loaded from: classes.dex */
    public class SubroutineInliner {

        /* renamed from: a */
        public final HashMap<Integer, Integer> f9394a = new HashMap<>();

        /* renamed from: b */
        public final BitSet f9395b;

        /* renamed from: c */
        public int f9396c;

        /* renamed from: d */
        public int f9397d;

        /* renamed from: e */
        public final LabelAllocator f9398e;

        /* renamed from: f */
        public final ArrayList<IntList> f9399f;

        public SubroutineInliner(LabelAllocator labelAllocator, ArrayList<IntList> arrayList) {
            this.f9395b = new BitSet(Ropper.this.f9373d);
            this.f9398e = labelAllocator;
            this.f9399f = arrayList;
        }

        /* renamed from: a */
        public void m34808a(BasicBlock basicBlock) {
            this.f9397d = basicBlock.m34043h().get(0);
            this.f9396c = basicBlock.m34043h().get(1);
            int a = m34810a(this.f9396c);
            int nextSetBit = this.f9395b.nextSetBit(0);
            while (nextSetBit >= 0) {
                this.f9395b.clear(nextSetBit);
                int intValue = this.f9394a.get(Integer.valueOf(nextSetBit)).intValue();
                m34809a(nextSetBit, intValue);
                Ropper ropper = Ropper.this;
                if (ropper.m34851a(ropper.m34846b(nextSetBit))) {
                    new SubroutineInliner(this.f9398e, this.f9399f).m34808a(Ropper.this.m34846b(intValue));
                }
                nextSetBit = this.f9395b.nextSetBit(0);
            }
            Ropper.this.m34838c(new BasicBlock(basicBlock.mo33287a(), basicBlock.m34047d(), IntList.m33295g(a), a), this.f9399f.get(basicBlock.mo33287a()));
        }

        /* renamed from: b */
        public final boolean m34807b(int i, int i2) {
            IntList intList = this.f9399f.get(i);
            return intList != null && intList.size() > 0 && intList.m33288u() == i2;
        }

        /* renamed from: a */
        public final void m34809a(int i, int i2) {
            IntList intList;
            BasicBlock b = Ropper.this.m34846b(i);
            IntList h = b.m34043h();
            int i3 = -1;
            if (Ropper.this.m34851a(b)) {
                intList = IntList.m33301b(m34810a(h.get(0)), h.get(1));
            } else {
                Subroutine e = Ropper.this.m34834e(i);
                if (e == null) {
                    int f = b.m34045f();
                    int size = h.size();
                    IntList intList2 = new IntList(size);
                    for (int i4 = 0; i4 < size; i4++) {
                        int i5 = h.get(i4);
                        int a = m34810a(i5);
                        intList2.m33300c(a);
                        if (f == i5) {
                            i3 = a;
                        }
                    }
                    intList2.mo33273j();
                    intList = intList2;
                } else if (e.f9393c == this.f9396c) {
                    intList = IntList.m33295g(this.f9397d);
                    i3 = this.f9397d;
                } else {
                    throw new RuntimeException("ret instruction returns to label " + Hex.m33308e(e.f9393c) + " expected: " + Hex.m33308e(this.f9396c));
                }
            }
            Ropper ropper = Ropper.this;
            ropper.m34849a(new BasicBlock(i2, ropper.m34848a(b.m34047d()), intList, i3), this.f9399f.get(i2));
        }

        /* renamed from: a */
        public final int m34810a(int i) {
            Integer num = this.f9394a.get(Integer.valueOf(i));
            if (num != null) {
                return num.intValue();
            }
            if (!m34807b(i, this.f9396c)) {
                return i;
            }
            int a = this.f9398e.mo34818a();
            this.f9395b.set(i);
            this.f9394a.put(Integer.valueOf(i), Integer.valueOf(a));
            while (this.f9399f.size() <= a) {
                this.f9399f.add(null);
            }
            ArrayList<IntList> arrayList = this.f9399f;
            arrayList.set(a, arrayList.get(i));
            return a;
        }
    }

    /* renamed from: a */
    public final void m34849a(BasicBlock basicBlock, IntList intList) {
        if (basicBlock != null) {
            this.f9377h.add(basicBlock);
            intList.m33271p();
            this.f9378i.add(intList);
            return;
        }
        throw new NullPointerException("block == null");
    }

    /* renamed from: a */
    public final void m34860a(ByteBlock byteBlock, Frame frame, int[] iArr) {
        Subroutine subroutine;
        IntList intList;
        int i;
        int i2;
        int i3;
        IntList intList2;
        int i4;
        SourcePosition sourcePosition;
        IntList intList3;
        ByteCatchList b = byteBlock.m34991b();
        this.f9374e.m34802a(b.m34979r());
        Frame a = frame.m34937a();
        this.f9375f.m34787a(byteBlock, a);
        a.m34923e();
        int n = this.f9374e.m34800n();
        ArrayList<Insn> o = this.f9374e.m34799o();
        int size = o.size();
        int size2 = b.size();
        IntList e = byteBlock.m34988e();
        if (this.f9374e.m34794t()) {
            int i5 = e.get(1);
            Subroutine[] subroutineArr = this.f9381l;
            if (subroutineArr[i5] == null) {
                subroutineArr[i5] = new Subroutine(i5);
            }
            this.f9381l[i5].m34816a(byteBlock.mo33287a());
            subroutine = this.f9381l[i5];
            intList = e;
            i = 1;
        } else {
            if (this.f9374e.m34793u()) {
                int a2 = this.f9374e.m34797q().m34865a();
                Subroutine[] subroutineArr2 = this.f9381l;
                if (subroutineArr2[a2] == null) {
                    subroutineArr2[a2] = new Subroutine(this, a2, byteBlock.mo33287a());
                } else {
                    subroutineArr2[a2].m34812b(byteBlock.mo33287a());
                }
                IntList b2 = this.f9381l[a2].m34813b();
                this.f9381l[a2].m34815a(a, iArr);
                i = b2.size();
                intList = b2;
            } else if (this.f9374e.m34791w()) {
                intList = e;
                i = size2;
            } else {
                intList = e;
                subroutine = null;
                i = 0;
            }
            subroutine = null;
        }
        int size3 = intList.size();
        int i6 = i;
        while (i6 < size3) {
            int i7 = intList.get(i6);
            try {
                int i8 = i6;
                size3 = size3;
                intList = intList;
                m34862a(i7, byteBlock.mo33287a(), subroutine, a, iArr);
                i6 = i8 + 1;
            } catch (SimException e2) {
                e2.m35148a("...while merging to block " + Hex.m33308e(i7));
                throw e2;
            }
        }
        int i9 = size3;
        IntList intList4 = intList;
        if (i9 != 0 || !this.f9374e.m34792v()) {
            i2 = i9;
        } else {
            intList4 = IntList.m33295g(m34863a(-2));
            i2 = 1;
        }
        if (i2 == 0) {
            i3 = -1;
        } else {
            int p = this.f9374e.m34798p();
            if (p >= 0) {
                p = intList4.get(p);
            }
            i3 = p;
        }
        boolean z = m34824o() && this.f9374e.m34801m();
        if (z || size2 != 0) {
            IntList intList5 = new IntList(i2);
            boolean z2 = false;
            int i10 = 0;
            while (i10 < size2) {
                ByteCatchList.Item item = b.get(i10);
                CstType b3 = item.m34976b();
                int c = item.m34975c();
                z2 |= b3 == CstType.f10819b;
                try {
                    int i11 = i10;
                    IntList intList6 = intList5;
                    i3 = i3;
                    m34862a(c, byteBlock.mo33287a(), null, a.m34931a(b3), iArr);
                    CatchInfo catchInfo = this.f9379j[c];
                    if (catchInfo == null) {
                        catchInfo = new CatchInfo();
                        this.f9379j[c] = catchInfo;
                    }
                    intList6.m33300c(catchInfo.m34821a(b3.m33762i()).m34819b());
                    i10 = i11 + 1;
                    intList5 = intList6;
                } catch (SimException e3) {
                    e3.m35148a("...while merging exception to block " + Hex.m33308e(c));
                    throw e3;
                }
            }
            intList2 = intList5;
            i4 = i3;
            if (z && !z2) {
                intList2.m33300c(m34863a(-6));
                this.f9380k = true;
                for (int i12 = (size - n) - 1; i12 < size; i12++) {
                    Insn insn = o.get(i12);
                    if (insn.m34025a()) {
                        o.set(i12, insn.mo33850a(Type.f10915s));
                    }
                }
            }
            if (i4 >= 0) {
                intList2.m33300c(i4);
            }
            intList2.mo33273j();
        } else {
            intList2 = intList4;
            i4 = i3;
        }
        int f = intList2.m33296f(i4);
        while (n > 0) {
            size--;
            Insn insn2 = o.get(size);
            boolean z3 = insn2.m34020j().m33918b() == 1;
            InsnList insnList = new InsnList(z3 ? 2 : 1);
            insnList.m34009a(0, insn2);
            if (z3) {
                insnList.m34009a(1, (Insn) new PlainInsn(Rops.f10730s, insn2.m34019k(), (RegisterSpec) null, RegisterSpecList.f10535c));
                intList3 = IntList.m33295g(i4);
            } else {
                intList3 = intList2;
            }
            insnList.mo33273j();
            int g = m34832g();
            m34849a(new BasicBlock(g, insnList, intList3, i4), a.m34924d());
            intList2 = intList2.m33291r();
            intList2.m33299c(f, g);
            intList2.mo33273j();
            n--;
            i4 = g;
        }
        Insn insn3 = size == 0 ? null : o.get(size - 1);
        if (insn3 == null || insn3.m34020j().m33918b() == 1) {
            if (insn3 == null) {
                sourcePosition = SourcePosition.f10762a;
            } else {
                sourcePosition = insn3.m34019k();
            }
            o.add(new PlainInsn(Rops.f10730s, sourcePosition, (RegisterSpec) null, RegisterSpecList.f10535c));
            size++;
        }
        InsnList insnList2 = new InsnList(size);
        for (int i13 = 0; i13 < size; i13++) {
            insnList2.m34009a(i13, o.get(i13));
        }
        insnList2.mo33273j();
        m34842b(new BasicBlock(byteBlock.mo33287a(), insnList2, intList2, i4), a.m34924d());
    }

    /* renamed from: a */
    public final void m34862a(int i, int i2, Subroutine subroutine, Frame frame, int[] iArr) {
        Frame frame2;
        Frame[] frameArr = this.f9376g;
        Frame frame3 = frameArr[i];
        if (frame3 != null) {
            if (subroutine != null) {
                frame2 = frame3.m34933a(frame, subroutine.m34817a(), i2);
            } else {
                frame2 = frame3.m34934a(frame);
            }
            if (frame2 != frame3) {
                this.f9376g[i] = frame2;
                Bits.m33362d(iArr, i);
                return;
            }
            return;
        }
        if (subroutine != null) {
            frameArr[i] = frame.m34936a(i, i2);
        } else {
            frameArr[i] = frame;
        }
        Bits.m33362d(iArr, i);
    }

    /* renamed from: a */
    public final void m34864a() {
        int length = this.f9379j.length;
        for (int i = 0; i < length; i++) {
            CatchInfo catchInfo = this.f9379j[i];
            if (catchInfo != null) {
                for (ExceptionHandlerSetup exceptionHandlerSetup : catchInfo.m34822a()) {
                    SourcePosition k = m34846b(i).m34048c().m34019k();
                    InsnList insnList = new InsnList(2);
                    insnList.m34009a(0, (Insn) new PlainInsn(Rops.m33877j(exceptionHandlerSetup.m34820a()), k, RegisterSpec.m33978a(this.f9372c, exceptionHandlerSetup.m34820a()), RegisterSpecList.f10535c));
                    insnList.m34009a(1, (Insn) new PlainInsn(Rops.f10730s, k, (RegisterSpec) null, RegisterSpecList.f10535c));
                    insnList.mo33273j();
                    m34849a(new BasicBlock(exceptionHandlerSetup.m34819b(), insnList, IntList.m33295g(i), i), this.f9376g[i].m34924d());
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m34851a(BasicBlock basicBlock) {
        IntList h = basicBlock.m34043h();
        if (h.size() < 2) {
            return false;
        }
        int i = h.get(1);
        Subroutine[] subroutineArr = this.f9381l;
        return i < subroutineArr.length && subroutineArr[i] != null;
    }

    /* renamed from: a */
    public final InsnList m34848a(InsnList insnList) {
        int size = insnList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (insnList.get(i2).m34020j() != Rops.f10682g) {
                i++;
            }
        }
        if (i == size) {
            return insnList;
        }
        InsnList insnList2 = new InsnList(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Insn insn = insnList.get(i4);
            if (insn.m34020j() != Rops.f10682g) {
                i3++;
                insnList2.m34009a(i3, insn);
            }
        }
        insnList2.mo33273j();
        return insnList2;
    }

    /* renamed from: a */
    public final void m34861a(int i, BasicBlock.Visitor visitor) {
        m34850a(m34846b(i), visitor, new BitSet(this.f9373d));
    }

    /* renamed from: a */
    public final void m34850a(BasicBlock basicBlock, BasicBlock.Visitor visitor, BitSet bitSet) {
        int c;
        visitor.mo34041a(basicBlock);
        bitSet.set(basicBlock.mo33287a());
        IntList h = basicBlock.m34043h();
        int size = h.size();
        for (int i = 0; i < size; i++) {
            int i2 = h.get(i);
            if (!bitSet.get(i2) && ((!m34851a(basicBlock) || i <= 0) && (c = m34840c(i2)) >= 0)) {
                m34850a(this.f9377h.get(c), visitor, bitSet);
            }
        }
    }
}
