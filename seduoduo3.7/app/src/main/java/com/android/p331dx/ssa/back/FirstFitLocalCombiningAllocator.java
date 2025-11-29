package com.android.p331dx.ssa.back;

import com.android.p331dx.rop.code.CstInsn;
import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.ssa.InterferenceRegisterMapper;
import com.android.p331dx.ssa.NormalSsaInsn;
import com.android.p331dx.ssa.Optimizer;
import com.android.p331dx.ssa.PhiInsn;
import com.android.p331dx.ssa.RegisterMapper;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.ssa.SsaMethod;
import com.android.p331dx.util.IntIterator;
import com.android.p331dx.util.IntSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.android.dx.ssa.back.FirstFitLocalCombiningAllocator */
/* loaded from: classes.dex */
public class FirstFitLocalCombiningAllocator extends RegisterAllocator {

    /* renamed from: c */
    public final Map<LocalItem, ArrayList<RegisterSpec>> f11058c = new TreeMap();

    /* renamed from: d */
    public final ArrayList<NormalSsaInsn> f11059d = new ArrayList<>();

    /* renamed from: e */
    public final ArrayList<NormalSsaInsn> f11060e = new ArrayList<>();

    /* renamed from: f */
    public final ArrayList<PhiInsn> f11061f = new ArrayList<>();

    /* renamed from: g */
    public final BitSet f11062g;

    /* renamed from: h */
    public final InterferenceRegisterMapper f11063h;

    /* renamed from: i */
    public final int f11064i;

    /* renamed from: j */
    public final BitSet f11065j;

    /* renamed from: k */
    public final BitSet f11066k;

    /* renamed from: l */
    public final boolean f11067l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.back.FirstFitLocalCombiningAllocator$Alignment */
    /* loaded from: classes.dex */
    public enum Alignment {
        EVEN { // from class: com.android.dx.ssa.back.FirstFitLocalCombiningAllocator.Alignment.1
            @Override // com.android.p331dx.ssa.back.FirstFitLocalCombiningAllocator.Alignment
            /* renamed from: a */
            public int mo33409a(BitSet bitSet, int i) {
                int nextClearBit = bitSet.nextClearBit(i);
                while (!FirstFitLocalCombiningAllocator.m33418f(nextClearBit)) {
                    nextClearBit = bitSet.nextClearBit(nextClearBit + 1);
                }
                return nextClearBit;
            }
        },
        ODD { // from class: com.android.dx.ssa.back.FirstFitLocalCombiningAllocator.Alignment.2
            @Override // com.android.p331dx.ssa.back.FirstFitLocalCombiningAllocator.Alignment
            /* renamed from: a */
            public int mo33409a(BitSet bitSet, int i) {
                int nextClearBit = bitSet.nextClearBit(i);
                while (FirstFitLocalCombiningAllocator.m33418f(nextClearBit)) {
                    nextClearBit = bitSet.nextClearBit(nextClearBit + 1);
                }
                return nextClearBit;
            }
        },
        UNSPECIFIED { // from class: com.android.dx.ssa.back.FirstFitLocalCombiningAllocator.Alignment.3
            @Override // com.android.p331dx.ssa.back.FirstFitLocalCombiningAllocator.Alignment
            /* renamed from: a */
            public int mo33409a(BitSet bitSet, int i) {
                return bitSet.nextClearBit(i);
            }
        };

        /* renamed from: a */
        public abstract int mo33409a(BitSet bitSet, int i);
    }

    public FirstFitLocalCombiningAllocator(SsaMethod ssaMethod, InterferenceGraph interferenceGraph, boolean z) {
        super(ssaMethod, interferenceGraph);
        this.f11062g = new BitSet(ssaMethod.m33483i());
        this.f11063h = new InterferenceRegisterMapper(interferenceGraph, ssaMethod.m33483i());
        this.f11067l = z;
        this.f11064i = ssaMethod.m33484h();
        this.f11065j = new BitSet(this.f11064i * 2);
        this.f11065j.set(0, this.f11064i);
        this.f11066k = new BitSet(this.f11064i * 2);
    }

    /* renamed from: f */
    public static boolean m33418f(int i) {
        return (i & 1) == 0;
    }

    /* renamed from: e */
    public final int m33421e(int i) {
        Rop j;
        SsaInsn c = this.f11093a.m33491c(i);
        if (c == null || (j = c.mo33524j()) == null || j.m33916d() != 3) {
            return -1;
        }
        return ((CstInteger) ((CstInsn) c.mo33523k()).m34029o()).m33816r();
    }

