package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.InsnList;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.ssa.PhiInsn;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import com.android.p331dx.util.IntSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.android.dx.ssa.SsaBasicBlock */
/* loaded from: classes.dex */
public final class SsaBasicBlock {

    /* renamed from: a */
    public static final Comparator<SsaBasicBlock> f11018a = new LabelComparator();

    /* renamed from: c */
    public BitSet f11020c;

    /* renamed from: d */
    public BitSet f11021d;

    /* renamed from: g */
    public final int f11024g;

    /* renamed from: h */
    public final SsaMethod f11025h;

    /* renamed from: i */
    public final int f11026i;

    /* renamed from: m */
    public IntSet f11030m;

    /* renamed from: n */
    public IntSet f11031n;

    /* renamed from: f */
    public int f11023f = -1;

    /* renamed from: k */
    public int f11028k = 0;

    /* renamed from: l */
    public int f11029l = 0;

    /* renamed from: b */
    public final ArrayList<SsaInsn> f11019b = new ArrayList<>();

    /* renamed from: e */
    public IntList f11022e = new IntList();

    /* renamed from: j */
    public final ArrayList<SsaBasicBlock> f11027j = new ArrayList<>();

    /* renamed from: com.android.dx.ssa.SsaBasicBlock$LabelComparator */
    /* loaded from: classes.dex */
    public static final class LabelComparator implements Comparator<SsaBasicBlock> {
        /* renamed from: a */
        public int compare(SsaBasicBlock ssaBasicBlock, SsaBasicBlock ssaBasicBlock2) {
            int i = ssaBasicBlock.f11024g;
            int i2 = ssaBasicBlock2.f11024g;
            if (i < i2) {
                return -1;
            }
            return i > i2 ? 1 : 0;
        }
    }

    /* renamed from: com.android.dx.ssa.SsaBasicBlock$Visitor */
    /* loaded from: classes.dex */
    public interface Visitor {
        /* renamed from: a */
        void mo33378a(SsaBasicBlock ssaBasicBlock, SsaBasicBlock ssaBasicBlock2);
    }

    public SsaBasicBlock(int i, int i2, SsaMethod ssaMethod) {
        this.f11025h = ssaMethod;
        this.f11026i = i;
        this.f11024g = i2;
        this.f11020c = new BitSet(ssaMethod.m33492c().size());
        this.f11021d = new BitSet(ssaMethod.m33492c().size());
    }

    /* renamed from: b */
    public void m33572b(SsaBasicBlock ssaBasicBlock) {
        this.f11027j.add(ssaBasicBlock);
    }

    /* renamed from: c */
    public void m33569c(int i) {
        this.f11019b.add(0, new PhiInsn(i, this));
    }

    /* renamed from: d */
    public ArrayList<SsaInsn> m33567d() {
        return this.f11019b;
    }

    /* renamed from: e */
    public IntSet m33564e() {
        if (this.f11030m == null) {
            this.f11030m = SetFactory.m33589c(this.f11025h.m33483i());
        }
        return this.f11030m;
    }

    /* renamed from: f */
    public IntSet m33563f() {
        if (this.f11031n == null) {
            this.f11031n = SetFactory.m33589c(this.f11025h.m33483i());
        }
        return this.f11031n;
    }

    /* renamed from: g */
    public SsaMethod m33562g() {
        return this.f11025h;
    }

    /* renamed from: h */
    public List<SsaInsn> m33561h() {
        return this.f11019b.subList(0, m33588a());
    }

    /* renamed from: i */
    public BitSet m33560i() {
        return this.f11020c;
    }

    /* renamed from: j */
    public SsaBasicBlock m33559j() {
        if (this.f11023f < 0) {
            return null;
        }
        return this.f11025h.m33492c().get(this.f11023f);
    }

    /* renamed from: k */
    public int m33558k() {
        return this.f11023f;
    }

    /* renamed from: l */
    public int m33557l() {
        return this.f11025h.m33514a(this.f11023f);
    }

    /* renamed from: m */
    public int m33556m() {
        return this.f11024g;
    }

    /* renamed from: n */
    public String m33555n() {
        return Hex.m33308e(this.f11024g);
    }

