package com.beloo.widget.chipslayoutmanager.p124b.p127c;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.c.b */
/* loaded from: classes.dex */
public class DisappearingPlacerFactory implements IPlacerFactory {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11841a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DisappearingPlacerFactory(RecyclerView.AbstractC0938f fVar) {
        this.f11841a = fVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory
    /* renamed from: a */
    public IPlacer mo32165a() {
        return new DisappearingViewAtStartPlacer(this.f11841a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory
    /* renamed from: b */
    public IPlacer mo32164b() {
        return new DisappearingViewAtEndPlacer(this.f11841a);
    }
}