    /* renamed from: f */
    public final void m33419f() {
        for (ArrayList<RegisterSpec> arrayList : this.f11058c.values()) {
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            int i3 = -1;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                RegisterSpec registerSpec = arrayList.get(i2);
                int e = m33421e(registerSpec.m33959j());
                if (e >= 0) {
                    i = registerSpec.m33980a();
                    m33445a(registerSpec, e);
                    i3 = e;
                    break;
                }
                i2++;
                i3 = e;
            }
            if (i3 >= 0) {
                m33437a(arrayList, i3, i, true);
            }
        }
    }

    /* renamed from: g */
    public final void m33417g() {
        RegisterSpec a;
        int i = this.f11093a.m33483i();
        for (int i2 = 0; i2 < i; i2++) {
            if (!this.f11062g.get(i2) && (a = m33390a(i2)) != null) {
                int a2 = a.m33980a();
                int a3 = m33448a(this.f11064i, a2);
                while (!m33433b(a, a3)) {
                    a3 = m33448a(a3 + 1, a2);
                }
                m33445a(a, a3);
            }
        }
    }

    /* renamed from: h */
    public final void m33416h() {
        Iterator<PhiInsn> it = this.f11061f.iterator();
        while (it.hasNext()) {
            m33441a(it.next());
        }
    }

    /* renamed from: i */
    public final void m33415i() {
        int i = this.f11093a.m33483i();
        for (int i2 = 0; i2 < i; i2++) {
            if (!this.f11062g.get(i2)) {
                int e = m33421e(i2);
                RegisterSpec a = m33390a(i2);
                if (e >= 0) {
                    m33445a(a, e);
                }
            }
        }
    }

    /* renamed from: j */
    public boolean m33414j() {
        return true;
    }

    /* renamed from: a */
    public RegisterMapper m33449a() {
        m33436b();
        m33419f();
        m33415i();
        m33426d();
        m33422e();
        m33430c();
        m33416h();
        m33417g();
        return this.f11063h;
    }

    /* renamed from: c */
    public final void m33428c(int i, int i2) {
        this.f11065j.set(i, i2 + i, true);
    }

    /* renamed from: d */
    public final boolean m33424d(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            if (this.f11065j.get(i3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final int m33434b(int i, int i2) {
        Alignment c = m33429c(i2);
        int a = c.mo33409a(this.f11066k, i);
        while (true) {
            int i3 = 1;
            while (i3 < i2 && !this.f11066k.get(a + i3)) {
                i3++;
            }
            if (i3 == i2) {
                return a;
            }
            a = c.mo33409a(this.f11066k, a + i3);
        }
    }

    /* renamed from: c */
    public final Alignment m33429c(int i) {
        Alignment alignment = Alignment.UNSPECIFIED;
        if (i != 2) {
            return alignment;
        }
        if (m33418f(this.f11064i)) {
            return Alignment.EVEN;
        }
        return Alignment.ODD;
    }

    /* renamed from: d */
    public final void m33426d() {
        Iterator<NormalSsaInsn> it = this.f11060e.iterator();
        while (it.hasNext()) {
            m33443a(it.next());
        }
    }

    /* renamed from: d */
    public final LocalItem m33425d(int i) {
        for (Map.Entry<LocalItem, ArrayList<RegisterSpec>> entry : this.f11058c.entrySet()) {
            Iterator<RegisterSpec> it = entry.getValue().iterator();
            while (it.hasNext()) {
                if (it.next().m33959j() == i) {
                    return entry.getKey();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.back.FirstFitLocalCombiningAllocator$Multiset */
    /* loaded from: classes.dex */
    public static class Multiset {

        /* renamed from: a */
        public final int[] f11072a;

        /* renamed from: b */
        public final int[] f11073b;

        /* renamed from: c */
        public int f11074c = 0;

        public Multiset(int i) {
            this.f11072a = new int[i];
            this.f11073b = new int[i];
        }

        /* renamed from: a */
        public void m33407a(int i) {
            int i2 = 0;
            while (true) {
                int i3 = this.f11074c;
                if (i2 >= i3) {
                    this.f11072a[i3] = i;
                    this.f11073b[i3] = 1;
                    this.f11074c = i3 + 1;
                    return;
                } else if (this.f11072a[i2] == i) {
                    int[] iArr = this.f11073b;
                    iArr[i2] = iArr[i2] + 1;
                    return;
                } else {
                    i2++;
                }
            }
        }

        /* renamed from: b */
        public int m33406b() {
            return this.f11074c;
        }

        /* renamed from: a */
        public int m33408a() {
            int i = -1;
            int i2 = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < this.f11074c; i4++) {
                int[] iArr = this.f11073b;
                if (i3 < iArr[i4]) {
                    i2 = this.f11072a[i4];
                    i3 = iArr[i4];
                    i = i4;
                }
            }
            this.f11073b[i] = 0;
            return i2;
        }
    }

    /* renamed from: e */
    public final void m33422e() {
        for (ArrayList<RegisterSpec> arrayList : this.f11058c.values()) {
            int i = this.f11064i;
            boolean z = false;
            do {
                int size = arrayList.size();
                int i2 = 1;
                for (int i3 = 0; i3 < size; i3++) {
                    RegisterSpec registerSpec = arrayList.get(i3);
                    int a = registerSpec.m33980a();
                    if (!this.f11062g.get(registerSpec.m33959j()) && a > i2) {
                        i2 = a;
                    }
                }
                int b = m33434b(i, i2);
                if (m33438a(arrayList, b)) {
                    z = m33437a(arrayList, b, i2, true);
                }
                i = b + 1;
            } while (!z);
        }
    }

    /* renamed from: b */
    public final boolean m33433b(RegisterSpec registerSpec, int i) {
        return !m33420e(i, registerSpec.m33980a()) && !this.f11063h.m33657a(registerSpec, i);
    }

    /* renamed from: c */
    public final void m33430c() {
        Iterator<NormalSsaInsn> it = this.f11059d.iterator();
        while (it.hasNext()) {
            NormalSsaInsn next = it.next();
            RegisterSpec l = next.m33522l();
            int j = l.m33959j();
            BitSet i = next.m33526h().m33560i();
            boolean z = true;
            if (i.cardinality() == 1) {
                ArrayList<SsaInsn> d = this.f11093a.m33492c().get(i.nextSetBit(0)).m33567d();
                SsaInsn ssaInsn = d.get(d.size() - 1);
                if (ssaInsn.mo33524j().m33916d() == 43) {
                    RegisterSpec registerSpec = ssaInsn.mo33521m().get(0);
                    int j2 = registerSpec.m33959j();
                    int a = registerSpec.m33980a();
                    boolean z2 = this.f11062g.get(j);
                    boolean z3 = this.f11062g.get(j2);
                    if ((!z3) && z2) {
                        z3 = m33444a(registerSpec, this.f11063h.m33703a(j), a);
                    }
                    if ((!z2) && z3) {
                        z2 = m33444a(l, this.f11063h.m33703a(j2), a);
                    }
                    if (!z2 || !z3) {
                        int a2 = m33448a(this.f11064i, a);
                        ArrayList<RegisterSpec> arrayList = new ArrayList<>(2);
                        arrayList.add(l);
                        arrayList.add(registerSpec);
                        while (!m33437a(arrayList, a2, a, false)) {
                            a2 = m33448a(a2 + 1, a);
                        }
                    }
                    if (ssaInsn.mo33523k().mo33848b().size() == 0) {
                        z = false;
                    }
                    int a3 = this.f11063h.m33703a(j);
                    if (a3 != this.f11063h.m33703a(j2) && !z) {
                        ((NormalSsaInsn) ssaInsn).m33632a(0, m33389a(ssaInsn, registerSpec));
                        m33445a(ssaInsn.mo33521m().get(0), a3);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m33436b() {
        this.f11093a.m33506a(new SsaInsn.Visitor() { // from class: com.android.dx.ssa.back.FirstFitLocalCombiningAllocator.1
            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: a */
            public void mo33413a(NormalSsaInsn normalSsaInsn) {
                m33411a((SsaInsn) normalSsaInsn);
            }

            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: b */
            public void mo33410b(NormalSsaInsn normalSsaInsn) {
                m33411a((SsaInsn) normalSsaInsn);
            }

            @Override // com.android.p331dx.ssa.SsaInsn.Visitor
            /* renamed from: a */
            public void mo33412a(PhiInsn phiInsn) {
                m33411a((SsaInsn) phiInsn);
            }

            /* renamed from: a */
            public final void m33411a(SsaInsn ssaInsn) {
                RegisterSpec i = ssaInsn.mo33525i();
                if (i != null) {
                    LocalItem h = i.m33961h();
                    ArrayList arrayList = (ArrayList) FirstFitLocalCombiningAllocator.this.f11058c.get(h);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        FirstFitLocalCombiningAllocator.this.f11058c.put(h, arrayList);
                    }
                    arrayList.add(i);
                }
                if (ssaInsn instanceof NormalSsaInsn) {
                    if (ssaInsn.mo33524j().m33916d() == 56) {
                        FirstFitLocalCombiningAllocator.this.f11059d.add((NormalSsaInsn) ssaInsn);
                    } else if (Optimizer.m33629a().mo33844a(ssaInsn.mo33523k().m34020j(), ssaInsn.mo33521m())) {
                        FirstFitLocalCombiningAllocator.this.f11060e.add((NormalSsaInsn) ssaInsn);
                    }
                } else if (ssaInsn instanceof PhiInsn) {
                    FirstFitLocalCombiningAllocator.this.f11061f.add((PhiInsn) ssaInsn);
                }
            }
        });
    }

    /* renamed from: a */
    public final boolean m33437a(ArrayList<RegisterSpec> arrayList, int i, int i2, boolean z) {
        Iterator<RegisterSpec> it = arrayList.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            RegisterSpec next = it.next();
            if (!this.f11062g.get(next.m33959j())) {
                boolean a = m33444a(next, i, i2);
                z2 = !a || z2;
                if (a && z) {
                    m33428c(i, next.m33980a());
                }
            }
        }
        return !z2;
    }

    /* renamed from: b */
    public final int m33432b(NormalSsaInsn normalSsaInsn) {
        int a;
        BitSet bitSet;
        int a2;
        RegisterSpecList m = normalSsaInsn.mo33521m();
        int size = m.size();
        int[] iArr = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = m.get(i2).m33980a();
            i += iArr[i2];
        }
        BitSet bitSet2 = null;
        int i3 = 0;
        int i4 = Integer.MIN_VALUE;
        int i5 = -1;
        for (int i6 = 0; i6 < size; i6++) {
            int j = m.get(i6).m33959j();
            if (i6 != 0) {
                i3 -= iArr[i6 - 1];
            }
            if (this.f11062g.get(j) && (a = this.f11063h.m33703a(j) + i3) >= 0 && !m33420e(a, i) && (a2 = m33446a(a, normalSsaInsn, iArr, (bitSet = new BitSet(size)))) >= 0) {
                int cardinality = a2 - bitSet.cardinality();
                if (cardinality > i4) {
                    i5 = a;
                    bitSet2 = bitSet;
                } else {
                    cardinality = i4;
                }
                if (a2 == i) {
                    break;
                }
                i4 = cardinality;
            }
        }
        if (i5 == -1) {
            bitSet2 = new BitSet(size);
            i5 = m33442a(normalSsaInsn, i, iArr, bitSet2);
        }
        for (int nextSetBit = bitSet2.nextSetBit(0); nextSetBit >= 0; nextSetBit = bitSet2.nextSetBit(nextSetBit + 1)) {
            normalSsaInsn.m33632a(nextSetBit, m33389a(normalSsaInsn, m.get(nextSetBit)));
        }
        return i5;
    }

    /* renamed from: a */
    public final boolean m33444a(RegisterSpec registerSpec, int i, int i2) {
        if (registerSpec.m33980a() > i2 || this.f11062g.get(registerSpec.m33959j()) || !m33433b(registerSpec, i)) {
            return false;
        }
        m33445a(registerSpec, i);
        return true;
    }

    /* renamed from: e */
    public final boolean m33420e(int i, int i2) {
        int i3 = this.f11064i;
        return i < i3 && i + i2 > i3;
    }

    /* renamed from: a */
    public final int m33448a(int i, int i2) {
        return m33447a(i, i2, m33429c(i2));
    }

    /* renamed from: a */
    public final int m33447a(int i, int i2, Alignment alignment) {
        int a = alignment.mo33409a(this.f11065j, i);
        while (true) {
            int i3 = 1;
            while (i3 < i2 && !this.f11065j.get(a + i3)) {
                i3++;
            }
            if (i3 == i2) {
                return a;
            }
            a = alignment.mo33409a(this.f11065j, a + i3);
        }
    }

    /* renamed from: a */
    public final boolean m33438a(ArrayList<RegisterSpec> arrayList, int i) {
        Iterator<RegisterSpec> it = arrayList.iterator();
        while (it.hasNext()) {
            RegisterSpec next = it.next();
            if (!this.f11062g.get(next.m33959j()) && !m33433b(next, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m33445a(RegisterSpec registerSpec, int i) {
        int j = registerSpec.m33959j();
        if (this.f11062g.get(j) || !m33433b(registerSpec, i)) {
            throw new RuntimeException("attempt to add invalid register mapping");
        }
        int a = registerSpec.m33980a();
        this.f11063h.mo33658a(registerSpec.m33959j(), i, a);
        this.f11062g.set(j);
        this.f11066k.set(i, a + i);
    }

    /* renamed from: a */
    public final void m33443a(NormalSsaInsn normalSsaInsn) {
        int b = m33432b(normalSsaInsn);
        RegisterSpecList m = normalSsaInsn.mo33521m();
        int size = m.size();
        int i = b;
        for (int i2 = 0; i2 < size; i2++) {
            RegisterSpec registerSpec = m.get(i2);
            int j = registerSpec.m33959j();
            int a = registerSpec.m33980a();
            i += a;
            if (!this.f11062g.get(j)) {
                LocalItem d = m33425d(j);
                m33445a(registerSpec, i);
                if (d != null) {
                    m33428c(i, a);
                    ArrayList<RegisterSpec> arrayList = this.f11058c.get(d);
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        RegisterSpec registerSpec2 = arrayList.get(i3);
                        if (-1 == m.m33939f(registerSpec2.m33959j())) {
                            m33444a(registerSpec2, i, a);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final int m33442a(NormalSsaInsn normalSsaInsn, int i, int[] iArr, BitSet bitSet) {
        Alignment alignment = Alignment.UNSPECIFIED;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            if (i5 == 2) {
                if (m33418f(i4)) {
                    i3++;
                } else {
                    i2++;
                }
                i4 += 2;
            } else {
                i4++;
            }
        }
        if (i2 > i3) {
            if (m33418f(this.f11064i)) {
                alignment = Alignment.ODD;
            } else {
                alignment = Alignment.EVEN;
            }
        } else if (i3 > 0) {
            if (m33418f(this.f11064i)) {
                alignment = Alignment.EVEN;
            } else {
                alignment = Alignment.ODD;
            }
        }
        int i6 = this.f11064i;
        while (true) {
            int a = m33447a(i6, i, alignment);
            if (m33446a(a, normalSsaInsn, iArr, bitSet) >= 0) {
                return a;
            }
            i6 = a + 1;
            bitSet.clear();
        }
    }

    /* renamed from: a */
    public final int m33446a(int i, NormalSsaInsn normalSsaInsn, int[] iArr, BitSet bitSet) {
        RegisterSpecList m = normalSsaInsn.mo33521m();
        int size = m.size();
        RegisterSpecList a = m33439a(normalSsaInsn.m33526h().m33563f());
        BitSet bitSet2 = new BitSet(this.f11093a.m33483i());
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RegisterSpec registerSpec = m.get(i3);
            int j = registerSpec.m33959j();
            int i4 = iArr[i3];
            if (i3 != 0) {
                i += iArr[i3 - 1];
            }
            if (!this.f11062g.get(j) || this.f11063h.m33703a(j) != i) {
                if (m33424d(i, i4)) {
                    return -1;
                }
                if (this.f11062g.get(j) || !m33433b(registerSpec, i) || bitSet2.get(j)) {
                    if (this.f11063h.m33656a(a, i, i4) || this.f11063h.m33656a(m, i, i4)) {
                        return -1;
                    }
                    bitSet.set(i3);
                    bitSet2.set(j);
                }
            }
            i2 += i4;
            bitSet2.set(j);
        }
        return i2;
    }

    /* renamed from: a */
    public RegisterSpecList m33439a(IntSet intSet) {
        RegisterSpecList registerSpecList = new RegisterSpecList(intSet.mo33278a());
        IntIterator it = intSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            registerSpecList.m33948a(i, m33390a(it.next()));
        }
        return registerSpecList;
    }

    /* renamed from: a */
    public final void m33441a(PhiInsn phiInsn) {
        RegisterSpec l = phiInsn.m33522l();
        int j = l.m33959j();
        int a = l.m33980a();
        RegisterSpecList m = phiInsn.mo33521m();
        int size = m.size();
        ArrayList<RegisterSpec> arrayList = new ArrayList<>();
        Multiset multiset = new Multiset(size + 1);
        if (this.f11062g.get(j)) {
            multiset.m33407a(this.f11063h.m33703a(j));
        } else {
            arrayList.add(l);
        }
        for (int i = 0; i < size; i++) {
            RegisterSpec l2 = this.f11093a.m33491c(m.get(i).m33959j()).m33522l();
            int j2 = l2.m33959j();
            if (this.f11062g.get(j2)) {
                multiset.m33407a(this.f11063h.m33703a(j2));
            } else {
                arrayList.add(l2);
            }
        }
        for (int i2 = 0; i2 < multiset.m33406b(); i2++) {
            m33437a(arrayList, multiset.m33408a(), a, false);
        }
        int a2 = m33448a(this.f11064i, a);
        while (!m33437a(arrayList, a2, a, false)) {
            a2 = m33448a(a2 + 1, a);
        }
    }
}
