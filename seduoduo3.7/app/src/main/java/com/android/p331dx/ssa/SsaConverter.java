package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.ssa.DomFront;
import com.android.p331dx.util.IntIterator;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;

/* renamed from: com.android.dx.ssa.SsaConverter */
/* loaded from: classes.dex */
public class SsaConverter {
    /* renamed from: a */
    public static SsaMethod m33546a(RopMethod ropMethod, int i, boolean z) {
        SsaMethod a = SsaMethod.m33510a(ropMethod, i, z);
        m33543a(a);
        m33541a(a, LocalVariableExtractor.m33644a(a), 0);
        new SsaRenamer(a).run();
        a.m33481k();
        return a;
    }

    /* renamed from: b */
    public static SsaMethod m33540b(RopMethod ropMethod, int i, boolean z) {
        SsaMethod a = SsaMethod.m33510a(ropMethod, i, z);
        m33543a(a);
        return a;
    }

    /* renamed from: c */
    public static SsaMethod m33538c(RopMethod ropMethod, int i, boolean z) {
        SsaMethod a = SsaMethod.m33510a(ropMethod, i, z);
        m33543a(a);
        m33541a(a, LocalVariableExtractor.m33644a(a), 0);
        return a;
    }

    /* renamed from: d */
    public static void m33536d(SsaMethod ssaMethod) {
        ArrayList<SsaBasicBlock> c = ssaMethod.m33492c();
        for (int size = c.size() - 1; size >= 0; size--) {
            SsaBasicBlock ssaBasicBlock = c.get(size);
            BitSet bitSet = (BitSet) ssaBasicBlock.m33552q().clone();
            for (int nextSetBit = bitSet.nextSetBit(0); nextSetBit >= 0; nextSetBit = bitSet.nextSetBit(nextSetBit + 1)) {
                SsaBasicBlock ssaBasicBlock2 = c.get(nextSetBit);
                if (m33544a(ssaBasicBlock, ssaBasicBlock2)) {
                    ssaBasicBlock.m33565d(ssaBasicBlock2);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m33539b(SsaMethod ssaMethod) {
        ArrayList<SsaBasicBlock> c = ssaMethod.m33492c();
        for (int size = c.size() - 1; size >= 0; size--) {
            SsaBasicBlock ssaBasicBlock = c.get(size);
            if (!ssaBasicBlock.m33550s() && ssaBasicBlock.m33560i().cardinality() > 1 && ssaBasicBlock.m33567d().get(0).mo33519o()) {
                BitSet bitSet = (BitSet) ssaBasicBlock.m33560i().clone();
                for (int nextSetBit = bitSet.nextSetBit(0); nextSetBit >= 0; nextSetBit = bitSet.nextSetBit(nextSetBit + 1)) {
                    c.get(nextSetBit).m33565d(ssaBasicBlock).m33567d().add(0, ssaBasicBlock.m33567d().get(0).clone());
                }
                ssaBasicBlock.m33567d().remove(0);
            }
        }
    }

    /* renamed from: c */
    public static void m33537c(SsaMethod ssaMethod) {
        ArrayList<SsaBasicBlock> c = ssaMethod.m33492c();
        for (int size = c.size() - 1; size >= 0; size--) {
            SsaBasicBlock ssaBasicBlock = c.get(size);
            if (m33545a(ssaBasicBlock)) {
                ssaBasicBlock.m33551r();
            }
        }
    }

    /* renamed from: a */
    public static void m33542a(SsaMethod ssaMethod, int i) {
        m33541a(ssaMethod, LocalVariableExtractor.m33644a(ssaMethod), i);
        new SsaRenamer(ssaMethod, i).run();
    }

    /* renamed from: a */
    public static void m33543a(SsaMethod ssaMethod) {
        m33537c(ssaMethod);
        m33539b(ssaMethod);
        m33536d(ssaMethod);
    }

    /* renamed from: a */
    public static boolean m33545a(SsaBasicBlock ssaBasicBlock) {
        return ssaBasicBlock.m33560i().cardinality() > 1 && ssaBasicBlock.m33552q().cardinality() > 1;
    }

    /* renamed from: a */
    public static boolean m33544a(SsaBasicBlock ssaBasicBlock, SsaBasicBlock ssaBasicBlock2) {
        ArrayList<SsaInsn> d = ssaBasicBlock.m33567d();
        SsaInsn ssaInsn = d.get(d.size() - 1);
        if (ssaBasicBlock.m33552q().cardinality() <= 1 || ssaBasicBlock2.m33560i().cardinality() <= 1) {
            return (ssaInsn.m33522l() != null || ssaInsn.mo33521m().size() > 0) && ssaBasicBlock2.m33560i().cardinality() > 1;
        }
        return true;
    }

    /* renamed from: a */
    public static void m33541a(SsaMethod ssaMethod, LocalVariableInfo localVariableInfo, int i) {
        ArrayList<SsaBasicBlock> c = ssaMethod.m33492c();
        int size = c.size();
        int i2 = ssaMethod.m33483i() - i;
        DomFront.DomInfo[] c2 = new DomFront(ssaMethod).m33688c();
        BitSet[] bitSetArr = new BitSet[i2];
        BitSet[] bitSetArr2 = new BitSet[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bitSetArr[i3] = new BitSet(size);
            bitSetArr2[i3] = new BitSet(size);
        }
        int size2 = c.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Iterator<SsaInsn> it = c.get(i4).m33567d().iterator();
            while (it.hasNext()) {
                RegisterSpec l = it.next().m33522l();
                if (l != null && l.m33959j() - i >= 0) {
                    bitSetArr[l.m33959j() - i].set(i4);
                }
            }
        }
        for (int i5 = 0; i5 < i2; i5++) {
            BitSet bitSet = (BitSet) bitSetArr[i5].clone();
            while (true) {
                int nextSetBit = bitSet.nextSetBit(0);
                if (nextSetBit >= 0) {
                    bitSet.clear(nextSetBit);
                    IntIterator it2 = c2[nextSetBit].f10944a.iterator();
                    while (it2.hasNext()) {
                        int next = it2.next();
                        if (!bitSetArr2[i5].get(next)) {
                            bitSetArr2[i5].set(next);
                            int i6 = i5 + i;
                            RegisterSpec registerSpec = localVariableInfo.m33640c(next).get(i6);
                            if (registerSpec == null) {
                                c.get(next).m33569c(i6);
                            } else {
                                c.get(next).m33584a(registerSpec);
                            }
                            if (!bitSetArr[i5].get(next)) {
                                bitSet.set(next);
                            }
                        }
                    }
                }
            }
        }
    }
}
