package com.beloo.widget.chipslayoutmanager.p.g0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DisappearingPlacerFactory.java */
/* loaded from: classes.dex */
public class b implements f {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.m f3316a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(RecyclerView.m mVar) {
        this.f3316a = mVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g0.f
    public e a() {
        return new d(this.f3316a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g0.f
    public e b() {
        return new c(this.f3316a);
    }
}