    /* renamed from: o */
    public IntList m33554o() {
        IntList intList = new IntList(this.f11022e.size());
        int size = this.f11022e.size();
        for (int i = 0; i < size; i++) {
            intList.m33300c(this.f11025h.m33514a(this.f11022e.get(i)));
        }
        return intList;
    }

    /* renamed from: p */
    public IntList m33553p() {
        return this.f11022e;
    }

    /* renamed from: q */
    public BitSet m33552q() {
        return this.f11021d;
    }

    /* renamed from: r */
    public SsaBasicBlock m33551r() {
        SsaBasicBlock l = this.f11025h.m33480l();
        l.f11020c = this.f11020c;
        l.f11021d.set(this.f11026i);
        l.f11022e.m33300c(this.f11026i);
        l.f11023f = this.f11026i;
        this.f11020c = new BitSet(this.f11025h.m33492c().size());
        this.f11020c.set(l.f11026i);
        for (int nextSetBit = l.f11020c.nextSetBit(0); nextSetBit >= 0; nextSetBit = l.f11020c.nextSetBit(nextSetBit + 1)) {
            this.f11025h.m33492c().get(nextSetBit).m33586a(this.f11026i, l.f11026i);
        }
        return l;
    }

    /* renamed from: s */
    public boolean m33550s() {
        return this.f11026i == this.f11025h.m33485g();
    }

    /* renamed from: t */
    public void m33549t() {
        this.f11019b.subList(0, m33588a()).clear();
    }

    public String toString() {
        return "{" + this.f11026i + ":" + Hex.m33308e(this.f11024g) + '}';
    }

    /* renamed from: u */
    public void m33548u() {
        int i = this.f11029l;
        if (i > 1) {
            m33577a(this.f11019b.subList(0, i));
            if (this.f11019b.get(this.f11029l).mo33519o()) {
                throw new RuntimeException("Unexpected: moves from phis before move-exception");
            }
        }
        if (this.f11028k > 1) {
            ArrayList<SsaInsn> arrayList = this.f11019b;
            m33577a(arrayList.subList((arrayList.size() - this.f11028k) - 1, this.f11019b.size() - 1));
        }
        this.f11025h.m33477o();
    }

    /* renamed from: a */
    public static SsaBasicBlock m33582a(RopMethod ropMethod, int i, SsaMethod ssaMethod) {
        BasicBlockList b = ropMethod.m33909b();
        BasicBlock basicBlock = b.get(i);
        SsaBasicBlock ssaBasicBlock = new SsaBasicBlock(i, basicBlock.mo33287a(), ssaMethod);
        InsnList d = basicBlock.m34047d();
        ssaBasicBlock.f11019b.ensureCapacity(d.size());
        int size = d.size();
        for (int i2 = 0; i2 < size; i2++) {
            ssaBasicBlock.f11019b.add(new NormalSsaInsn(d.get(i2), ssaBasicBlock));
        }
        ssaBasicBlock.f11020c = SsaMethod.m33513a(b, ropMethod.m33910a(basicBlock.mo33287a()));
        ssaBasicBlock.f11021d = SsaMethod.m33513a(b, basicBlock.m34043h());
        ssaBasicBlock.f11022e = SsaMethod.m33496b(b, basicBlock.m34043h());
        if (ssaBasicBlock.f11022e.size() != 0) {
            int f = basicBlock.m34045f();
            ssaBasicBlock.f11023f = f < 0 ? -1 : b.m33284f(f);
        }
        return ssaBasicBlock;
    }

    /* renamed from: b */
    public ArrayList<SsaBasicBlock> m33576b() {
        return this.f11027j;
    }

    /* renamed from: c */
    public int m33570c() {
        return this.f11026i;
    }

    /* renamed from: d */
    public SsaBasicBlock m33565d(SsaBasicBlock ssaBasicBlock) {
        SsaBasicBlock l = this.f11025h.m33480l();
        if (this.f11021d.get(ssaBasicBlock.f11026i)) {
            l.f11020c.set(this.f11026i);
            l.f11021d.set(ssaBasicBlock.f11026i);
            l.f11022e.m33300c(ssaBasicBlock.f11026i);
            l.f11023f = ssaBasicBlock.f11026i;
            for (int size = this.f11022e.size() - 1; size >= 0; size--) {
                if (this.f11022e.get(size) == ssaBasicBlock.f11026i) {
                    this.f11022e.m33299c(size, l.f11026i);
                }
            }
            if (this.f11023f == ssaBasicBlock.f11026i) {
                this.f11023f = l.f11026i;
            }
            this.f11021d.clear(ssaBasicBlock.f11026i);
            this.f11021d.set(l.f11026i);
            ssaBasicBlock.f11020c.set(l.f11026i);
            ssaBasicBlock.f11020c.set(this.f11026i, this.f11021d.get(ssaBasicBlock.f11026i));
            return l;
        }
        throw new RuntimeException("Block " + ssaBasicBlock.m33555n() + " not successor of " + m33555n());
    }

