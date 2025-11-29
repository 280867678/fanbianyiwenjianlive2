package com.beloo.widget.chipslayoutmanager.p116a;

import android.util.SparseArray;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.i */
/* loaded from: classes.dex */
public class ColumnGravityModifiersFactory implements IGravityModifiersFactory {

    /* renamed from: a */
    private SparseArray<IGravityModifier> f10229a = new SparseArray<>();

    public ColumnGravityModifiersFactory() {
        CenterInColumnGravityModifier cVar = new CenterInColumnGravityModifier();
        this.f10229a.put(17, cVar);
        this.f10229a.put(1, cVar);
        this.f10229a.put(3, new LeftGravityModifier());
        this.f10229a.put(5, new RightGravityModifier());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p116a.IGravityModifiersFactory
    /* renamed from: a */
    public IGravityModifier mo28397a(int i) {
        IGravityModifier oVar = this.f10229a.get(i);
        return oVar == null ? this.f10229a.get(1) : oVar;
    }
}
