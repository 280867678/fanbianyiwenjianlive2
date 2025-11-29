package com.beloo.widget.chipslayoutmanager.p117b.p120c;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.c.b */
/* loaded from: classes.dex */
public class DisappearingPlacerFactory implements IPlacerFactory {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10311a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DisappearingPlacerFactory(RecyclerView.AbstractC0811g gVar) {
        this.f10311a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory
    /* renamed from: a */
    public IPlacer mo28317a() {
        return new DisappearingViewAtStartPlacer(this.f10311a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory
    /* renamed from: b */
    public IPlacer mo28316b() {
        return new DisappearingViewAtEndPlacer(this.f10311a);
    }
}
