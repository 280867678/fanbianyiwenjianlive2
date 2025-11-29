package com.beloo.widget.chipslayoutmanager.p123a;

import android.util.SparseArray;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ae */
/* loaded from: classes.dex */
public class RowGravityModifiersFactory implements IGravityModifiersFactory {

    /* renamed from: a */
    private SparseArray<IGravityModifier> f11756a = new SparseArray<>();

    public RowGravityModifiersFactory() {
        CenterInRowGravityModifier dVar = new CenterInRowGravityModifier();
        TopGravityModifier ahVar = new TopGravityModifier();
        BottomGravityModifier aVar = new BottomGravityModifier();
        this.f11756a.put(48, ahVar);
        this.f11756a.put(80, aVar);
        this.f11756a.put(17, dVar);
        this.f11756a.put(16, dVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p123a.IGravityModifiersFactory
    /* renamed from: a */
    public IGravityModifier mo32245a(int i) {
        IGravityModifier oVar = this.f11756a.get(i);
        return oVar == null ? this.f11756a.get(16) : oVar;
    }
}
