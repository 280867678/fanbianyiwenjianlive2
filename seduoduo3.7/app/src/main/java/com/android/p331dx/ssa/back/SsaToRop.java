package com.android.p331dx.ssa.back;

import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.InsnList;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.ssa.BasicRegisterMapper;
import com.android.p331dx.ssa.PhiInsn;
import com.android.p331dx.ssa.RegisterMapper;
import com.android.p331dx.ssa.SsaBasicBlock;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.ssa.SsaMethod;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: com.android.dx.ssa.back.SsaToRop */
/* loaded from: classes.dex */
public class SsaToRop {

    /* renamed from: a */
    public final SsaMethod f11095a;

    /* renamed from: b */
    public final boolean f11096b;

    /* renamed from: c */
    public final InterferenceGraph f11097c;

    /* renamed from: com.android.dx.ssa.back.SsaToRop$2 */
    /* loaded from: classes.dex */
    public class C27942 implements Comparator<Integer> {
        public final /* synthetic */ SsaToRop this$0;

        /* renamed from: a */
        public int compare(Integer num, Integer num2) {
            return this.this$0.f11095a.m33489d(num2.intValue()).size() - this.this$0.f11095a.m33489d(num.intValue()).size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.back.SsaToRop$PhiVisitor */
    /* loaded from: classes.dex */
    public static class PhiVisitor implements PhiInsn.Visitor {

        /* renamed from: a */
        public final ArrayList<SsaBasicBlock> f11099a;

        public PhiVisitor(ArrayList<SsaBasicBlock> arrayList) {
            this.f11099a = arrayList;
        }

        @Override // com.android.p331dx.ssa.PhiInsn.Visitor
        /* renamed from: a */
        public void mo33376a(PhiInsn phiInsn) {
            RegisterSpecList m = phiInsn.mo33521m();
            RegisterSpec l = phiInsn.m33522l();
            int size = m.size();
            for (int i = 0; i < size; i++) {
                this.f11099a.get(phiInsn.m33612c(i)).m33573b(l, m.get(i));
            }
        }
    }

    public SsaToRop(SsaMethod ssaMethod, boolean z) {
        this.f11096b = z;
        this.f11095a = ssaMethod;
        this.f11097c = LivenessAnalyzer.m33397a(ssaMethod);
    }

    /* renamed from: b */
    public final BasicBlockList m33383b() {
        ArrayList<SsaBasicBlock> c = this.f11095a.m33492c();
        SsaBasicBlock f = this.f11095a.m33486f();
        BitSet b = this.f11095a.m33498b();
        int cardinality = b.cardinality();
        if (f != null && b.get(f.m33570c())) {
            cardinality--;
        }
        BasicBlockList basicBlockList = new BasicBlockList(cardinality);
        int i = 0;
        Iterator<SsaBasicBlock> it = c.iterator();
        while (it.hasNext()) {
            SsaBasicBlock next = it.next();
            if (b.get(next.m33570c()) && next != f) {
                i++;
                basicBlockList.m34040a(i, m33387a(next));
            }
        }
        if (f == null || f.m33567d().isEmpty()) {
            return basicBlockList;
        }
        throw new RuntimeException("Exit block must have no insns when leaving SSA form");
    }

    /* renamed from: c */
    public final void m33381c() {
        int h = this.f11095a.m33484h();
        BasicRegisterMapper basicRegisterMapper = new BasicRegisterMapper(this.f11095a.m33483i());
        int i = this.f11095a.m33483i();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < h) {
                basicRegisterMapper.mo33658a(i2, (i - h) + i2, 1);
            } else {
                basicRegisterMapper.mo33658a(i2, i2 - h, 1);
            }
        }
        this.f11095a.m33509a(basicRegisterMapper);
    }

