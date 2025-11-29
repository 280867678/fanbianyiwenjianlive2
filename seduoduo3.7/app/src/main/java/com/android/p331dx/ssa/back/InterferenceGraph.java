package com.android.p331dx.ssa.back;

import com.android.p331dx.ssa.SetFactory;
import com.android.p331dx.util.IntSet;
import java.util.ArrayList;

/* renamed from: com.android.dx.ssa.back.InterferenceGraph */
/* loaded from: classes.dex */
public class InterferenceGraph {

    /* renamed from: a */
    public final ArrayList<IntSet> f11078a;

    public InterferenceGraph(int i) {
        this.f11078a = new ArrayList<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.f11078a.add(SetFactory.m33590b(i));
        }
    }

    /* renamed from: a */
    public void m33400a(int i, int i2) {
        m33401a(Math.max(i, i2) + 1);
        this.f11078a.get(i).add(i2);
        this.f11078a.get(i2).add(i);
    }

    /* renamed from: a */
    public void m33399a(int i, IntSet intSet) {
        if (i < this.f11078a.size()) {
            intSet.mo33276a(this.f11078a.get(i));
        }
    }

    /* renamed from: a */
    public final void m33401a(int i) {
        this.f11078a.ensureCapacity(i);
        for (int size = this.f11078a.size(); size < i; size++) {
            this.f11078a.add(SetFactory.m33590b(i));
        }
    }
}
