package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.ssa.SsaBasicBlock;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;

/* renamed from: com.android.dx.ssa.SsaMethod */
/* loaded from: classes.dex */
public final class SsaMethod {

    /* renamed from: a */
    public ArrayList<SsaBasicBlock> f11034a;

    /* renamed from: b */
    public int f11035b;

    /* renamed from: c */
    public int f11036c;

    /* renamed from: d */
    public int f11037d;

    /* renamed from: e */
    public int f11038e;

    /* renamed from: f */
    public int f11039f;

    /* renamed from: g */
    public int f11040g;

    /* renamed from: h */
    public final int f11041h;

    /* renamed from: i */
    public final boolean f11042i;

    /* renamed from: j */
    public SsaInsn[] f11043j;

    /* renamed from: k */
    public ArrayList<SsaInsn>[] f11044k;

    /* renamed from: l */
    public List<SsaInsn>[] f11045l;

    /* renamed from: m */
    public boolean f11046m = false;

    public SsaMethod(RopMethod ropMethod, int i, boolean z) {
        this.f11041h = i;
        this.f11042i = z;
        this.f11040g = ropMethod.m33909b().m33280s();
        this.f11037d = ropMethod.m33909b().m34033x();
        this.f11038e = this.f11037d;
    }

    /* renamed from: c */
    public ArrayList<SsaBasicBlock> m33492c() {
        return this.f11034a;
    }

    /* renamed from: d */
    public SsaBasicBlock m33490d() {
        return this.f11034a.get(this.f11035b);
    }

    /* renamed from: e */
    public int m33488e() {
        return this.f11035b;
    }

    /* renamed from: f */
    public SsaBasicBlock m33486f() {
        int i = this.f11036c;
        if (i < 0) {
            return null;
        }
        return this.f11034a.get(i);
    }

    /* renamed from: g */
    public int m33485g() {
        return this.f11036c;
    }

    /* renamed from: h */
    public int m33484h() {
        return this.f11041h;
    }

    /* renamed from: i */
    public int m33483i() {
        return this.f11037d;
    }

    /* renamed from: j */
    public ArrayList<SsaInsn>[] m33482j() {
        if (this.f11044k == null) {
            m33515a();
        }
        ArrayList<SsaInsn>[] arrayListArr = new ArrayList[this.f11037d];
        for (int i = 0; i < this.f11037d; i++) {
            arrayListArr[i] = new ArrayList<>(this.f11044k[i]);
        }
        return arrayListArr;
    }

    /* renamed from: k */
    public void m33481k() {
        if (this.f11036c < 0) {
            this.f11036c = this.f11034a.size();
            int i = this.f11036c;
            int i2 = this.f11040g;
            this.f11040g = i2 + 1;
            SsaBasicBlock ssaBasicBlock = new SsaBasicBlock(i, i2, this);
            this.f11034a.add(ssaBasicBlock);
            Iterator<SsaBasicBlock> it = this.f11034a.iterator();
            while (it.hasNext()) {
                it.next().m33568c(ssaBasicBlock);
            }
            if (ssaBasicBlock.m33560i().cardinality() == 0) {
                this.f11034a.remove(this.f11036c);
                this.f11036c = -1;
                this.f11040g--;
                return;
            }
            return;
        }
        throw new RuntimeException("must be called at most once");
    }

    /* renamed from: l */
    public SsaBasicBlock m33480l() {
        int size = this.f11034a.size();
        int i = this.f11040g;
        this.f11040g = i + 1;
        SsaBasicBlock ssaBasicBlock = new SsaBasicBlock(size, i, this);
        ssaBasicBlock.m33567d().add(m33507a(ssaBasicBlock));
        this.f11034a.add(ssaBasicBlock);
        return ssaBasicBlock;
    }

    /* renamed from: m */
    public int m33479m() {
        int i = this.f11037d;
        this.f11037d = i + 1;
        this.f11038e = this.f11037d;
        m33478n();
        return i;
    }

    /* renamed from: n */
    public void m33478n() {
        this.f11043j = null;
        this.f11044k = null;
        this.f11045l = null;
    }

    /* renamed from: o */
    public void m33477o() {
        this.f11039f = 0;
    }

    /* renamed from: p */
    public void m33476p() {
        this.f11046m = true;
        this.f11044k = null;
        this.f11043j = null;
    }