    /* renamed from: b */
    public void m33574b(Insn insn) {
        if (insn.m34020j().m33918b() != 1) {
            ArrayList<SsaInsn> arrayList = this.f11019b;
            SsaInsn a = SsaInsn.m33533a(insn, this);
            ArrayList<SsaInsn> arrayList2 = this.f11019b;
            arrayList2.set(arrayList2.size() - 1, a);
            this.f11025h.m33495b(arrayList.get(arrayList.size() - 1));
            this.f11025h.m33505a(a);
            return;
        }
        throw new IllegalArgumentException("last insn must branch");
    }

    /* renamed from: c */
    public void m33568c(SsaBasicBlock ssaBasicBlock) {
        if (this != ssaBasicBlock && this.f11022e.size() == 0) {
            this.f11021d.set(ssaBasicBlock.f11026i);
            this.f11022e.m33300c(ssaBasicBlock.f11026i);
            this.f11023f = ssaBasicBlock.f11026i;
            ssaBasicBlock.f11020c.set(this.f11026i);
        }
    }

    /* renamed from: b */
    public void m33573b(RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        if (this.f11021d.cardinality() > 1) {
            throw new IllegalStateException("Inserting a move to a block with multiple successors");
        } else if (registerSpec.m33959j() != registerSpec2.m33959j()) {
            ArrayList<SsaInsn> arrayList = this.f11019b;
            NormalSsaInsn normalSsaInsn = (NormalSsaInsn) arrayList.get(arrayList.size() - 1);
            if (normalSsaInsn.m33522l() != null || normalSsaInsn.mo33521m().size() > 0) {
                int nextSetBit = this.f11021d.nextSetBit(0);
                while (nextSetBit >= 0) {
                    this.f11025h.m33492c().get(nextSetBit).m33583a(registerSpec, registerSpec2);
                    nextSetBit = this.f11021d.nextSetBit(nextSetBit + 1);
                }
                return;
            }
            NormalSsaInsn normalSsaInsn2 = new NormalSsaInsn(new PlainInsn(Rops.m33879i(registerSpec.getType()), SourcePosition.f10762a, registerSpec, RegisterSpecList.m33946a(registerSpec2)), this);
            ArrayList<SsaInsn> arrayList2 = this.f11019b;
            arrayList2.add(arrayList2.size() - 1, normalSsaInsn2);
            this.f11028k++;
        }
    }

    /* renamed from: a */
    public void m33584a(RegisterSpec registerSpec) {
        this.f11019b.add(0, new PhiInsn(registerSpec, this));
    }

    /* renamed from: a */
    public void m33585a(Insn insn) {
        SsaInsn a = SsaInsn.m33533a(insn, this);
        this.f11019b.add(m33588a(), a);
        this.f11025h.m33505a(a);
    }

    /* renamed from: d */
    public void m33566d(int i) {
        int i2 = 0;
        for (int size = this.f11022e.size() - 1; size >= 0; size--) {
            if (this.f11022e.get(size) == i) {
                i2 = size;
            } else {
                this.f11023f = this.f11022e.get(size);
            }
        }
        this.f11022e.m33294h(i2);
        this.f11021d.clear(i);
        this.f11025h.m33492c().get(i).f11020c.clear(this.f11026i);
    }

