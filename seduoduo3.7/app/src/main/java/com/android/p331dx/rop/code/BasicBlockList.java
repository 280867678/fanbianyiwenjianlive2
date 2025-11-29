package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import com.android.p331dx.util.LabeledItem;
import com.android.p331dx.util.LabeledList;

/* renamed from: com.android.dx.rop.code.BasicBlockList */
/* loaded from: classes.dex */
public final class BasicBlockList extends LabeledList {

    /* renamed from: d */
    public int f10481d;

    /* renamed from: com.android.dx.rop.code.BasicBlockList$RegCountVisitor */
    /* loaded from: classes.dex */
    private static class RegCountVisitor implements Insn.Visitor {

        /* renamed from: a */
        public int f10482a = 0;

        /* renamed from: a */
        public int m34032a() {
            return this.f10482a;
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34013a(PlainInsn plainInsn) {
            m34031a((Insn) plainInsn);
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34014a(PlainCstInsn plainCstInsn) {
            m34031a((Insn) plainCstInsn);
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34012a(SwitchInsn switchInsn) {
            m34031a((Insn) switchInsn);
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34011a(ThrowingCstInsn throwingCstInsn) {
            m34031a((Insn) throwingCstInsn);
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34010a(ThrowingInsn throwingInsn) {
            m34031a((Insn) throwingInsn);
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34016a(FillArrayDataInsn fillArrayDataInsn) {
            m34031a((Insn) fillArrayDataInsn);
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34015a(InvokePolymorphicInsn invokePolymorphicInsn) {
            m34031a((Insn) invokePolymorphicInsn);
        }

        /* renamed from: a */
        public final void m34031a(Insn insn) {
            RegisterSpec l = insn.m34018l();
            if (l != null) {
                m34030a(l);
            }
            RegisterSpecList m = insn.m34017m();
            int size = m.size();
            for (int i = 0; i < size; i++) {
                m34030a(m.get(i));
            }
        }

        /* renamed from: a */
        public final void m34030a(RegisterSpec registerSpec) {
            int i = registerSpec.m33960i();
            if (i > this.f10482a) {
                this.f10482a = i;
            }
        }
    }

    public BasicBlockList(int i) {
        super(i);
        this.f10481d = -1;
    }

    /* renamed from: a */
    public void m34040a(int i, BasicBlock basicBlock) {
        super.m33285a(i, (LabeledItem) basicBlock);
        this.f10481d = -1;
    }

    public BasicBlock get(int i) {
        return (BasicBlock) m33318c(i);
    }

    /* renamed from: h */
    public BasicBlock m34037h(int i) {
        int f = m33284f(i);
        if (f >= 0) {
            return get(f);
        }
        throw new IllegalArgumentException("no such label: " + Hex.m33308e(i));
    }

    /* renamed from: u */
    public int m34036u() {
        int size = size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            BasicBlock basicBlock = (BasicBlock) m33317d(i2);
            if (basicBlock != null) {
                InsnList d = basicBlock.m34047d();
                int size2 = d.size();
                int i3 = i;
                for (int i4 = 0; i4 < size2; i4++) {
                    if (d.get(i4).m34020j().m33916d() != 54) {
                        i3++;
                    }
                }
                i = i3;
            }
        }
        return i;
    }

    /* renamed from: v */
    public int m34035v() {
        int size = size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            BasicBlock basicBlock = (BasicBlock) m33317d(i2);
            if (basicBlock != null) {
                i += basicBlock.m34047d().size();
            }
        }
        return i;
    }

    /* renamed from: w */
    public BasicBlockList m34034w() {
        return new BasicBlockList(this);
    }

    /* renamed from: x */
    public int m34033x() {
        if (this.f10481d == -1) {
            RegCountVisitor regCountVisitor = new RegCountVisitor();
            m34038a(regCountVisitor);
            this.f10481d = regCountVisitor.m34032a();
        }
        return this.f10481d;
    }

    public BasicBlockList(BasicBlockList basicBlockList) {
        super(basicBlockList);
        this.f10481d = basicBlockList.f10481d;
    }

    /* renamed from: a */
    public void m34038a(Insn.Visitor visitor) {
        int size = size();
        for (int i = 0; i < size; i++) {
            get(i).m34047d().m34008a(visitor);
        }
    }

    /* renamed from: a */
    public BasicBlock m34039a(BasicBlock basicBlock) {
        int f = basicBlock.m34045f();
        IntList h = basicBlock.m34043h();
        int size = h.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return m34037h(h.get(0));
        }
        if (f != -1) {
            return m34037h(f);
        }
        return m34037h(h.get(0));
    }
}
