package com.beloo.widget.chipslayoutmanager.p.f0;

import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: CriteriaUpAdditionalHeight.java */
/* loaded from: classes.dex */
class k extends n {

    /* renamed from: b  reason: collision with root package name */
    private int f3311b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(p pVar, int i) {
        super(pVar);
        this.f3311b = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.n, com.beloo.widget.chipslayoutmanager.p.f0.p
    public boolean a(a aVar) {
        return super.a(aVar) && aVar.r() < aVar.c() - this.f3311b;
    }
}
