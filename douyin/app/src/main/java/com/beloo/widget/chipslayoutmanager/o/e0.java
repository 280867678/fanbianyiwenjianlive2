package com.beloo.widget.chipslayoutmanager.o;

import android.util.SparseArray;

/* compiled from: RowGravityModifiersFactory.java */
/* loaded from: classes.dex */
public class e0 implements p {

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<o> f3271a = new SparseArray<>();

    public e0() {
        d dVar = new d();
        h0 h0Var = new h0();
        a aVar = new a();
        this.f3271a.put(48, h0Var);
        this.f3271a.put(80, aVar);
        this.f3271a.put(17, dVar);
        this.f3271a.put(16, dVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.o.p
    public o a(int i) {
        o oVar = this.f3271a.get(i);
        return oVar == null ? this.f3271a.get(16) : oVar;
    }
}
