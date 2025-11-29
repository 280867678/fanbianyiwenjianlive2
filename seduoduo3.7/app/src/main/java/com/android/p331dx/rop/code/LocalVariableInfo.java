package com.android.p331dx.rop.code;

import com.android.p331dx.util.MutabilityControl;
import java.util.HashMap;

/* renamed from: com.android.dx.rop.code.LocalVariableInfo */
/* loaded from: classes.dex */
public final class LocalVariableInfo extends MutabilityControl {

    /* renamed from: b */
    public final int f10523b;

    /* renamed from: c */
    public final RegisterSpecSet f10524c;

    /* renamed from: d */
    public final RegisterSpecSet[] f10525d;

    /* renamed from: e */
    public final HashMap<Insn, RegisterSpec> f10526e;

    public LocalVariableInfo(RopMethod ropMethod) {
        if (ropMethod != null) {
            BasicBlockList b = ropMethod.m33909b();
            int s = b.m33280s();
            this.f10523b = b.m34033x();
            this.f10524c = new RegisterSpecSet(this.f10523b);
            this.f10525d = new RegisterSpecSet[s];
            this.f10526e = new HashMap<>(b.m34035v());
            this.f10524c.mo33273j();
            return;
        }
        throw new NullPointerException("method == null");
    }

    /* renamed from: a */
    public boolean m33992a(int i, RegisterSpecSet registerSpecSet) {
        RegisterSpecSet d = m33986d(i);
        if (d == null) {
            m33988b(i, registerSpecSet);
            return true;
        }
        RegisterSpecSet r = d.m33920r();
        if (d.size() != 0) {
            r.m33926a(registerSpecSet, true);
        } else {
            r = registerSpecSet.m33920r();
        }
        if (d.equals(r)) {
            return false;
        }
        r.mo33273j();
        m33988b(i, r);
        return true;
    }

    /* renamed from: b */
    public void m33988b(int i, RegisterSpecSet registerSpecSet) {
        m33272k();
        if (registerSpecSet != null) {
            try {
                this.f10525d[i] = registerSpecSet;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IllegalArgumentException("bogus label");
            }
        } else {
            throw new NullPointerException("specs == null");
        }
    }

    /* renamed from: c */
    public RegisterSpecSet m33987c(int i) {
        RegisterSpecSet d = m33986d(i);
        return d != null ? d : this.f10524c;
    }

    /* renamed from: d */
    public final RegisterSpecSet m33986d(int i) {
        try {
            return this.f10525d[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus label");
        }
    }

    /* renamed from: e */
    public RegisterSpecSet m33985e(int i) {
        RegisterSpecSet d = m33986d(i);
        return d != null ? d.m33920r() : new RegisterSpecSet(this.f10523b);
    }

    /* renamed from: q */
    public int m33984q() {
        return this.f10526e.size();
    }

    /* renamed from: a */
    public RegisterSpecSet m33991a(BasicBlock basicBlock) {
        return m33987c(basicBlock.mo33287a());
    }

    /* renamed from: a */
    public void m33989a(Insn insn, RegisterSpec registerSpec) {
        m33272k();
        if (insn == null) {
            throw new NullPointerException("insn == null");
        } else if (registerSpec != null) {
            this.f10526e.put(insn, registerSpec);
        } else {
            throw new NullPointerException("spec == null");
        }
    }

    /* renamed from: a */
    public RegisterSpec m33990a(Insn insn) {
        return this.f10526e.get(insn);
    }
}
