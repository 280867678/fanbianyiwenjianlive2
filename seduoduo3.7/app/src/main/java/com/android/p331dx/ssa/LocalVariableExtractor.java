package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecSet;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;
import java.util.BitSet;

/* renamed from: com.android.dx.ssa.LocalVariableExtractor */
/* loaded from: classes.dex */
public class LocalVariableExtractor {

    /* renamed from: a */
    public final SsaMethod f10978a;

    /* renamed from: b */
    public final ArrayList<SsaBasicBlock> f10979b;

    /* renamed from: c */
    public final LocalVariableInfo f10980c;

    /* renamed from: d */
    public final BitSet f10981d;

    public LocalVariableExtractor(SsaMethod ssaMethod) {
        if (ssaMethod != null) {
            ArrayList<SsaBasicBlock> c = ssaMethod.m33492c();
            this.f10978a = ssaMethod;
            this.f10979b = c;
            this.f10980c = new LocalVariableInfo(ssaMethod);
            this.f10981d = new BitSet(c.size());
            return;
        }
        throw new NullPointerException("method == null");
    }

    /* renamed from: a */
    public static LocalVariableInfo m33644a(SsaMethod ssaMethod) {
        return new LocalVariableExtractor(ssaMethod).m33646a();
    }

    /* renamed from: a */
    public final LocalVariableInfo m33646a() {
        if (this.f10978a.m33483i() > 0) {
            int e = this.f10978a.m33488e();
            while (e >= 0) {
                this.f10981d.clear(e);
                m33645a(e);
                e = this.f10981d.nextSetBit(0);
            }
        }
        this.f10980c.mo33273j();
        return this.f10980c;
    }

    /* renamed from: a */
    public final void m33645a(int i) {
        RegisterSpecSet e = this.f10980c.m33638e(i);
        SsaBasicBlock ssaBasicBlock = this.f10979b.get(i);
        ArrayList<SsaInsn> d = ssaBasicBlock.m33567d();
        int size = d.size();
        if (i != this.f10978a.m33485g()) {
            int i2 = size - 1;
            SsaInsn ssaInsn = d.get(i2);
            boolean z = true;
            if (!(ssaInsn.mo33523k().mo33848b().size() != 0) || ssaInsn.m33522l() == null) {
                z = false;
            }
            RegisterSpecSet registerSpecSet = e;
            for (int i3 = 0; i3 < size; i3++) {
                if (z && i3 == i2) {
                    registerSpecSet.mo33273j();
                    registerSpecSet = registerSpecSet.m33920r();
                }
                SsaInsn ssaInsn2 = d.get(i3);
                RegisterSpec i4 = ssaInsn2.mo33525i();
                if (i4 == null) {
                    RegisterSpec l = ssaInsn2.m33522l();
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
                        this.f10980c.m33642a(ssaInsn2, s);
                        registerSpecSet.m33923c(s);
                    }
                }
            }
            registerSpecSet.mo33273j();
            IntList p = ssaBasicBlock.m33553p();
            int size2 = p.size();
            int k = ssaBasicBlock.m33558k();
            for (int i5 = 0; i5 < size2; i5++) {
                int i6 = p.get(i5);
                if (this.f10980c.m33643a(i6, i6 == k ? registerSpecSet : e)) {
                    this.f10981d.set(i6);
                }
            }
        }
    }
}
