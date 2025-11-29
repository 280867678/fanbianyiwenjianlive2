package com.android.p331dx.ssa.back;

import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.ssa.SsaBasicBlock;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.ssa.SsaMethod;
import com.android.p331dx.util.IntIterator;
import java.util.ArrayList;

/* renamed from: com.android.dx.ssa.back.RegisterAllocator */
/* loaded from: classes.dex */
public abstract class RegisterAllocator {

    /* renamed from: a */
    public final SsaMethod f11093a;

    /* renamed from: b */
    public final InterferenceGraph f11094b;

    public RegisterAllocator(SsaMethod ssaMethod, InterferenceGraph interferenceGraph) {
        this.f11093a = ssaMethod;
        this.f11094b = interferenceGraph;
    }

    /* renamed from: a */
    public final RegisterSpec m33390a(int i) {
        SsaInsn c = this.f11093a.m33491c(i);
        if (c == null) {
            return null;
        }
        return c.m33522l();
    }

    /* renamed from: a */
    public final RegisterSpec m33389a(SsaInsn ssaInsn, RegisterSpec registerSpec) {
        SsaBasicBlock h = ssaInsn.m33526h();
        ArrayList<SsaInsn> d = h.m33567d();
        int indexOf = d.indexOf(ssaInsn);
        if (indexOf < 0) {
            throw new IllegalArgumentException("specified insn is not in this block");
        } else if (indexOf == d.size() - 1) {
            RegisterSpec a = RegisterSpec.m33978a(this.f11093a.m33479m(), registerSpec.m33958k());
            d.add(indexOf, SsaInsn.m33533a(new PlainInsn(Rops.m33879i(a.getType()), SourcePosition.f10762a, a, RegisterSpecList.m33946a(registerSpec)), h));
            int j = a.m33959j();
            IntIterator it = h.m33563f().iterator();
            while (it.hasNext()) {
                this.f11094b.m33400a(j, it.next());
            }
            RegisterSpecList m = ssaInsn.mo33521m();
            int size = m.size();
            for (int i = 0; i < size; i++) {
                this.f11094b.m33400a(j, m.get(i).m33959j());
            }
            this.f11093a.m33478n();
            return a;
        } else {
            throw new IllegalArgumentException("Adding move here not supported:" + ssaInsn.mo33264c());
        }
    }
}