    /* renamed from: a */
    public static SsaMethod m33510a(RopMethod ropMethod, int i, boolean z) {
        SsaMethod ssaMethod = new SsaMethod(ropMethod, i, z);
        ssaMethod.m33511a(ropMethod);
        return ssaMethod;
    }

    /* renamed from: b */
    public static IntList m33496b(BasicBlockList basicBlockList, IntList intList) {
        IntList intList2 = new IntList(intList.size());
        int size = intList.size();
        for (int i = 0; i < size; i++) {
            intList2.m33300c(basicBlockList.m33284f(intList.get(i)));
        }
        return intList2;
    }

    /* renamed from: c */
    public SsaInsn m33491c(int i) {
        if (!this.f11046m) {
            SsaInsn[] ssaInsnArr = this.f11043j;
            if (ssaInsnArr != null) {
                return ssaInsnArr[i];
            }
            this.f11043j = new SsaInsn[m33483i()];
            m33506a(new SsaInsn.Visitor() { // from class: com.android.dx.ssa.SsaMethod.1
                @Override // com.android.p331dx.ssa.SsaInsn.Visitor
                /* renamed from: a */
                public void mo33413a(NormalSsaInsn normalSsaInsn) {
                    SsaMethod.this.f11043j[normalSsaInsn.m33522l().m33959j()] = normalSsaInsn;
                }

                @Override // com.android.p331dx.ssa.SsaInsn.Visitor
                /* renamed from: b */
                public void mo33410b(NormalSsaInsn normalSsaInsn) {
                    if (normalSsaInsn.m33522l() != null) {
                        SsaMethod.this.f11043j[normalSsaInsn.m33522l().m33959j()] = normalSsaInsn;
                    }
                }

                @Override // com.android.p331dx.ssa.SsaInsn.Visitor
                /* renamed from: a */
                public void mo33412a(PhiInsn phiInsn) {
                    SsaMethod.this.f11043j[phiInsn.m33522l().m33959j()] = phiInsn;
                }
            });
            return this.f11043j[i];
        }
        throw new RuntimeException("No def list in back mode");
    }

    /* renamed from: d */
    public List<SsaInsn> m33489d(int i) {
        if (this.f11045l == null) {
            m33515a();
        }
        return this.f11045l[i];
    }

    /* renamed from: e */
    public void m33487e(int i) {
        this.f11037d = i;
        this.f11038e = this.f11037d;
        m33478n();
    }

    /* renamed from: a */
    public static BitSet m33513a(BasicBlockList basicBlockList, IntList intList) {
        BitSet bitSet = new BitSet(basicBlockList.size());
        int size = intList.size();
        for (int i = 0; i < size; i++) {
            bitSet.set(basicBlockList.m33284f(intList.get(i)));
        }
        return bitSet;
    }

    /* renamed from: b */
    public int m33497b(int i) {
        int i2 = this.f11038e;
        int i3 = this.f11039f;
        int i4 = i2 + i3;
        this.f11039f = i3 + i;
        this.f11037d = Math.max(this.f11037d, i + i4);
        return i4;
    }

    /* renamed from: a */
    public final void m33511a(RopMethod ropMethod) {
        int size = ropMethod.m33909b().size();
        this.f11034a = new ArrayList<>(size + 2);
        for (int i = 0; i < size; i++) {
            this.f11034a.add(SsaBasicBlock.m33582a(ropMethod, i, this));
        }
        this.f11035b = this.f11034a.get(ropMethod.m33909b().m33284f(ropMethod.m33908c())).m33551r().m33570c();
        this.f11036c = -1;
    }

    /* renamed from: b */
    public BitSet m33498b() {
        int size = this.f11034a.size();
        BitSet bitSet = new BitSet(size);
        BitSet bitSet2 = new BitSet(size);
        bitSet.set(m33490d().m33570c());
        while (true) {
            int nextSetBit = bitSet.nextSetBit(0);
            if (nextSetBit == -1) {
                return bitSet2;
            }
            bitSet2.set(nextSetBit);
            bitSet.or(this.f11034a.get(nextSetBit).m33552q());
            bitSet.andNot(bitSet2);
        }
    }

    /* renamed from: b */
    public final void m33494b(SsaInsn ssaInsn, RegisterSpecList registerSpecList) {
        if (registerSpecList != null) {
            int size = registerSpecList.size();
            for (int i = 0; i < size; i++) {
                if (!this.f11044k[registerSpecList.get(i).m33959j()].remove(ssaInsn)) {
                    throw new RuntimeException("use not found");
                }
            }
        }
    }

