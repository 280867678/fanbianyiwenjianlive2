package com.beloo.widget.chipslayoutmanager.p116a;

import android.util.SparseArray;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ae */
/* loaded from: classes.dex */
public class RowGravityModifiersFactory implements IGravityModifiersFactory {

    /* renamed from: a */
    private SparseArray<IGravityModifier> f10226a = new SparseArray<>();

    public RowGravityModifiersFactory() {
        CenterInRowGravityModifier dVar = new CenterInRowGravityModifier();
        TopGravityModifier ahVar = new TopGravityModifier();
        BottomGravityModifier aVar = new BottomGravityModifier();
        this.f10226a.put(48, ahVar);
        this.f10226a.put(80, aVar);
        this.f10226a.put(17, dVar);
        this.f10226a.put(16, dVar);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p116a.IGravityModifiersFactory
    /* renamed from: a */
    public IGravityModifier mo28397a(int i) {
        IGravityModifier oVar = this.f10226a.get(i);
        return oVar == null ? this.f10226a.get(16) : oVar;
    }
}
