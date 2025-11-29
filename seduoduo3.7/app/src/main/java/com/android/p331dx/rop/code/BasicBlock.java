package com.android.p331dx.rop.code;

import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import com.android.p331dx.util.LabeledItem;

/* renamed from: com.android.dx.rop.code.BasicBlock */
/* loaded from: classes.dex */
public final class BasicBlock implements LabeledItem {

    /* renamed from: a */
    public final int f10477a;

    /* renamed from: b */
    public final InsnList f10478b;

    /* renamed from: c */
    public final IntList f10479c;

    /* renamed from: d */
    public final int f10480d;

    /* renamed from: com.android.dx.rop.code.BasicBlock$Visitor */
    /* loaded from: classes.dex */
    public interface Visitor {
        /* renamed from: a */
        void mo34041a(BasicBlock basicBlock);
    }

    public BasicBlock(int i, InsnList insnList, IntList intList, int i2) {
        if (i >= 0) {
            try {
                insnList.m33271p();
                int size = insnList.size();
                if (size != 0) {
                    for (int i3 = size - 2; i3 >= 0; i3--) {
                        if (insnList.get(i3).m34020j().m33918b() != 1) {
                            throw new IllegalArgumentException("insns[" + i3 + "] is a branch or can throw");
                        }
                    }
                    if (insnList.get(size - 1).m34020j().m33918b() != 1) {
                        try {
                            intList.m33271p();
                            if (i2 < -1) {
                                throw new IllegalArgumentException("primarySuccessor < -1");
                            } else if (i2 < 0 || intList.m33297e(i2)) {
                                this.f10477a = i;
                                this.f10478b = insnList;
                                this.f10479c = intList;
                                this.f10480d = i2;
                            } else {
                                throw new IllegalArgumentException("primarySuccessor " + i2 + " not in successors " + intList);
                            }
                        } catch (NullPointerException unused) {
                            throw new NullPointerException("successors == null");
                        }
                    } else {
                        throw new IllegalArgumentException("insns does not end with a branch or throwing instruction");
                    }
                } else {
                    throw new IllegalArgumentException("insns.size() == 0");
                }
            } catch (NullPointerException unused2) {
                throw new NullPointerException("insns == null");
            }
        } else {
            throw new IllegalArgumentException("label < 0");
        }
    }

    @Override // com.android.p331dx.util.LabeledItem
    /* renamed from: a */
    public int mo33287a() {
        return this.f10477a;
    }

    /* renamed from: b */
    public boolean m34049b() {
        return this.f10478b.m34006r().m34025a();
    }

    /* renamed from: c */
    public Insn m34048c() {
        return this.f10478b.get(0);
    }

    /* renamed from: d */
    public InsnList m34047d() {
        return this.f10478b;
    }

    /* renamed from: e */
    public Insn m34046e() {
        return this.f10478b.m34006r();
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    /* renamed from: f */
    public int m34045f() {
        return this.f10480d;
    }

    /* renamed from: g */
    public int m34044g() {
        if (this.f10479c.size() == 2) {
            int i = this.f10479c.get(0);
            return i == this.f10480d ? this.f10479c.get(1) : i;
        }
        throw new UnsupportedOperationException("block doesn't have exactly two successors");
    }

    /* renamed from: h */
    public IntList m34043h() {
        return this.f10479c;
    }

    public int hashCode() {
        return System.identityHashCode(this);
    }

    /* renamed from: i */
    public boolean m34042i() {
        return this.f10478b.m34006r().mo33848b().size() != 0;
    }

    public String toString() {
        return '{' + Hex.m33308e(this.f10477a) + '}';
    }
}