    /* renamed from: a */
    public static SsaInsn m33507a(SsaBasicBlock ssaBasicBlock) {
        return new NormalSsaInsn(new PlainInsn(Rops.f10730s, SourcePosition.f10762a, (RegisterSpec) null, RegisterSpecList.f10535c), ssaBasicBlock);
    }

    /* renamed from: a */
    public int m33514a(int i) {
        if (i < 0) {
            return -1;
        }
        return this.f11034a.get(i).m33556m();
    }

    /* renamed from: b */
    public void m33495b(SsaInsn ssaInsn) {
        if (this.f11044k != null) {
            m33494b(ssaInsn, ssaInsn.mo33521m());
        }
        RegisterSpec l = ssaInsn.m33522l();
        SsaInsn[] ssaInsnArr = this.f11043j;
        if (ssaInsnArr != null && l != null) {
            ssaInsnArr[l.m33959j()] = null;
        }
    }

    /* renamed from: a */
    public void m33509a(RegisterMapper registerMapper) {
        Iterator<SsaBasicBlock> it = m33492c().iterator();
        while (it.hasNext()) {
            Iterator<SsaInsn> it2 = it.next().m33567d().iterator();
            while (it2.hasNext()) {
                it2.next().m33530a(registerMapper);
            }
        }
        this.f11037d = registerMapper.mo33451a();
        this.f11038e = this.f11037d;
    }

