package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecSet;
import com.android.p331dx.util.MutabilityControl;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.android.dx.ssa.LocalVariableInfo */
/* loaded from: classes.dex */
public class LocalVariableInfo extends MutabilityControl {

    /* renamed from: b */
    public final int f10982b;

    /* renamed from: c */
    public final RegisterSpecSet f10983c;

    /* renamed from: d */
    public final RegisterSpecSet[] f10984d;

    /* renamed from: e */
    public final HashMap<SsaInsn, RegisterSpec> f10985e;

    public LocalVariableInfo(SsaMethod ssaMethod) {
        if (ssaMethod != null) {
            ArrayList<SsaBasicBlock> c = ssaMethod.m33492c();
            this.f10982b = ssaMethod.m33483i();
            this.f10983c = new RegisterSpecSet(this.f10982b);
            this.f10984d = new RegisterSpecSet[c.size()];
            this.f10985e = new HashMap<>();
            this.f10983c.mo33273j();
            return;
        }
        throw new NullPointerException("method == null");
    }

    /* renamed from: a */
    public boolean m33643a(int i, RegisterSpecSet registerSpecSet) {
        RegisterSpecSet d = m33639d(i);
        if (d == null) {
            m33641b(i, registerSpecSet);
            return true;
        }
        RegisterSpecSet r = d.m33920r();
        r.m33926a(registerSpecSet, true);
        if (d.equals(r)) {
            return false;
        }
        r.mo33273j();
        m33641b(i, r);
        return true;
    }

    /* renamed from: b */
    public void m33641b(int i, RegisterSpecSet registerSpecSet) {
        m33272k();
        if (registerSpecSet != null) {
            try {
                this.f10984d[i] = registerSpecSet;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IllegalArgumentException("bogus index");
            }
        } else {
            throw new NullPointerException("specs == null");
        }
    }

    /* renamed from: c */
    public RegisterSpecSet m33640c(int i) {
        RegisterSpecSet d = m33639d(i);
        return d != null ? d : this.f10983c;
    }

    /* renamed from: d */
    public final RegisterSpecSet m33639d(int i) {
        try {
            return this.f10984d[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus index");
        }
    }

    /* renamed from: e */
    public RegisterSpecSet m33638e(int i) {
        RegisterSpecSet d = m33639d(i);
        return d != null ? d.m33920r() : new RegisterSpecSet(this.f10982b);
    }

    /* renamed from: a */
    public void m33642a(SsaInsn ssaInsn, RegisterSpec registerSpec) {
        m33272k();
        if (ssaInsn == null) {
            throw new NullPointerException("insn == null");
        } else if (registerSpec != null) {
            this.f10985e.put(ssaInsn, registerSpec);
        } else {
            throw new NullPointerException("spec == null");
        }
    }
}
