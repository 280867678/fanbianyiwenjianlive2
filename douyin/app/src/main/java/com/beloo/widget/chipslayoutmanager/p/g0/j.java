package com.beloo.widget.chipslayoutmanager.p.g0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealPlacerFactory.java */
/* loaded from: classes.dex */
public class j implements f {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.m f3318a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(RecyclerView.m mVar) {
        this.f3318a = mVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g0.f
    public e a() {
        return new i(this.f3318a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.g0.f
    public e b() {
        return new h(this.f3318a);
    }
}