    /* renamed from: a */
    public final void m33515a() {
        if (!this.f11046m) {
            this.f11044k = new ArrayList[this.f11037d];
            for (int i = 0; i < this.f11037d; i++) {
                this.f11044k[i] = new ArrayList<>();
            }
            m33506a(new SsaInsn.Visitor() { // from class: com.android.dx.ssa.SsaMethod.2
                @Override // com.android.p331dx.ssa.SsaInsn.Visitor
                /* renamed from: a */
                public void mo33413a(NormalSsaInsn normalSsaInsn) {
                    m33475a((SsaInsn) normalSsaInsn);
                }

                @Override // com.android.p331dx.ssa.SsaInsn.Visitor
                /* renamed from: b */
                public void mo33410b(NormalSsaInsn normalSsaInsn) {
                    m33475a((SsaInsn) normalSsaInsn);
                }

                @Override // com.android.p331dx.ssa.SsaInsn.Visitor
                /* renamed from: a */
                public void mo33412a(PhiInsn phiInsn) {
                    m33475a((SsaInsn) phiInsn);
                }

                /* renamed from: a */
                public final void m33475a(SsaInsn ssaInsn) {
                    RegisterSpecList m = ssaInsn.mo33521m();
                    int size = m.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        SsaMethod.this.f11044k[m.get(i2).m33959j()].add(ssaInsn);
                    }
                }
            });
            this.f11045l = new List[this.f11037d];
            for (int i2 = 0; i2 < this.f11037d; i2++) {
                this.f11045l[i2] = Collections.unmodifiableList(this.f11044k[i2]);
            }
            return;
        }
        throw new RuntimeException("No use list in back mode");
    }

    /* renamed from: a */
    public void m33503a(SsaInsn ssaInsn, RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        if (this.f11044k != null) {
            if (registerSpec != null) {
                this.f11044k[registerSpec.m33959j()].remove(ssaInsn);
            }
            int j = registerSpec2.m33959j();
            ArrayList<SsaInsn>[] arrayListArr = this.f11044k;
            if (arrayListArr.length <= j) {
                this.f11044k = null;
            } else {
                arrayListArr[j].add(ssaInsn);
            }
        }
    }

    /* renamed from: a */
    public void m33502a(SsaInsn ssaInsn, RegisterSpecList registerSpecList) {
        if (this.f11044k != null) {
            if (registerSpecList != null) {
                m33494b(ssaInsn, registerSpecList);
            }
            RegisterSpecList m = ssaInsn.mo33521m();
            int size = m.size();
            for (int i = 0; i < size; i++) {
                this.f11044k[m.get(i).m33959j()].add(ssaInsn);
            }
        }
    }

    /* renamed from: a */
    public void m33505a(SsaInsn ssaInsn) {
        m33502a(ssaInsn, (RegisterSpecList) null);
        m33504a(ssaInsn, (RegisterSpec) null);
    }

    /* renamed from: a */
    public void m33504a(SsaInsn ssaInsn, RegisterSpec registerSpec) {
        if (this.f11043j != null) {
            if (registerSpec != null) {
                this.f11043j[registerSpec.m33959j()] = null;
            }
            RegisterSpec l = ssaInsn.m33522l();
            if (l != null) {
                int j = l.m33959j();
                SsaInsn[] ssaInsnArr = this.f11043j;
                if (ssaInsnArr[j] == null) {
                    ssaInsnArr[l.m33959j()] = ssaInsn;
                    return;
                }
                throw new RuntimeException("Duplicate add of insn");
            }
        }
    }

    /* renamed from: a */
    public boolean m33512a(RegisterSpec registerSpec) {
        SsaInsn c = m33491c(registerSpec.m33959j());
        if (c == null) {
            return false;
        }
        if (c.mo33525i() != null) {
            return true;
        }
        for (SsaInsn ssaInsn : m33489d(registerSpec.m33959j())) {
            Insn k = ssaInsn.mo33523k();
            if (k != null && k.m34020j().m33916d() == 54) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m33506a(SsaInsn.Visitor visitor) {
        Iterator<SsaBasicBlock> it = this.f11034a.iterator();
        while (it.hasNext()) {
            it.next().m33579a(visitor);
        }
    }

    /* renamed from: a */
    public void m33499a(boolean z, SsaBasicBlock.Visitor visitor) {
        BitSet bitSet = new BitSet(this.f11034a.size());
        Stack stack = new Stack();
        SsaBasicBlock f = z ? m33486f() : m33490d();
        if (f != null) {
            stack.add(null);
            stack.add(f);
            while (stack.size() > 0) {
                SsaBasicBlock ssaBasicBlock = (SsaBasicBlock) stack.pop();
                SsaBasicBlock ssaBasicBlock2 = (SsaBasicBlock) stack.pop();
                if (!bitSet.get(ssaBasicBlock.m33570c())) {
                    BitSet i = z ? ssaBasicBlock.m33560i() : ssaBasicBlock.m33552q();
                    for (int nextSetBit = i.nextSetBit(0); nextSetBit >= 0; nextSetBit = i.nextSetBit(nextSetBit + 1)) {
                        stack.add(ssaBasicBlock);
                        stack.add(this.f11034a.get(nextSetBit));
                    }
                    bitSet.set(ssaBasicBlock.m33570c());
                    visitor.mo33378a(ssaBasicBlock, ssaBasicBlock2);
                }
            }
        }
    }

    /* renamed from: a */
    public void m33508a(SsaBasicBlock.Visitor visitor) {
        BitSet bitSet = new BitSet(m33492c().size());
        Stack stack = new Stack();
        stack.add(m33490d());
        while (stack.size() > 0) {
            SsaBasicBlock ssaBasicBlock = (SsaBasicBlock) stack.pop();
            ArrayList<SsaBasicBlock> b = ssaBasicBlock.m33576b();
            if (!bitSet.get(ssaBasicBlock.m33570c())) {
                for (int size = b.size() - 1; size >= 0; size--) {
                    stack.add(b.get(size));
                }
                bitSet.set(ssaBasicBlock.m33570c());
                visitor.mo33378a(ssaBasicBlock, null);
            }
        }
    }

    /* renamed from: a */
    public void m33500a(Set<SsaInsn> set) {
        for (SsaInsn ssaInsn : set) {
            SsaBasicBlock h = ssaInsn.m33526h();
            ArrayList<SsaInsn> d = h.m33567d();
            int size = d.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                SsaInsn ssaInsn2 = d.get(size);
                if (ssaInsn == ssaInsn2) {
                    m33495b(ssaInsn2);
                    d.remove(size);
                    break;
                }
                size--;
            }
            int size2 = d.size();
            SsaInsn ssaInsn3 = size2 == 0 ? null : d.get(size2 - 1);
            if (h != m33486f() && (size2 == 0 || ssaInsn3.mo33523k() == null || ssaInsn3.mo33523k().m34020j().m33918b() == 1)) {
                d.add(SsaInsn.m33533a(new PlainInsn(Rops.f10730s, SourcePosition.f10762a, (RegisterSpec) null, RegisterSpecList.f10535c), h));
                BitSet q = h.m33552q();
                for (int nextSetBit = q.nextSetBit(0); nextSetBit >= 0; nextSetBit = q.nextSetBit(nextSetBit + 1)) {
                    if (nextSetBit != h.m33558k()) {
                        h.m33566d(nextSetBit);
                    }
                }
            }
        }
    }
}
