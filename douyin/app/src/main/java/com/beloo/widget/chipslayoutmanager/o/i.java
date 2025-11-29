package com.beloo.widget.chipslayoutmanager.o;

import android.util.SparseArray;

/* compiled from: ColumnGravityModifiersFactory.java */
/* loaded from: classes.dex */
public class i implements p {

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<o> f3274a = new SparseArray<>();

    public i() {
        c cVar = new c();
        this.f3274a.put(17, cVar);
        this.f3274a.put(1, cVar);
        this.f3274a.put(3, new x());
        this.f3274a.put(5, new d0());
    }

    @Override // com.beloo.widget.chipslayoutmanager.o.p
    public o a(int i) {
        o oVar = this.f3274a.get(i);
        return oVar == null ? this.f3274a.get(1) : oVar;
    }
}
