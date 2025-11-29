package com.beloo.widget.chipslayoutmanager.p123a;

import android.util.SparseArray;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.i */
/* loaded from: classes.dex */
public class ColumnGravityModifiersFactory implements IGravityModifiersFactory {

    /* renamed from: a */
    private SparseArray<IGravityModifier> f11759a = new SparseArray<>();

    public ColumnGravityModifiersFactory() {
        CenterInColumnGravityModifier cVar = new CenterInColumnGravityModifier();
        this.f11759a.put(17, cVar);
        this.f11759a.put(1, cVar);
        this.f11759a.put(3, new LeftGravityModifier());
        this.f11759a.put(5, new RightGravityModifier());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p123a.IGravityModifiersFactory
    /* renamed from: a */
    public IGravityModifier mo32245a(int i) {
        IGravityModifier oVar = this.f11759a.get(i);
        return oVar == null ? this.f11759a.get(1) : oVar;
    }
}
