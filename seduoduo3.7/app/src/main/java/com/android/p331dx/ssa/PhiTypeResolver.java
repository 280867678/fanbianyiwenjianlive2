package com.android.p331dx.ssa;

import com.android.p331dx.p332cf.code.Merger;
import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.type.TypeBearer;
import java.util.BitSet;
import java.util.List;

/* renamed from: com.android.dx.ssa.PhiTypeResolver */
/* loaded from: classes.dex */
public class PhiTypeResolver {

    /* renamed from: a */
    public SsaMethod f11006a;

    /* renamed from: b */
    public final BitSet f11007b;

    public PhiTypeResolver(SsaMethod ssaMethod) {
        this.f11006a = ssaMethod;
        this.f11007b = new BitSet(ssaMethod.m33483i());
    }

    /* renamed from: a */
    public static void m33607a(SsaMethod ssaMethod) {
        new PhiTypeResolver(ssaMethod).m33610a();
    }

    /* renamed from: a */
    public final void m33610a() {
        int i = this.f11006a.m33483i();
        for (int i2 = 0; i2 < i; i2++) {
            SsaInsn c = this.f11006a.m33491c(i2);
            if (c != null && c.m33522l().mo33709d() == 0) {
                this.f11007b.set(i2);
            }
        }
        while (true) {
            int nextSetBit = this.f11007b.nextSetBit(0);
            if (nextSetBit >= 0) {
                this.f11007b.clear(nextSetBit);
                if (m33608a((PhiInsn) this.f11006a.m33491c(nextSetBit))) {
                    List<SsaInsn> d = this.f11006a.m33489d(nextSetBit);
                    int size = d.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        SsaInsn ssaInsn = d.get(i3);
                        RegisterSpec l = ssaInsn.m33522l();
                        if (l != null && (ssaInsn instanceof PhiInsn)) {
                            this.f11007b.set(l.m33959j());
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static boolean m33609a(LocalItem localItem, LocalItem localItem2) {
        return localItem == localItem2 || (localItem != null && localItem.equals(localItem2));
    }

    /* renamed from: a */
    public boolean m33608a(PhiInsn phiInsn) {
        phiInsn.m33615a(this.f11006a);
        RegisterSpecList m = phiInsn.mo33521m();
        int size = m.size();
        LocalItem localItem = null;
        RegisterSpec registerSpec = null;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            RegisterSpec registerSpec2 = m.get(i2);
            if (registerSpec2.mo33709d() != 0) {
                i = i2;
                registerSpec = registerSpec2;
            }
        }
        if (registerSpec == null) {
            return false;
        }
        LocalItem h = registerSpec.m33961h();
        TypeBearer type = registerSpec.getType();
        boolean z = true;
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 != i) {
                RegisterSpec registerSpec3 = m.get(i3);
                if (registerSpec3.mo33709d() != 0) {
                    z = z && m33609a(h, registerSpec3.m33961h());
                    type = Merger.m34879b(type, registerSpec3.getType());
                }
            }
        }
        if (type != null) {
            if (z) {
                localItem = h;
            }
            RegisterSpec l = phiInsn.m33522l();
            if (l.m33958k() == type && m33609a(localItem, l.m33961h())) {
                return false;
            }
            phiInsn.m33616a(type, localItem);
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < size; i4++) {
            sb.append(m.get(i4).toString());
            sb.append(' ');
        }
        throw new RuntimeException("Couldn't map types in phi insn:" + ((Object) sb));
    }
}
