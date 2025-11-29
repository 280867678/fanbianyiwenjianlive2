package com.beloo.widget.chipslayoutmanager.p124b.p127c;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.c.j */
/* loaded from: classes.dex */
public class RealPlacerFactory implements IPlacerFactory {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11843a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealPlacerFactory(RecyclerView.AbstractC0938f fVar) {
        this.f11843a = fVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory
    /* renamed from: a */
    public IPlacer mo32165a() {
        return new RealAtStartPlacer(this.f11843a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory
    /* renamed from: b */
    public IPlacer mo32164b() {
        return new RealAtEndPlacer(this.f11843a);
    }
}
