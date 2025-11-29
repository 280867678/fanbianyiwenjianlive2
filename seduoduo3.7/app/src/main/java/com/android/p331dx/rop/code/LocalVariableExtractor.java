package com.android.p331dx.rop.code;

import com.android.p331dx.util.Bits;
import com.android.p331dx.util.IntList;

/* renamed from: com.android.dx.rop.code.LocalVariableExtractor */
/* loaded from: classes.dex */
public final class LocalVariableExtractor {

    /* renamed from: a */
    public final RopMethod f10519a;

    /* renamed from: b */
    public final BasicBlockList f10520b;

    /* renamed from: c */
    public final LocalVariableInfo f10521c;

    /* renamed from: d */
    public final int[] f10522d;

    public LocalVariableExtractor(RopMethod ropMethod) {
        if (ropMethod != null) {
            BasicBlockList b = ropMethod.m33909b();
            int s = b.m33280s();
            this.f10519a = ropMethod;
            this.f10520b = b;
            this.f10521c = new LocalVariableInfo(ropMethod);
            this.f10522d = Bits.m33373a(s);
            return;
        }
        throw new NullPointerException("method == null");
    }

    /* renamed from: a */
    public static LocalVariableInfo m33993a(RopMethod ropMethod) {
        return new LocalVariableExtractor(ropMethod).m33995a();
    }

    /* renamed from: a */
    public final LocalVariableInfo m33995a() {
        int c = this.f10519a.m33908c();
        while (c >= 0) {
            Bits.m33370a(this.f10522d, c);
            m33994a(c);
            c = Bits.m33365b(this.f10522d, 0);
        }
        this.f10521c.mo33273j();
        return this.f10521c;
    }

    /* renamed from: a */
    public final void m33994a(int i) {
        RegisterSpecSet e = this.f10521c.m33985e(i);
        BasicBlock h = this.f10520b.m34037h(i);
        InsnList d = h.m34047d();
        int size = d.size();
        boolean z = h.m34042i() && d.m34006r().m34018l() != null;
        int i2 = size - 1;
        RegisterSpecSet registerSpecSet = e;
        for (int i3 = 0; i3 < size; i3++) {
            if (z && i3 == i2) {
                registerSpecSet.mo33273j();
                registerSpecSet = registerSpecSet.m33920r();
            }
            Insn insn = d.get(i3);
            RegisterSpec i4 = insn.m34021i();
            if (i4 == null) {
                RegisterSpec l = insn.m34018l();
                if (!(l == null || registerSpecSet.get(l.m33959j()) == null)) {
                    registerSpecSet.m33922d(registerSpecSet.get(l.m33959j()));
                }
            } else {
                RegisterSpec s = i4.m33954s();
                if (!s.equals(registerSpecSet.m33925b(s))) {
                    RegisterSpec a = registerSpecSet.m33929a(s.m33961h());
                    if (!(a == null || a.m33959j() == s.m33959j())) {
                        registerSpecSet.m33922d(a);
                    }
                    this.f10521c.m33989a(insn, s);
                    registerSpecSet.m33923c(s);
                }
            }
        }
        registerSpecSet.mo33273j();
        IntList h2 = h.m34043h();
        int size2 = h2.size();
        int f = h.m34045f();
        for (int i5 = 0; i5 < size2; i5++) {
            int i6 = h2.get(i5);
            if (this.f10521c.m33992a(i6, i6 == f ? registerSpecSet : e)) {
                Bits.m33362d(this.f10522d, i6);
            }
        }
    }
}