    /* renamed from: a */
    public void m33581a(PhiInsn.Visitor visitor) {
        int size = this.f11019b.size();
        for (int i = 0; i < size; i++) {
            SsaInsn ssaInsn = this.f11019b.get(i);
            if (ssaInsn instanceof PhiInsn) {
                visitor.mo33376a((PhiInsn) ssaInsn);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m33571b(BitSet bitSet, RegisterSpec registerSpec) {
        bitSet.set(registerSpec.m33959j());
        if (registerSpec.m33980a() > 1) {
            bitSet.set(registerSpec.m33959j() + 1);
        }
    }

    /* renamed from: a */
    public final int m33588a() {
        int size = this.f11019b.size();
        int i = 0;
        while (i < size && (this.f11019b.get(i) instanceof PhiInsn)) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public void m33575b(int i) {
        if (this.f11031n == null) {
            this.f11031n = SetFactory.m33589c(this.f11025h.m33483i());
        }
        this.f11031n.add(i);
    }

    /* renamed from: a */
    public void m33586a(int i, int i2) {
        if (i != i2) {
            this.f11021d.set(i2);
            if (this.f11023f == i) {
                this.f11023f = i2;
            }
            for (int size = this.f11022e.size() - 1; size >= 0; size--) {
                if (this.f11022e.get(size) == i) {
                    this.f11022e.m33299c(size, i2);
                }
            }
            this.f11021d.clear(i);
            this.f11025h.m33492c().get(i2).f11020c.set(this.f11026i);
            this.f11025h.m33492c().get(i).f11020c.clear(this.f11026i);
        }
    }

    /* renamed from: a */
    public void m33583a(RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        if (registerSpec.m33959j() != registerSpec2.m33959j()) {
            this.f11019b.add(m33588a(), new NormalSsaInsn(new PlainInsn(Rops.m33879i(registerSpec.getType()), SourcePosition.f10762a, registerSpec, RegisterSpecList.m33946a(registerSpec2)), this));
            this.f11029l++;
        }
    }

    /* renamed from: a */
    public static boolean m33578a(BitSet bitSet, RegisterSpec registerSpec) {
        int j = registerSpec.m33959j();
        int a = registerSpec.m33980a();
        if (!bitSet.get(j)) {
            return a == 2 && bitSet.get(j + 1);
        }
        return true;
    }

    /* renamed from: a */
    public final void m33577a(List<SsaInsn> list) {
        BitSet bitSet = new BitSet(this.f11025h.m33483i());
        BitSet bitSet2 = new BitSet(this.f11025h.m33483i());
        int size = list.size();
        int i = 0;
        while (i < size) {
            for (int i2 = i; i2 < size; i2++) {
                m33571b(bitSet, list.get(i2).mo33521m().get(0));
                m33571b(bitSet2, list.get(i2).m33522l());
            }
            int i3 = i;
            int i4 = i3;
            while (i3 < size) {
                if (!m33578a(bitSet, list.get(i3).m33522l())) {
                    i4++;
                    Collections.swap(list, i3, i4);
                }
                i3++;
            }
            if (i == i4) {
                SsaInsn ssaInsn = null;
                int i5 = i4;
                while (true) {
                    if (i5 >= size) {
                        break;
                    }
                    SsaInsn ssaInsn2 = list.get(i5);
                    if (m33578a(bitSet, ssaInsn2.m33522l()) && m33578a(bitSet2, ssaInsn2.mo33521m().get(0))) {
                        Collections.swap(list, i4, i5);
                        ssaInsn = ssaInsn2;
                        break;
                    }
                    i5++;
                }
                RegisterSpec l = ssaInsn.m33522l();
                RegisterSpec c = l.m33967c(this.f11025h.m33497b(l.m33980a()));
                i = i4 + 1;
                list.add(i4, new NormalSsaInsn(new PlainInsn(Rops.m33879i(l.getType()), SourcePosition.f10762a, c, ssaInsn.mo33521m()), this));
                list.set(i, new NormalSsaInsn(new PlainInsn(Rops.m33879i(l.getType()), SourcePosition.f10762a, l, RegisterSpecList.m33946a(c)), this));
                size = list.size();
            } else {
                i = i4;
            }
            bitSet.clear();
            bitSet2.clear();
        }
    }

    /* renamed from: a */
    public void m33587a(int i) {
        if (this.f11030m == null) {
            this.f11030m = SetFactory.m33589c(this.f11025h.m33483i());
        }
        this.f11030m.add(i);
    }

    /* renamed from: a */
    public void m33579a(SsaInsn.Visitor visitor) {
        int size = this.f11019b.size();
        for (int i = 0; i < size; i++) {
            this.f11019b.get(i).mo33529a(visitor);
        }
    }
}