    /* renamed from: d */
    public final void m33380d() {
        final ArrayList<SsaBasicBlock> c = this.f11095a.m33492c();
        this.f11095a.m33499a(false, new SsaBasicBlock.Visitor() { // from class: com.android.dx.ssa.back.SsaToRop.1
            @Override // com.android.p331dx.ssa.SsaBasicBlock.Visitor
            /* renamed from: a */
            public void mo33378a(SsaBasicBlock ssaBasicBlock, SsaBasicBlock ssaBasicBlock2) {
                ArrayList<SsaInsn> d = ssaBasicBlock.m33567d();
                if (d.size() == 1 && d.get(0).mo33524j() == Rops.f10730s) {
                    BitSet bitSet = (BitSet) ssaBasicBlock.m33560i().clone();
                    for (int nextSetBit = bitSet.nextSetBit(0); nextSetBit >= 0; nextSetBit = bitSet.nextSetBit(nextSetBit + 1)) {
                        ((SsaBasicBlock) c.get(nextSetBit)).m33586a(ssaBasicBlock.m33570c(), ssaBasicBlock.m33558k());
                    }
                }
            }
        });
    }

    /* renamed from: e */
    public final void m33379e() {
        ArrayList<SsaBasicBlock> c = this.f11095a.m33492c();
        Iterator<SsaBasicBlock> it = c.iterator();
        while (it.hasNext()) {
            SsaBasicBlock next = it.next();
            next.m33581a(new PhiVisitor(c));
            next.m33549t();
        }
        Iterator<SsaBasicBlock> it2 = c.iterator();
        while (it2.hasNext()) {
            it2.next().m33548u();
        }
    }

    /* renamed from: a */
    public static RopMethod m33386a(SsaMethod ssaMethod, boolean z) {
        return new SsaToRop(ssaMethod, z).m33388a();
    }

    /* renamed from: a */
    public final RopMethod m33388a() {
        FirstFitLocalCombiningAllocator firstFitLocalCombiningAllocator = new FirstFitLocalCombiningAllocator(this.f11095a, this.f11097c, this.f11096b);
        RegisterMapper a = firstFitLocalCombiningAllocator.m33449a();
        this.f11095a.m33476p();
        this.f11095a.m33509a(a);
        m33379e();
        if (firstFitLocalCombiningAllocator.m33414j()) {
            m33381c();
        }
        m33380d();
        BasicBlockList b = m33383b();
        SsaMethod ssaMethod = this.f11095a;
        return new IdenticalBlockCombiner(new RopMethod(b, ssaMethod.m33514a(ssaMethod.m33488e()))).m33405a();
    }

    /* renamed from: b */
    public final void m33382b(SsaBasicBlock ssaBasicBlock) {
        ArrayList<SsaInsn> d = ssaBasicBlock.m33567d();
        Rop j = d.get(d.size() - 1).mo33524j();
        if (j.m33918b() != 2 && j != Rops.f10565Cb) {
            throw new RuntimeException("Exit predecessor must end in valid exit statement.");
        }
    }

    /* renamed from: a */
    public final BasicBlock m33387a(SsaBasicBlock ssaBasicBlock) {
        IntList o = ssaBasicBlock.m33554o();
        int l = ssaBasicBlock.m33557l();
        SsaBasicBlock f = this.f11095a.m33486f();
        if (o.m33297e(f == null ? -1 : f.m33556m())) {
            if (o.size() <= 1) {
                o = IntList.f11136b;
                m33382b(ssaBasicBlock);
                l = -1;
            } else {
                throw new RuntimeException("Exit predecessor must have no other successors" + Hex.m33308e(ssaBasicBlock.m33556m()));
            }
        }
        o.mo33273j();
        return new BasicBlock(ssaBasicBlock.m33556m(), m33384a(ssaBasicBlock.m33567d()), o, l);
    }

    /* renamed from: a */
    public final InsnList m33384a(ArrayList<SsaInsn> arrayList) {
        int size = arrayList.size();
        InsnList insnList = new InsnList(size);
        for (int i = 0; i < size; i++) {
            insnList.m34009a(i, arrayList.get(i).mo33516r());
        }
        insnList.mo33273j();
        return insnList;
    }
}
