package com.beloo.widget.chipslayoutmanager.p.e0;

/* compiled from: BackwardBreakerContract.java */
/* loaded from: classes.dex */
class a extends s {

    /* renamed from: b  reason: collision with root package name */
    private i f3292b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(i iVar, h hVar) {
        super(hVar);
        this.f3292b = iVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.e0.s, com.beloo.widget.chipslayoutmanager.p.e0.h
    public boolean a(com.beloo.widget.chipslayoutmanager.p.a aVar) {
        return super.a(aVar) || this.f3292b.a(aVar.y());
    }
}
