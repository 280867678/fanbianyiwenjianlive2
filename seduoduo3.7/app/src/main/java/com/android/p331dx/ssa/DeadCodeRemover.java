package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.ssa.SsaInsn;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.android.dx.ssa.DeadCodeRemover */
/* loaded from: classes.dex */
public class DeadCodeRemover {

    /* renamed from: a */
    public final SsaMethod f10936a;

    /* renamed from: b */
    public final int f10937b;

    /* renamed from: c */
    public final BitSet f10938c;

    /* renamed from: d */
    public final ArrayList<SsaInsn>[] f10939d;

    public DeadCodeRemover(SsaMethod ssaMethod) {
        this.f10936a = ssaMethod;
        this.f10937b = ssaMethod.m33483i();
        this.f10938c = new BitSet(this.f10937b);
        this.f10939d = this.f10936a.m33482j();
    }

    /* renamed from: b */
    public final void m33692b() {
        m33696a();
        HashSet hashSet = new HashSet();
        this.f10936a.m33506a(new NoSideEffectVisitor(this.f10938c));
        while (true) {
            int nextSetBit = this.f10938c.nextSetBit(0);
            if (nextSetBit >= 0) {
                this.f10938c.clear(nextSetBit);
                if (this.f10939d[nextSetBit].size() == 0 || m33695a(nextSetBit, null)) {
                    SsaInsn c = this.f10936a.m33491c(nextSetBit);
                    if (!hashSet.contains(c)) {
                        RegisterSpecList m = c.mo33521m();
                        int size = m.size();
                        for (int i = 0; i < size; i++) {
                            RegisterSpec registerSpec = m.get(i);
                            this.f10939d[registerSpec.m33959j()].remove(c);
                            if (!m33691b(this.f10936a.m33491c(registerSpec.m33959j()))) {
                                this.f10938c.set(registerSpec.m33959j());
                            }
                        }
                        hashSet.add(c);
                    }
                }
            } else {
                this.f10936a.m33500a(hashSet);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.DeadCodeRemover$NoSideEffectVisitor */
    /* loaded from: classes.dex */
    public static class NoSideEffectVisitor implements SsaInsn.Visitor {

        /* renamed from: a */
        public BitSet f10940a;

        public NoSideEffectVisitor(BitSet bitSet) {
            this.f10940a = bitSet;
        }

        @Override // com.android.p331dx.ssa.SsaInsn.Visitor
        /* renamed from: a */
        public void mo33413a(NormalSsaInsn normalSsaInsn) {
            if (!DeadCodeRemover.m33691b(normalSsaInsn)) {
                this.f10940a.set(normalSsaInsn.m33522l().m33959j());
            }
        }

        @Override // com.android.p331dx.ssa.SsaInsn.Visitor
        /* renamed from: b */
        public void mo33410b(NormalSsaInsn normalSsaInsn) {
            RegisterSpec l = normalSsaInsn.m33522l();
            if (!DeadCodeRemover.m33691b(normalSsaInsn) && l != null) {
                this.f10940a.set(l.m33959j());
            }
        }

        @Override // com.android.p331dx.ssa.SsaInsn.Visitor
        /* renamed from: a */
        public void mo33412a(PhiInsn phiInsn) {
            if (!DeadCodeRemover.m33691b(phiInsn)) {
                this.f10940a.set(phiInsn.m33522l().m33959j());
            }
        }
    }

    /* renamed from: a */
    public static void m33693a(SsaMethod ssaMethod) {
        new DeadCodeRemover(ssaMethod).m33692b();
    }

    /* renamed from: a */
    public final void m33696a() {
        HashSet hashSet = new HashSet();
        BitSet b = this.f10936a.m33498b();
        ArrayList<SsaBasicBlock> c = this.f10936a.m33492c();
        int i = 0;
        while (true) {
            int nextClearBit = b.nextClearBit(i);
            if (nextClearBit < c.size()) {
                SsaBasicBlock ssaBasicBlock = c.get(nextClearBit);
                i = nextClearBit + 1;
                for (int i2 = 0; i2 < ssaBasicBlock.m33567d().size(); i2++) {
                    SsaInsn ssaInsn = ssaBasicBlock.m33567d().get(i2);
                    RegisterSpecList m = ssaInsn.mo33521m();
                    int size = m.size();
                    if (size != 0) {
                        hashSet.add(ssaInsn);
                    }
                    for (int i3 = 0; i3 < size; i3++) {
                        this.f10939d[m.get(i3).m33959j()].remove(ssaInsn);
                    }
                    RegisterSpec l = ssaInsn.m33522l();
                    if (l != null) {
                        Iterator<SsaInsn> it = this.f10939d[l.m33959j()].iterator();
                        while (it.hasNext()) {
                            SsaInsn next = it.next();
                            if (next instanceof PhiInsn) {
                                ((PhiInsn) next).m33613b(l);
                            }
                        }
                    }
                }
            } else {
                this.f10936a.m33500a(hashSet);
                return;
            }
        }
    }

    /* renamed from: b */
    public static boolean m33691b(SsaInsn ssaInsn) {
        if (ssaInsn == null) {
            return true;
        }
        return ssaInsn.mo33520n();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m33695a(int r5, java.util.BitSet r6) {
        /*
            r4 = this;
            r0 = 1
            if (r6 == 0) goto La
            boolean r1 = r6.get(r5)
            if (r1 == 0) goto La
            return r0
        La:
            java.util.ArrayList<com.android.dx.ssa.SsaInsn>[] r1 = r4.f10939d
            r1 = r1[r5]
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            com.android.dx.ssa.SsaInsn r2 = (com.android.p331dx.ssa.SsaInsn) r2
            boolean r2 = m33691b(r2)
            if (r2 == 0) goto L12
            return r3
        L26:
            if (r6 != 0) goto L2f
            java.util.BitSet r6 = new java.util.BitSet
            int r1 = r4.f10937b
            r6.<init>(r1)
        L2f:
            r6.set(r5)
            java.util.ArrayList<com.android.dx.ssa.SsaInsn>[] r1 = r4.f10939d
            r5 = r1[r5]
            java.util.Iterator r5 = r5.iterator()
        L3a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L57
            java.lang.Object r1 = r5.next()
            com.android.dx.ssa.SsaInsn r1 = (com.android.p331dx.ssa.SsaInsn) r1
            com.android.dx.rop.code.RegisterSpec r1 = r1.m33522l()
            if (r1 == 0) goto L56
            int r1 = r1.m33959j()
            boolean r1 = r4.m33695a(r1, r6)
            if (r1 != 0) goto L3a
        L56:
            return r3
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.ssa.DeadCodeRemover.m33695a(int, java.util.BitSet):boolean");
    }
}
