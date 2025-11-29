package com.beloo.widget.chipslayoutmanager.p117b.p120c;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.c.j */
/* loaded from: classes.dex */
public class RealPlacerFactory implements IPlacerFactory {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10313a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealPlacerFactory(RecyclerView.AbstractC0811g gVar) {
        this.f10313a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory
    /* renamed from: a */
    public IPlacer mo28317a() {
        return new RealAtStartPlacer(this.f10313a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory
    /* renamed from: b */
    public IPlacer mo28316b() {
        return new RealAtEndPlacer(this.f10313a);
    }
}
