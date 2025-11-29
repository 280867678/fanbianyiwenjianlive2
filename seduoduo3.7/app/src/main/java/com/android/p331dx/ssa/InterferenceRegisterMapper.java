package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.ssa.back.InterferenceGraph;
import com.android.p331dx.util.BitIntSet;
import java.util.ArrayList;

/* renamed from: com.android.dx.ssa.InterferenceRegisterMapper */
/* loaded from: classes.dex */
public class InterferenceRegisterMapper extends BasicRegisterMapper {

    /* renamed from: c */
    public final ArrayList<BitIntSet> f10974c = new ArrayList<>();

    /* renamed from: d */
    public final InterferenceGraph f10975d;

    public InterferenceRegisterMapper(InterferenceGraph interferenceGraph, int i) {
        super(i);
        this.f10975d = interferenceGraph;
    }

    @Override // com.android.p331dx.ssa.BasicRegisterMapper
    /* renamed from: a */
    public void mo33658a(int i, int i2, int i3) {
        super.mo33658a(i, i2, i3);
        m33659a(i2, i);
        if (i3 == 2) {
            m33659a(i2 + 1, i);
        }
    }

    /* renamed from: b */
    public boolean m33655b(int i, int i2, int i3) {
        BitIntSet bitIntSet;
        if (i2 >= this.f10974c.size() || (bitIntSet = this.f10974c.get(i2)) == null) {
            return false;
        }
        if (i3 == 1) {
            return bitIntSet.mo33277a(i);
        }
        return bitIntSet.mo33277a(i) || m33655b(i, i2 + 1, i3 - 1);
    }

    /* renamed from: a */
    public boolean m33657a(RegisterSpec registerSpec, int i) {
        return m33655b(registerSpec.m33959j(), i, registerSpec.m33980a());
    }

    /* renamed from: a */
    public final void m33659a(int i, int i2) {
        int i3 = i + 1;
        this.f10974c.ensureCapacity(i3);
        while (i >= this.f10974c.size()) {
            this.f10974c.add(new BitIntSet(i3));
        }
        this.f10975d.m33399a(i2, this.f10974c.get(i));
    }

    /* renamed from: a */
    public boolean m33656a(RegisterSpecList registerSpecList, int i, int i2) {
        int size = registerSpecList.size();
        for (int i3 = 0; i3 < size; i3++) {
            RegisterSpec registerSpec = registerSpecList.get(i3);
            int a = m33703a(registerSpec.m33959j());
            if (a == i) {
                return true;
            }
            if (registerSpec.m33980a() == 2 && a + 1 == i) {
                return true;
            }
            if (i2 == 2 && a == i + 1) {
                return true;
            }
        }
        return false;
    }
}
